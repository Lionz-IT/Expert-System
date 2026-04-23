import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SistemPakarPenyakit extends JFrame {

    String[] daftarGejala = {
        "Demam (Suhu 37.5-39°C bertahap & menggigil ringan)",
        "Batuk (kering/berdahak ringan, frekuensi >3x/jam)",
        "Pilek (hidung tersumbat, hidung berair bening, bersin berulang)",
        "Sakit tenggorokan (nyeri menelan, kemerahan ringan pada faring)",
        "Demam tinggi (>39°C mendadak, naik-turun 2-7 hari)",
        "Nyeri sendi (nyeri pada otot dan tulang)",
        "Ruam kulit (bintik merah tidak hilang saat ditekan, uji torniket positif)",
        "Mual muntah (>2x/hari) dan nafsu makan turun",
        "Sering haus (minum >3 liter/hari)",
        "Sering buang air kecil (bisa >8x/hari, terutama malam hari)",
        "Mudah lelah (energi cepat habis, gula darah >200 mg/dL)",
        "Luka sulit sembuh (infeksi berulang, penyembuhan >2 minggu)",
        "Sakit kepala (berdenyut di pagi hari, terutama bagian belakang)",
        "Pusing (terasa berputar dan ringan saat berubah posisi)",
        "Penglihatan kabur (gangguan visual sementara, penyempitan pembuluh retina)",
        "Tekanan darah konsisten tinggi (>=140/90 mmHg) & detak jantung meningkat",
        "Mimisan (perdarahan dari hidung)"
    };

    String[] daftarPenyakit = {
        "Influenza (Infeksi)",
        "Demam Berdarah (Infeksi)",
        "Diabetes (Non-Infeksi)",
        "Hipertensi (Non-Infeksi)"
    };

    int[][] rulePenyakit = {
        {0, 1, 2, 3},
        {4, 5, 6, 7},
        {8, 9, 10, 11},
        {12, 13, 14, 15, 16}
    };

    JCheckBox[] checkGejala;
    JTextArea textHasil;
    JTextField textThreshold;
    JButton btnProses;
    JLabel labelKesimpulan;

    private String formatKesimpulan(String text) {
        return "<html><div style='width:320px;'><b>" + text + "</b></div></html>";
    }

    public SistemPakarPenyakit() {
        setTitle("Sistem Pakar Diagnosa Penyakit");
        setSize(850, 550);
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
        scrollKiri.setPreferredSize(new Dimension(470, 0));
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

        labelKesimpulan = new JLabel(formatKesimpulan("Diagnosa : -"));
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
            labelKesimpulan.setText(formatKesimpulan("Gejala tidak memenuhi threshold diagnosa."));
        } else {
            labelKesimpulan.setText(formatKesimpulan("Diagnosa : " + kesimpulanAkhir));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SistemPakarPenyakit().setVisible(true);
            }
        });
    }
}
