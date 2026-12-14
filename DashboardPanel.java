package InventarisLab;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class DashboardPanel extends JPanel {

    private InventarisService service;

    private JProgressBar barBaik;
    private JProgressBar barRusakRingan;
    private JProgressBar barRusakBerat;

    private JLabel lblPersenBaik;
    private JLabel lblPersenRusakRingan;
    private JLabel lblPersenRusakBerat;
    private JLabel lblTotal;
    private JLabel lblBaik;
    private JLabel lblRusakRingan;
    private JLabel lblRusakBerat;
    private JLabel lblJumlahJenis;

    private DefaultTableModel modelTabel;

    private Color warnaLatar = new Color(245, 247, 250);
    private Color warnaJudul = new Color(30, 45, 65);

    public DashboardPanel(InventarisService service) {

        this.service = service;

        setLayout(new BorderLayout(15, 20));
        setBackground(warnaLatar);
        setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        // =========================
        // HEADER DASHBOARD
        // =========================
        JPanel panelHeader = new JPanel();
        panelHeader.setLayout(
                new BoxLayout(panelHeader, BoxLayout.Y_AXIS)
        );
        panelHeader.setOpaque(false);

        JLabel judul = new JLabel("Dashboard Inventaris");
        judul.setFont(new Font("Arial", Font.BOLD, 25));
        judul.setForeground(warnaJudul);

        JLabel deskripsi = new JLabel(
                "Ringkasan kondisi dan data barang laboratorium komputer"
        );
        deskripsi.setFont(new Font("Arial", Font.PLAIN, 13));
        deskripsi.setForeground(new Color(110, 120, 135));

        panelHeader.add(judul);
        panelHeader.add(Box.createVerticalStrut(7));
        panelHeader.add(deskripsi);

        add(panelHeader, BorderLayout.NORTH);

        // =========================
        // KONTEN DASHBOARD
        // =========================
        JPanel konten = new JPanel(new BorderLayout(15, 20));
        konten.setOpaque(false);

        // KARTU STATISTIK
        JPanel statistik = new JPanel(
                new GridLayout(1, 4, 15, 15)
        );
        statistik.setOpaque(false);
        statistik.setBorder(
                BorderFactory.createEmptyBorder(5, 0, 5, 0)
        );
        statistik.setOpaque(false);

        lblTotal = new JLabel("0");
        lblBaik = new JLabel("0");
        lblRusakRingan = new JLabel("0");
        lblRusakBerat = new JLabel("0");

        statistik.add(
                buatKartu(
                        "Total Barang",
                        lblTotal,
                        new Color(43, 110, 180)
                )
        );

        statistik.add(
                buatKartu(
                        "Kondisi Baik",
                        lblBaik,
                        new Color(39, 145, 90)
                )
        );

        statistik.add(
                buatKartu(
                        "Rusak Ringan",
                        lblRusakRingan,
                        new Color(220, 155, 40)
                )
        );

        statistik.add(
                buatKartu(
                        "Rusak Berat",
                        lblRusakBerat,
                        new Color(195, 65, 65)
                )
        );

        konten.add(statistik, BorderLayout.NORTH);

        // =========================
        // PANEL REKAPITULASI
        // =========================
        JPanel panelTabel = new JPanel(new BorderLayout(10, 15));
        panelTabel.setBackground(Color.WHITE);

        panelTabel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 231, 239)
                        ),
                        BorderFactory.createEmptyBorder(
                                20, 20, 20, 20
                        )
                )
        );

        panelTabel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 231, 239)
                        ),
                        BorderFactory.createEmptyBorder(
                                20, 20, 20, 20
                        )
                )
        );

        panelTabel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 230, 237)
                        ),
                        BorderFactory.createEmptyBorder(18, 18, 18, 18)
                )
        );

        // Judul tabel dan jumlah jenis barang
        JPanel headerTabel = new JPanel(new BorderLayout());
        headerTabel.setOpaque(false);

        JLabel judulTabel = new JLabel(
                "Rekapitulasi Barang"
        );

        judulTabel.setFont(
                new Font("Arial", Font.BOLD, 17)
        );
        judulTabel.setForeground(warnaJudul);

        lblJumlahJenis = new JLabel("0 Jenis Barang");
        lblJumlahJenis.setFont(new Font("Arial", Font.BOLD, 12));
        lblJumlahJenis.setForeground(new Color(39, 110, 180));

        headerTabel.add(judulTabel, BorderLayout.WEST);
        headerTabel.add(lblJumlahJenis, BorderLayout.EAST);

        panelTabel.add(headerTabel, BorderLayout.NORTH);

        // TABEL DATA
        String[] kolom = {
            "Kode Jenis",
            "Nama Barang",
            "Baik",
            "Rusak Ringan",
            "Rusak Berat",
            "Total"
        };

        modelTabel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(
                    int row, int column
            ) {
                return false;
            }
        };

        JTable tabel = new JTable(modelTabel);

        tabel.setRowHeight(40);
        tabel.setFont(new Font("Arial", Font.PLAIN, 12));
        tabel.setForeground(new Color(55, 65, 80));
        tabel.setBackground(Color.WHITE);

        tabel.setSelectionBackground(new Color(220, 235, 250));
        tabel.setSelectionForeground(new Color(30, 45, 65));

        tabel.setShowVerticalLines(false);
        tabel.setShowHorizontalLines(true);
        tabel.setGridColor(new Color(238, 241, 246));

        tabel.setIntercellSpacing(new Dimension(0, 1));
        tabel.setFillsViewportHeight(true);

