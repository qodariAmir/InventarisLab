package InventarisLab;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class PrioritasRestokPanel extends JPanel {

    private InventarisService service;
    private DefaultTableModel modelTabel;

    private JLabel lblJumlahPrioritas;
    private JLabel lblTotalKekurangan;

    public PrioritasRestokPanel(InventarisService service) {

        this.service = service;

        setLayout(new BorderLayout(15, 20));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // =========================
        // HEADER HALAMAN
        // =========================
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel judul = new JLabel("Prioritas Restok");
        judul.setFont(new Font("Arial", Font.BOLD, 25));
        judul.setForeground(new Color(30, 45, 65));

        JLabel deskripsi = new JLabel(
                "Pemantauan jenis barang yang membutuhkan penambahan stok"
        );
        deskripsi.setFont(new Font("Arial", Font.PLAIN, 13));
        deskripsi.setForeground(new Color(110, 120, 135));

        header.add(judul);
        header.add(Box.createVerticalStrut(7));
        header.add(deskripsi);

        add(header, BorderLayout.NORTH);

        // =========================
        // KONTEN UTAMA
        // =========================
        JPanel konten = new JPanel(new BorderLayout(15, 15));
        konten.setOpaque(false);

        // KARTU INFORMASI
        JPanel panelInfo = new JPanel(
                new GridLayout(1, 2, 15, 15)
        );
        panelInfo.setOpaque(false);

        lblJumlahPrioritas = new JLabel("0");
        lblTotalKekurangan = new JLabel("0");

        panelInfo.add(
                buatKartu(
                        "Jenis Barang Perlu Restok",
                        lblJumlahPrioritas,
                        new Color(220, 155, 40)
                )
        );

        panelInfo.add(
                buatKartu(
                        "Total Kekurangan Stok",
                        lblTotalKekurangan,
                        new Color(195, 65, 65)
                )
        );

        konten.add(panelInfo, BorderLayout.NORTH);

        // =========================
        // TABEL PRIORITAS
        // =========================
        JPanel panelTabel = new JPanel(new BorderLayout(10, 12));
        panelTabel.setBackground(Color.WHITE);

        panelTabel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 230, 237)
                        ),
                        BorderFactory.createEmptyBorder(18, 18, 18, 18)
                )
        );

        JLabel judulTabel = new JLabel(
                "Daftar Prioritas Pengadaan Barang"
        );

        judulTabel.setFont(new Font("Arial", Font.BOLD, 17));
        judulTabel.setForeground(new Color(30, 45, 65));

        panelTabel.add(judulTabel, BorderLayout.NORTH);

        String[] kolom = {
            "Kode Jenis",
            "Nama Barang",
            "Stok Baik",
            "Batas Minimum",
            "Kekurangan Stok"
        };

        modelTabel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabel = new JTable(modelTabel);

        tabel.setRowHeight(40);
        tabel.setFont(new Font("Arial", Font.PLAIN, 12));
        tabel.setForeground(new Color(55, 65, 80));
        tabel.setBackground(Color.WHITE);

        tabel.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tabel.setSelectionBackground(new Color(220, 235, 250));
        tabel.setSelectionForeground(new Color(30, 45, 65));

        tabel.setShowVerticalLines(false);
        tabel.setShowHorizontalLines(true);
        tabel.setGridColor(new Color(238, 241, 246));

        tabel.setIntercellSpacing(new Dimension(0, 1));
        tabel.setFillsViewportHeight(true);

// HEADER TABEL
        JTableHeader headerTabel = tabel.getTableHeader();

        headerTabel.setPreferredSize(new Dimension(0, 43));
        headerTabel.setFont(new Font("Arial", Font.BOLD, 12));
        headerTabel.setBackground(new Color(23, 45, 77));
        headerTabel.setForeground(Color.WHITE);
        headerTabel.setReorderingAllowed(false);
        headerTabel.setResizingAllowed(false);

// RENDERER ISI TABEL
        DefaultTableCellRenderer renderer
                = new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column
            ) {

                Component komponen
                        = super.getTableCellRendererComponent(
                                table, value, isSelected, hasFocus, row, column
                        );

                if (!isSelected) {
                    komponen.setBackground(
                            row % 2 == 0
                                    ? Color.WHITE
                                    : new Color(246, 248, 251)
                    );
                }

                komponen.setForeground(new Color(55, 65, 80));

                setHorizontalAlignment(SwingConstants.CENTER);
                setBorder(
                        BorderFactory.createEmptyBorder(0, 8, 0, 8)
                );

                return komponen;
            }
        };

        for (int i = 0; i < tabel.getColumnCount(); i++) {
            tabel.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(renderer);
        }

