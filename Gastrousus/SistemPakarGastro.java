import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SistemPakarGastro extends JFrame {

    String[] daftarGejala = {
        "Apakah anda sering mengalami buang air besar (>2x)?",
        "Apakah anda mengalami berak encer?",
        "Apakah anda mengalami berak berdarah?",
        "Apakah anda merasa lesu dan tidak bergairah?",
        "Apakah anda tidak selera makan?",
        "Apakah anda merasa mual dan sering muntah (>1x)?",
        "Apakah anda merasa sakit di bagian perut?",
        "Apakah tekanan darah anda rendah?",
        "Apakah anda merasa pusing?",
        "Apakah anda mengalami pingsan?",
        "Apakah suhu badan anda tinggi?",
        "Apakah anda mengalami luka di bagian tertentu?",
        "Apakah anda tidak dapat menggerakkan anggota badan tertentu?",
        "Apakah anda pernah memakan sesuatu?",
        "Apakah anda memakan daging?",
        "Apakah anda memakan jamur?",
        "Apakah anda memakan makanan kaleng?",
        "Apakah anda membeli susu?",
        "Apakah anda meminum susu?"
    };

    String[] daftarPenyakit = {
        "Staphylococcus aureus",
        "Jamur beracun",
        "Salmonellae",
        "Clostridium botulinum",
        "Campylobacter"
    };

    int[][] rulePenyakit = {
        {0, 1, 3, 4, 5, 6, 7, 8, 13, 14},
        {0, 1, 3, 4, 5, 6, 9, 10, 13, 15},
        {0, 1, 3, 4, 5, 6, 10, 11, 13, 14},
        {3, 4, 5, 12, 16, 13},
        {0, 1, 2, 3, 4, 6, 8, 10, 13, 17, 18}
    };

    JCheckBox[] checkGejala;
    JTextArea textHasil;
    JTextField textThreshold;
    JButton btnProses;
    JLabel labelKesimpulan;

    private String formatKesimpulan(String text) {
        return "<html><div style='width:300px;'><b>" + text + "</b></div></html>";
    }

    public SistemPakarGastro() {
        setTitle("Sistem Pakar Identifikasi Infeksi Sistem Gastro Usus");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        JPanel panelKiri = new JPanel();
        panelKiri.setLayout(new GridLayout(daftarGejala.length, 1));
        panelKiri.setBackground(Color.YELLOW);

        checkGejala = new JCheckBox[daftarGejala.length];
        for (int i = 0; i < daftarGejala.length; i++) {
            checkGejala[i] = new JCheckBox(daftarGejala[i]);
            checkGejala[i].setBackground(Color.YELLOW);
            panelKiri.add(checkGejala[i]);
        }

        JScrollPane scrollKiri = new JScrollPane(panelKiri);
        scrollKiri.setPreferredSize(new Dimension(450, 0));
        add(scrollKiri, BorderLayout.WEST);

        textHasil = new JTextArea();
        textHasil.setEditable(false);
        textHasil.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollKanan = new JScrollPane(textHasil);
        add(scrollKanan, BorderLayout.CENTER);

        JPanel panelBawah = new JPanel(new BorderLayout(10, 0));

        JPanel panelKontrol = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelKontrol.add(new JLabel("Threshold"));
        textThreshold = new JTextField("80", 3);
        panelKontrol.add(textThreshold);
        panelKontrol.add(new JLabel("%"));

        btnProses = new JButton("Proses");
        panelKontrol.add(btnProses);

        labelKesimpulan = new JLabel(formatKesimpulan("Anda terkena infeksi : -"));
        labelKesimpulan.setForeground(Color.RED);
        labelKesimpulan.setFont(new Font("SansSerif", Font.BOLD, 12));
        panelBawah.add(panelKontrol, BorderLayout.WEST);
        panelBawah.add(labelKesimpulan, BorderLayout.CENTER);

        add(panelBawah, BorderLayout.SOUTH);

        btnProses.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hitungDiagnosa();
            }
        });
    }

    private void hitungDiagnosa() {
        textHasil.setText("");
        double threshold;

        try {
            threshold = Double.parseDouble(textThreshold.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Threshold harus berupa angka!");
            return;
        }

        double persenTertinggi = 0;
        String kesimpulanAkhir = "";

        for (int i = 0; i < daftarPenyakit.length; i++) {
            int totalGejalaDiperlukan = rulePenyakit[i].length;
            int gejalaCocok = 0;

            for (int j = 0; j < totalGejalaDiperlukan; j++) {
                int indexGejala = rulePenyakit[i][j];
                if (checkGejala[indexGejala].isSelected()) {
                    gejalaCocok++;
                }
            }

            double persentase = ((double) gejalaCocok / totalGejalaDiperlukan) * 100;
            textHasil.append(daftarPenyakit[i] + " : " + String.format("%.2f", persentase) + " %\n");

            if (persentase >= threshold) {
                if (persentase > persenTertinggi) {
                    persenTertinggi = persentase;
                    kesimpulanAkhir = daftarPenyakit[i];
                } else if (persentase == persenTertinggi) {
                    kesimpulanAkhir += " & " + daftarPenyakit[i];
                }
            }
        }

        if (kesimpulanAkhir.isEmpty()) {
            labelKesimpulan.setText(formatKesimpulan("Gejala tidak mencapai threshold."));
        } else {
            labelKesimpulan.setText(formatKesimpulan("Anda terkena infeksi : " + kesimpulanAkhir));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SistemPakarGastro().setVisible(true);
            }
        });
    }
}