// Header tabel
        JTableHeader header = tabel.getTableHeader();

        header.setPreferredSize(new Dimension(0, 43));
        header.setFont(new Font("Arial", Font.BOLD, 12));
        header.setBackground(new Color(23, 45, 77));
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);
        header.setResizingAllowed(false);

// Rata tengah isi tabel
        DefaultTableCellRenderer rataTengah
                = new DefaultTableCellRenderer();

        rataTengah.setHorizontalAlignment(
                SwingConstants.CENTER
        );

// Warna baris selang-seling
        DefaultTableCellRenderer renderer
                = new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column) {

                Component komponen
                        = super.getTableCellRendererComponent(
                                table, value, isSelected,
                                hasFocus, row, column
                        );

                if (!isSelected) {
                    komponen.setBackground(
                            row % 2 == 0
                                    ? Color.WHITE
                                    : new Color(246, 248, 251)
                    );
                }

                komponen.setForeground(
                        new Color(55, 65, 80)
                );

                setHorizontalAlignment(SwingConstants.CENTER);
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));

                return komponen;
            }
        };

        for (int i = 0; i < tabel.getColumnCount(); i++) {
            tabel.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(renderer);
        }

        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(230, 234, 240)
                )
        );

        panelTabel.add(scrollPane, BorderLayout.CENTER);

        konten.add(panelTabel, BorderLayout.CENTER);
        konten.add(buatPanelRingkasan(), BorderLayout.SOUTH);

        add(konten, BorderLayout.CENTER);

        // Mengambil data inventaris
        refreshDashboard();
    }

    // =========================
    // MEMBUAT KARTU STATISTIK
    // =========================
    private JPanel buatKartu(
            String judul,
            JLabel nilai,
            Color warna
    ) {

        JPanel kartu = new JPanel(new BorderLayout(5, 12));

        kartu.setBackground(Color.WHITE);

        kartu.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 231, 239)
                        ),
                        BorderFactory.createEmptyBorder(
                                0, 18, 16, 18
                        )
                )
        );

        // Aksen warna bagian atas
        JPanel aksen = new JPanel();
        aksen.setBackground(warna);
        aksen.setPreferredSize(new Dimension(0, 5));

        // Judul statistik
        JLabel labelJudul = new JLabel(judul);
        labelJudul.setFont(
                new Font("Arial", Font.BOLD, 13)
        );
        labelJudul.setForeground(
                new Color(105, 115, 130)
        );

        // Nilai statistik
        nilai.setFont(
                new Font("Arial", Font.BOLD, 32)
        );
        nilai.setForeground(warna);

        // Keterangan tambahan
        JLabel keterangan = new JLabel("Data inventaris");
        keterangan.setFont(
                new Font("Arial", Font.PLAIN, 11)
        );
        keterangan.setForeground(
                new Color(150, 158, 170)
        );

        JPanel isi = new JPanel();
        isi.setLayout(
                new BoxLayout(isi, BoxLayout.Y_AXIS)
        );
        isi.setBackground(Color.WHITE);

        labelJudul.setAlignmentX(Component.LEFT_ALIGNMENT);
        nilai.setAlignmentX(Component.LEFT_ALIGNMENT);
        keterangan.setAlignmentX(Component.LEFT_ALIGNMENT);

        isi.add(Box.createVerticalStrut(10));
        isi.add(labelJudul);
        isi.add(Box.createVerticalStrut(12));
        isi.add(nilai);
        isi.add(Box.createVerticalStrut(5));
        isi.add(keterangan);

        kartu.add(aksen, BorderLayout.NORTH);
        kartu.add(isi, BorderLayout.CENTER);

        return kartu;
    }

    // =========================
    // MEMPERBARUI DATA DASHBOARD
    // =========================
    public void refreshDashboard() {

        RekapInventaris rekap
                = service.getRekapInventaris();

        lblTotal.setText(
                String.valueOf(rekap.getTotalBarang())
        );

        lblBaik.setText(
                String.valueOf(rekap.getTotalBaik())
        );

        lblRusakRingan.setText(
                String.valueOf(rekap.getTotalRusakRingan())
        );

        lblRusakBerat.setText(
                String.valueOf(rekap.getTotalRusakBerat())
        );

        lblJumlahJenis.setText(
                rekap.getJumlahJenis() + " Jenis Barang"
        );

        modelTabel.setRowCount(0);

        for (int i = 0; i < rekap.getJumlahJenis(); i++) {

            RekapJenisBarang data
                    = rekap.getRekapJenis(i);

            modelTabel.addRow(new Object[]{
                data.getKodeJenis(),
                data.getNamaJenis(),
                data.getBaik(),
                data.getRusakRingan(),
                data.getRusakBerat(),
                data.getTotal()
            });
        }

        int totalBarang = rekap.getTotalBarang();

        int persenBaik = totalBarang == 0 ? 0
                : (int) Math.round(rekap.getTotalBaik() * 100.0 / totalBarang);

        int persenRusakRingan = totalBarang == 0 ? 0
                : (int) Math.round(rekap.getTotalRusakRingan() * 100.0 / totalBarang);

        int persenRusakBerat = totalBarang == 0 ? 0
                : (int) Math.round(rekap.getTotalRusakBerat() * 100.0 / totalBarang);

        barBaik.setValue(persenBaik);
        barRusakRingan.setValue(persenRusakRingan);
        barRusakBerat.setValue(persenRusakBerat);

        lblPersenBaik.setText(persenBaik + "%");
        lblPersenRusakRingan.setText(persenRusakRingan + "%");
        lblPersenRusakBerat.setText(persenRusakBerat + "%");
    }

    private JPanel buatPanelRingkasan() {

        JPanel panel = new JPanel(new BorderLayout(10, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 234, 240)),
                BorderFactory.createEmptyBorder(15, 18, 15, 18)
        ));

        JLabel judul = new JLabel("Komposisi Kondisi Inventaris");
        judul.setFont(new Font("Arial", Font.BOLD, 14));
        judul.setForeground(new Color(23, 45, 77));

        JPanel isi = new JPanel(new GridLayout(1, 3, 15, 0));
        isi.setBackground(Color.WHITE);

        // Komponen kondisi baik
        barBaik = buatProgressBar(new Color(35, 170, 120));
        lblPersenBaik = buatLabelPersentase();
        isi.add(buatItemRingkasan("Kondisi Baik", barBaik, lblPersenBaik));

        // Komponen rusak ringan
        barRusakRingan = buatProgressBar(new Color(230, 170, 55));
        lblPersenRusakRingan = buatLabelPersentase();
        isi.add(buatItemRingkasan("Rusak Ringan", barRusakRingan, lblPersenRusakRingan));

        // Komponen rusak berat
        barRusakBerat = buatProgressBar(new Color(220, 85, 85));
        lblPersenRusakBerat = buatLabelPersentase();
        isi.add(buatItemRingkasan("Rusak Berat", barRusakBerat, lblPersenRusakBerat));

        panel.add(judul, BorderLayout.NORTH);
        panel.add(isi, BorderLayout.CENTER);

        return panel;
    }

    private JPanel buatItemRingkasan(
            String nama,
            JProgressBar progressBar,
            JLabel persentase
    ) {
        JPanel panel = new JPanel(new BorderLayout(5, 8));
        panel.setBackground(Color.WHITE);

        JLabel labelNama = new JLabel(nama);
        labelNama.setFont(new Font("Arial", Font.BOLD, 11));
        labelNama.setForeground(new Color(65, 75, 90));

        JPanel bagianAtas = new JPanel(new BorderLayout());
        bagianAtas.setBackground(Color.WHITE);
        bagianAtas.add(labelNama, BorderLayout.WEST);
        bagianAtas.add(persentase, BorderLayout.EAST);

        panel.add(bagianAtas, BorderLayout.NORTH);
        panel.add(progressBar, BorderLayout.CENTER);

        return panel;
    }

    private JProgressBar buatProgressBar(Color warna) {
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(0);
        bar.setStringPainted(false);
        bar.setBorderPainted(false);
        bar.setForeground(warna);
        bar.setBackground(new Color(238, 241, 246));
        bar.setPreferredSize(new Dimension(100, 10));

        return bar;
    }

    private JLabel buatLabelPersentase() {
        JLabel label = new JLabel("0%");
        label.setFont(new Font("Arial", Font.BOLD, 11));
        label.setForeground(new Color(75, 85, 100));

        return label;
    }
}