// PENEKANAN KOLOM KEKURANGAN STOK
        DefaultTableCellRenderer rendererKekurangan
                = new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column
            ) {

                Component komponen
                        = super.getTableCellRendererComponent(
                                table, value, isSelected, hasFocus, row, column
                        );

                setHorizontalAlignment(SwingConstants.CENTER);
                setFont(new Font("Arial", Font.BOLD, 12));

                if (!isSelected) {
                    komponen.setBackground(
                            row % 2 == 0
                                    ? new Color(255, 246, 235)
                                    : new Color(255, 240, 225)
                    );
                }

                komponen.setForeground(new Color(195, 95, 35));

                return komponen;
            }
        };

        tabel.getColumnModel()
                .getColumn(4)
                .setCellRenderer(rendererKekurangan);

        JScrollPane scrollTabel = new JScrollPane(tabel);

        scrollTabel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(230, 234, 240)
                )
        );

        panelTabel.add(scrollTabel, BorderLayout.CENTER);

        // =========================
        // TOMBOL MUAT ULANG
        // =========================
        JPanel panelTombol = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        panelTombol.setBackground(Color.WHITE);

        JButton btnRefresh = buatTombol(
                "Muat Ulang Prioritas",
                new Color(39, 110, 180)
        );

        panelTombol.add(btnRefresh);

        panelTabel.add(panelTombol, BorderLayout.SOUTH);

        btnRefresh.addActionListener(e -> refreshPrioritas());

        konten.add(panelTabel, BorderLayout.CENTER);

        add(konten, BorderLayout.CENTER);

        refreshPrioritas();
    }

    // =========================
    // MEMBUAT KARTU INFORMASI
    // =========================
    private JPanel buatKartu(
            String judul,
            JLabel nilai,
            Color warna
    ) {

        JPanel kartu = new JPanel(new BorderLayout(5, 10));

        kartu.setBackground(Color.WHITE);

        kartu.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                0, 4, 0, 0, warna
                        ),
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(
                                        new Color(225, 230, 237)
                                ),
                                BorderFactory.createEmptyBorder(
                                        15, 18, 15, 18
                                )
                        )
                )
        );

        JLabel labelJudul = new JLabel(judul);
        labelJudul.setFont(new Font("Arial", Font.PLAIN, 13));
        labelJudul.setForeground(new Color(105, 115, 130));

        nilai.setFont(new Font("Arial", Font.BOLD, 27));
        nilai.setForeground(warna);

        kartu.add(labelJudul, BorderLayout.NORTH);
        kartu.add(nilai, BorderLayout.CENTER);

        return kartu;
    }

    // =========================
    // MEMBUAT TOMBOL
    // =========================
    private JButton buatTombol(String teks, Color warna) {

        JButton tombol = new JButton(teks);

        tombol.setFont(new Font("Arial", Font.BOLD, 12));
        tombol.setForeground(Color.WHITE);
        tombol.setBackground(warna);
        tombol.setFocusPainted(false);
        tombol.setBorderPainted(false);
        tombol.setOpaque(true);
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));

        tombol.setBorder(
                BorderFactory.createEmptyBorder(9, 15, 9, 15)
        );

        return tombol;
    }

    // =========================
    // MEMPERBARUI PRIORITAS
    // =========================
    public void refreshPrioritas() {

        modelTabel.setRowCount(0);

        PrioritasRestok[] daftar
                = service.getPrioritasRestok();

        int totalKekurangan = 0;

        for (PrioritasRestok prioritas : daftar) {

            modelTabel.addRow(new Object[]{
                prioritas.getKodeJenis(),
                prioritas.getNamaJenis(),
                prioritas.getStokBaik(),
                prioritas.getBatasMinimum(),
                prioritas.getKekurangan()
            });

            totalKekurangan += prioritas.getKekurangan();
        }

        lblJumlahPrioritas.setText(
                String.valueOf(daftar.length)
        );

        lblTotalKekurangan.setText(
                totalKekurangan + " Unit"
        );

        if (daftar.length == 0) {
            lblTotalKekurangan.setText("0 Unit");
        }
    }
}
