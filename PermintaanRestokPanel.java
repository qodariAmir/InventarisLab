package InventarisLab;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class PermintaanRestokPanel extends JPanel {

    private InventarisService service;
    private Runnable aksiSetelahPenerimaan;
    private Akun akunAktif;

    private JTextField txtIdPermintaan;
    private JTextField txtJumlah;

    private JComboBox<JenisBarang> cmbJenis;

    private DefaultTableModel modelTabel;
    private JLabel lblJumlahAntrean;
    private JLabel lblStatus;
    private JButton btnProses;
    private boolean sedangDiproses = false;

    private final Color WARNA_BACKGROUND = new Color(245, 247, 250);
    private final Color WARNA_BIRU = new Color(41, 98, 255);
    private final Color WARNA_HIJAU = new Color(22, 163, 74);
    private final Color WARNA_TEKS = new Color(45, 55, 72);

    public PermintaanRestokPanel(
            InventarisService service,
            Runnable aksiSetelahPenerimaan,
            Akun akunAktif) {

        this.service = service;
        this.aksiSetelahPenerimaan = aksiSetelahPenerimaan;
        this.akunAktif = akunAktif;

        setLayout(new BorderLayout(15, 15));
        setBackground(WARNA_BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header halaman
        JPanel panelHeader = new JPanel();
        panelHeader.setLayout(new BoxLayout(panelHeader, BoxLayout.Y_AXIS));
        panelHeader.setBackground(WARNA_BACKGROUND);

        JLabel judul = new JLabel("Permintaan Restok Barang");
        judul.setFont(new Font("Arial", Font.BOLD, 23));
        judul.setForeground(WARNA_TEKS);

        JLabel deskripsi = new JLabel(
                "Kelola antrean permintaan penambahan stok barang laboratorium."
        );
        deskripsi.setFont(new Font("Arial", Font.PLAIN, 13));
        deskripsi.setForeground(new Color(110, 120, 135));

        panelHeader.add(judul);
        panelHeader.add(Box.createVerticalStrut(5));
        panelHeader.add(deskripsi);

        add(panelHeader, BorderLayout.NORTH);

        // Konten utama
        JPanel panelUtama = new JPanel(new BorderLayout(15, 15));
        panelUtama.setBackground(WARNA_BACKGROUND);

        panelUtama.add(buatFormPermintaan(), BorderLayout.NORTH);
        panelUtama.add(buatTabelAntrean(), BorderLayout.CENTER);

        add(panelUtama, BorderLayout.CENTER);

        refreshComboJenis();
        refreshAntrean();
    }

    private JPanel buatFormPermintaan() {

        JPanel panel = new JPanel(new BorderLayout(10, 15));
        panel.setBackground(Color.WHITE);

        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 230, 238)),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)
        ));

        JLabel judulForm = new JLabel("Tambah Permintaan Restok");
        judulForm.setFont(new Font("Arial", Font.BOLD, 16));
        judulForm.setForeground(WARNA_TEKS);

        panel.add(judulForm, BorderLayout.NORTH);

        // Form input
        JPanel panelInput = new JPanel(new GridLayout(1, 4, 15, 10));
        panelInput.setBackground(Color.WHITE);

        txtIdPermintaan = new JTextField();
        txtJumlah = new JTextField();
        cmbJenis = new JComboBox<>();

        aturTextField(txtIdPermintaan);
        aturTextField(txtJumlah);
        aturComboBox(cmbJenis);

        panelInput.add(buatInputGroup("ID Permintaan", txtIdPermintaan));
        panelInput.add(buatInputGroup("Jenis Barang", cmbJenis));
        panelInput.add(buatInputGroup("Jumlah Permintaan", txtJumlah));

        JButton btnTambah = buatTombol(
                "Tambah ke Antrean", WARNA_BIRU
        );

        JPanel panelTombol = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 0, 0)
        );
        panelTombol.setBackground(Color.WHITE);
        panelTombol.add(btnTambah);

        panelInput.add(panelTombol);
        panelTombol.setBorder(
                BorderFactory.createEmptyBorder(20, 0, 0, 0)
        );

        panel.add(panelInput, BorderLayout.CENTER);

        btnTambah.addActionListener(e -> tambahPermintaan());

        return panel;
    }

    private JPanel buatTabelAntrean() {

        JPanel panel = new JPanel(new BorderLayout(10, 15));
        panel.setBackground(Color.WHITE);

        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 230, 238)),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)
        ));

        // Judul tabel
        JLabel judulTabel = new JLabel("Daftar Antrean Permintaan");
        judulTabel.setFont(new Font("Arial", Font.BOLD, 16));
        judulTabel.setForeground(WARNA_TEKS);

        panel.add(judulTabel, BorderLayout.NORTH);

        // Model tabel
        String[] kolom = {
            "ID Permintaan",
            "Kode Jenis",
            "Nama Barang",
            "Jumlah"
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
        JTableHeader header = tabel.getTableHeader();

        header.setPreferredSize(new Dimension(0, 43));
        header.setFont(new Font("Arial", Font.BOLD, 12));
        header.setBackground(new Color(23, 45, 77));
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);
        header.setResizingAllowed(false);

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
                    int column) {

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

        JScrollPane scrollTabel = new JScrollPane(tabel);
        scrollTabel.setBorder(BorderFactory.createLineBorder(
                new Color(230, 234, 240)
        ));

        panel.add(scrollTabel, BorderLayout.CENTER);

        // Bagian bawah tabel
        JPanel panelBawah = new JPanel(new BorderLayout(10, 10));
        panelBawah.setBackground(Color.WHITE);

        lblJumlahAntrean = new JLabel("Jumlah antrean: 0");
        lblJumlahAntrean.setFont(new Font("Arial", Font.BOLD, 14));
        lblJumlahAntrean.setForeground(new Color(23, 45, 77));

        lblStatus = new JLabel("MENUNGGU PERMINTAAN");
        lblStatus.setFont(new Font("Arial", Font.BOLD, 11));
        lblStatus.setForeground(new Color(100, 116, 139));

        JButton btnRefresh = buatTombol(
                "Muat Ulang", new Color(100, 116, 139)
        );

        btnProses = buatTombol(
                "Proses Permintaan", WARNA_HIJAU
        );
        btnProses.setVisible(akunAktif.isAdmin());

        JPanel panelTombol = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        panelTombol.setBackground(Color.WHITE);

        panelTombol.add(btnRefresh);
        panelTombol.add(btnProses);

        JPanel panelInformasi = new JPanel(
                new GridLayout(2, 1, 0, 7)
        );

        panelInformasi.setBackground(Color.WHITE);
        panelInformasi.setBorder(
                BorderFactory.createEmptyBorder(5, 0, 5, 0)
        );

        panelInformasi.add(lblJumlahAntrean);
        panelInformasi.add(lblStatus);

        panelBawah.add(panelInformasi, BorderLayout.WEST);
        panelBawah.add(panelTombol, BorderLayout.EAST);

        panel.add(panelBawah, BorderLayout.SOUTH);

        btnRefresh.addActionListener(e -> refreshAntrean());
        btnProses.addActionListener(e -> prosesPermintaan());

        return panel;
    }

    private JPanel buatInputGroup(String teks, JComponent komponen) {

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Color.WHITE);

        JLabel label = new JLabel(teks);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(WARNA_TEKS);

        panel.add(label, BorderLayout.NORTH);
        panel.add(komponen, BorderLayout.CENTER);

        return panel;
    }

    private void aturTextField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(150, 34));

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 218, 230)),
                BorderFactory.createEmptyBorder(5, 9, 5, 9)
        ));
    }

    private void aturComboBox(JComboBox<JenisBarang> combo) {

        combo.setFont(new Font("Arial", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(new Dimension(150, 34));
    }

    private JButton buatTombol(String teks, Color warna) {

        JButton tombol = new JButton(teks);

        tombol.setFont(new Font("Arial", Font.BOLD, 12));
        tombol.setForeground(Color.WHITE);
        tombol.setBackground(warna);

        tombol.setFocusPainted(false);
        tombol.setBorderPainted(false);
        tombol.setOpaque(true);

        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tombol.setPreferredSize(new Dimension(155, 38));

        tombol.setBorder(
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
        );

        Color warnaAsli = warna;
        Color warnaHover = warna.darker();

        tombol.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (tombol.isEnabled()) {
                    tombol.setBackground(warnaHover);
                }
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                tombol.setBackground(warnaAsli);
            }
        });

        return tombol;
    }

    private void tambahPermintaan() {

        String id = txtIdPermintaan.getText().trim();
        String teksJumlah = txtJumlah.getText().trim();

        JenisBarang jenis
                = (JenisBarang) cmbJenis.getSelectedItem();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "ID permintaan harus diisi!");
            return;
        }

        if (jenis == null) {
            JOptionPane.showMessageDialog(this,
                    "Tambahkan jenis barang terlebih dahulu!");
            return;
        }

        if (teksJumlah.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Jumlah permintaan harus diisi!");
            return;
        }

        try {

            int jumlah = Integer.parseInt(teksJumlah);

            if (jumlah <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Jumlah permintaan harus lebih dari nol!");
                return;
            }

            boolean berhasil = service.tambahPermintaan(
                    id,
                    jenis.getKodeJenis(),
                    jumlah
            );

            if (berhasil) {

                JOptionPane.showMessageDialog(this,
                        "Permintaan berhasil ditambahkan ke antrean!");

                txtIdPermintaan.setText("");
                txtJumlah.setText("");

                refreshAntrean();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Permintaan gagal ditambahkan!\n"
                        + "Periksa kemungkinan ID duplikat "
                        + "atau kapasitas antrean penuh.");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Jumlah permintaan harus berupa bilangan bulat!");
        }
    }

    private void prosesPermintaan() {

        if (!akunAktif.isAdmin()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Anda tidak memiliki hak akses untuk memproses permintaan!",
                    "Akses Ditolak",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        // Mencegah pemrosesan permintaan secara bersamaan
        if (sedangDiproses) {
            return;
        }

        // Mengambil permintaan dari antrean
        PermintaanRestok permintaan = service.prosesPermintaan(akunAktif);

        if (permintaan == null) {
            JOptionPane.showMessageDialog(this,
                    "Antrean permintaan masih kosong!\n"
                    + "Tidak ada permintaan yang dapat diproses.");
            return;
        }

        // Memperbarui tabel antrean
        refreshAntrean();

        // Menandai proses penerimaan sedang berlangsung
        sedangDiproses = true;
        btnProses.setEnabled(false);
        btnProses.setText("Memproses...");
        btnProses.setBackground(new Color(148, 163, 184));

        lblStatus.setText("SEDANG DALAM PERJALANAN");
        lblStatus.setForeground(new Color(37, 99, 235));

        // Simulasi waktu pengiriman selama 3 detik
        Timer timer = new Timer(3000, e -> {

            // Menambahkan barang ke inventaris
            boolean berhasil = service.terimaPermintaan(permintaan, akunAktif);

            sedangDiproses = false;
            btnProses.setEnabled(true);
            btnProses.setText("Proses Permintaan");
            btnProses.setBackground(WARNA_HIJAU);

            if (berhasil) {

                // Memperbarui dashboard, data barang, dan prioritas restok
                if (aksiSetelahPenerimaan != null) {
                    aksiSetelahPenerimaan.run();
                }

                lblStatus.setText("PENERIMAAN BERHASIL");
                lblStatus.setForeground(new Color(22, 163, 74));

                JOptionPane.showMessageDialog(this,
                        "Penerimaan restok berhasil!\n\n"
                        + "ID Permintaan: "
                        + permintaan.getIdPermintaan()
                        + "\nNama Barang: "
                        + permintaan.getNamaJenis()
                        + "\nJumlah diterima: "
                        + permintaan.getJumlahPermintaan()
                        + "\nKondisi barang: BAIK"
                        + "\n\nBarang telah ditambahkan "
                        + "ke inventaris secara otomatis.",
                        "Penerimaan Restok",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                lblStatus.setText("PENERIMAAN GAGAL");
                lblStatus.setForeground(new Color(220, 38, 38));

                JOptionPane.showMessageDialog(this,
                        "Penerimaan barang gagal!\n"
                        + "Silakan periksa kembali data inventaris.",
                        "Penerimaan Gagal",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // Timer hanya dijalankan satu kali
        timer.setRepeats(false);
        timer.start();
    }

    public void refreshComboJenis() {

        cmbJenis.removeAllItems();

        JenisBarang[] daftar = service.getDaftarJenis();

        for (JenisBarang jenis : daftar) {
            cmbJenis.addItem(jenis);
        }
    }

    private void refreshAntrean() {

        modelTabel.setRowCount(0);

        PermintaanRestok[] daftar = service.getAntrean();

        for (PermintaanRestok permintaan : daftar) {

            modelTabel.addRow(new Object[]{
                permintaan.getIdPermintaan(),
                permintaan.getKodeJenis(),
                permintaan.getNamaJenis(),
                permintaan.getJumlahPermintaan()
            });
        }

        lblJumlahAntrean.setText(
                "Jumlah antrean: " + daftar.length
        );
    }
}
