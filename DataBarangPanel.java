package InventarisLab;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import javax.swing.table.JTableHeader;
import javax.swing.table.DefaultTableCellRenderer;
import java.util.Arrays;

public class DataBarangPanel extends JPanel {

    private InventarisService service;
    private DashboardPanel dashboardPanel;
    private Akun akunAktif;

    private JTextField txtKodeJenis, txtNamaJenis, txtKategori;
    private JTextField txtBatasMinimum, txtHarga;

    private JTextField txtKodeInventaris, txtLokasi, txtKeterangan;
    private JTextField txtPencarian;
    private JComboBox<JenisBarang> cmbJenis;
    private JComboBox<KondisiBarang> cmbKondisi;

    private DefaultTableModel modelTabel;
    private JTable tabelBarang;
    private PrioritasRestokPanel prioritasRestokPanel;

    public DataBarangPanel(
            InventarisService service,
            DashboardPanel dashboardPanel,
            PrioritasRestokPanel prioritasRestokPanel,
            Akun akunAktif) {

        this.service = service;
        this.dashboardPanel = dashboardPanel;
        this.prioritasRestokPanel = prioritasRestokPanel;
        this.akunAktif = akunAktif;

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Header halaman
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel judul = new JLabel("Data Barang");
        judul.setFont(new Font("Arial", Font.BOLD, 25));
        judul.setForeground(new Color(30, 45, 65));

        JLabel deskripsi = new JLabel(
                "Pengelolaan jenis barang dan unit inventaris laboratorium"
        );
        deskripsi.setFont(new Font("Arial", Font.PLAIN, 13));
        deskripsi.setForeground(new Color(110, 120, 135));

        header.add(judul);
        header.add(Box.createVerticalStrut(7));
        header.add(deskripsi);

        add(header, BorderLayout.NORTH);

        // Konten utama
        JPanel panelUtama = new JPanel();
        panelUtama.setLayout(new BoxLayout(panelUtama, BoxLayout.Y_AXIS));
        panelUtama.setBackground(new Color(245, 247, 250));

        JPanel formJenis = buatFormJenis();
        JPanel formBarang = buatFormBarang();
        JPanel tabel = buatTabelBarang();

        formJenis.setAlignmentX(Component.LEFT_ALIGNMENT);
        formBarang.setAlignmentX(Component.LEFT_ALIGNMENT);
        tabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelUtama.add(formJenis);
        panelUtama.add(Box.createVerticalStrut(15));
        panelUtama.add(formBarang);
        panelUtama.add(Box.createVerticalStrut(15));
        panelUtama.add(tabel);

        JScrollPane scrollUtama = new JScrollPane(panelUtama);
        scrollUtama.setBorder(null);
        scrollUtama.getVerticalScrollBar().setUnitIncrement(16);
        scrollUtama.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        add(scrollUtama, BorderLayout.CENTER);

        refreshTabel();
    }

    private JPanel buatFormJenis() {

        JPanel panel = new JPanel(new GridLayout(3, 4, 12, 12));

        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 237)),
                BorderFactory.createTitledBorder(
                        BorderFactory.createEmptyBorder(12, 12, 12, 12),
                        "Pengelolaan Jenis Barang"
                )
        ));

        txtKodeJenis = new JTextField();
        txtNamaJenis = new JTextField();
        txtKategori = new JTextField();
        txtBatasMinimum = new JTextField();
        txtHarga = new JTextField();

        aturTextField(
                txtKodeJenis, txtNamaJenis, txtKategori,
                txtBatasMinimum, txtHarga
        );

        JButton btnTambah = buatTombol(
                "Tambah Jenis", new Color(39, 110, 180)
        );

        JButton btnHapusJenis = buatTombol(
                "Hapus Jenis", new Color(195, 65, 65)
        );

        panel.add(buatLabel("Kode Jenis"));
        panel.add(txtKodeJenis);

        panel.add(buatLabel("Nama Jenis"));
        panel.add(txtNamaJenis);

        panel.add(buatLabel("Kategori"));
        panel.add(txtKategori);

        panel.add(buatLabel("Batas Minimum"));
        panel.add(txtBatasMinimum);

        panel.add(buatLabel("Harga Satuan"));
        panel.add(txtHarga);

        panel.add(new JLabel(""));

        JPanel panelAksi = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 0)
        );
        panelAksi.setBackground(Color.WHITE);

        panelAksi.add(btnTambah);
        panelAksi.add(btnHapusJenis);

        panel.add(panelAksi);

        panel.setVisible(akunAktif.isAdmin());

        btnTambah.addActionListener(e -> tambahJenis());
        btnHapusJenis.addActionListener(e -> hapusJenis());

        return panel;
    }

    private JPanel buatFormBarang() {

        JPanel panel = new JPanel(new GridLayout(3, 4, 12, 12));

        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 237)),
                BorderFactory.createTitledBorder(
                        BorderFactory.createEmptyBorder(12, 12, 12, 12),
                        "Tambah Unit Barang"
                )
        ));

        txtKodeInventaris = new JTextField();
        txtLokasi = new JTextField();
        txtKeterangan = new JTextField();

        cmbJenis = new JComboBox<>();
        cmbKondisi = new JComboBox<>(KondisiBarang.values());

        aturTextField(
                txtKodeInventaris, txtLokasi, txtKeterangan
        );

        aturComboBox(cmbJenis, cmbKondisi);

        JButton btnTambah = buatTombol(
                "Tambah Barang", new Color(39, 145, 90)
        );

        panel.add(buatLabel("Kode Inventaris"));
        panel.add(txtKodeInventaris);

        panel.add(buatLabel("Jenis Barang"));
        panel.add(cmbJenis);

        panel.add(buatLabel("Kondisi"));
        panel.add(cmbKondisi);

        panel.add(buatLabel("Lokasi"));
        panel.add(txtLokasi);

        panel.add(buatLabel("Keterangan"));
        panel.add(txtKeterangan);

        panel.add(new JLabel(""));
        panel.add(btnTambah);

        panel.setVisible(akunAktif.isAdmin());

        btnTambah.addActionListener(e -> tambahBarang());

        return panel;
    }

    private JPanel buatTabelBarang() {

        JPanel panel = new JPanel(new BorderLayout(10, 12));

        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 237)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        // Header tabel dan pencarian
        JPanel panelHeader = new JPanel(new BorderLayout(10, 10));
        panelHeader.setBackground(Color.WHITE);

        JLabel judulTabel = new JLabel("Daftar Inventaris Barang");
        judulTabel.setFont(new Font("Arial", Font.BOLD, 17));
        judulTabel.setForeground(new Color(30, 45, 65));

        JPanel panelCari = new JPanel(new BorderLayout(8, 0));
        panelCari.setBackground(Color.WHITE);

        txtPencarian = new JTextField();
        txtPencarian.setFont(new Font("Arial", Font.PLAIN, 12));
        txtPencarian.setPreferredSize(new Dimension(250, 35));
        txtPencarian.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 222, 232)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        JLabel lblCari = new JLabel("Cari Barang:");
        lblCari.setFont(new Font("Arial", Font.BOLD, 12));

        JButton btnResetCari = buatTombol(
                "Reset", new Color(90, 105, 125)
        );

        panelCari.add(lblCari, BorderLayout.WEST);
        panelCari.add(txtPencarian, BorderLayout.CENTER);
        panelCari.add(btnResetCari, BorderLayout.EAST);

        panelHeader.add(judulTabel, BorderLayout.NORTH);
        panelHeader.add(panelCari, BorderLayout.SOUTH);

        panel.add(panelHeader, BorderLayout.NORTH);

// Pencarian otomatis saat pengguna mengetik
        txtPencarian.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                cariBarang();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                cariBarang();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                cariBarang();
            }
        });

// Mengosongkan pencarian
        btnResetCari.addActionListener(e -> {
            txtPencarian.setText("");
        });

        String[] kolom = {
            "Kode Inventaris",
            "Jenis Barang",
            "Kondisi",
            "Lokasi",
            "Keterangan"
        };

        modelTabel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelBarang = new JTable(modelTabel);

        tabelBarang.setRowHeight(40);
        tabelBarang.setFont(new Font("Arial", Font.PLAIN, 12));
        tabelBarang.setForeground(new Color(55, 65, 80));
        tabelBarang.setBackground(Color.WHITE);

        tabelBarang.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tabelBarang.setSelectionBackground(new Color(220, 235, 250));
        tabelBarang.setSelectionForeground(new Color(30, 45, 65));

        tabelBarang.setShowVerticalLines(false);
        tabelBarang.setShowHorizontalLines(true);
        tabelBarang.setGridColor(new Color(238, 241, 246));

        tabelBarang.setIntercellSpacing(new Dimension(0, 1));
        tabelBarang.setFillsViewportHeight(true);

// Header tabel
        JTableHeader header = tabelBarang.getTableHeader();

        header.setPreferredSize(new Dimension(0, 43));
        header.setFont(new Font("Arial", Font.BOLD, 12));
        header.setBackground(new Color(23, 45, 77));
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);
        header.setResizingAllowed(false);

// Renderer isi tabel
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column) {

                Component komponen = super.getTableCellRendererComponent(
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
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));

                return komponen;
            }
        };

        for (int i = 0; i < tabelBarang.getColumnCount(); i++) {
            tabelBarang.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(renderer);
        }

        JScrollPane scrollPane = new JScrollPane(tabelBarang);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(new Color(230, 234, 240))
        );

        panel.add(scrollPane, BorderLayout.CENTER);

        // Tombol pengelolaan
        JPanel panelTombol = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 5)
        );
        panelTombol.setBackground(Color.WHITE);

        JButton btnUbah = buatTombol(
                "Ubah Kondisi", new Color(220, 155, 40)
        );

        JButton btnUbahLokasi = buatTombol(
                "Ubah Lokasi", new Color(39, 110, 180)
        );

        JButton btnHapus = buatTombol(
                "Hapus Barang", new Color(195, 65, 65)
        );

        boolean admin = akunAktif.isAdmin();

        btnUbah.setVisible(admin);
        btnUbahLokasi.setVisible(admin);
        btnHapus.setVisible(admin);

        JButton btnRefresh = buatTombol(
                "Muat Ulang", new Color(90, 105, 125)
        );

        panelTombol.add(btnUbah);
        panelTombol.add(btnUbahLokasi);
        panelTombol.add(btnHapus);
        panelTombol.add(btnRefresh);

        panel.add(panelTombol, BorderLayout.SOUTH);

        btnUbah.addActionListener(e -> ubahKondisiBarang());
        btnUbahLokasi.addActionListener(e -> ubahLokasiBarang());
        btnHapus.addActionListener(e -> hapusBarang());
        btnRefresh.addActionListener(e -> refreshTabel());

        return panel;
    }

    private JLabel buatLabel(String teks) {

        JLabel label = new JLabel(teks);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(new Color(65, 75, 90));

        return label;
    }

    private void aturTextField(JTextField... fields) {

        for (JTextField field : fields) {

            field.setFont(new Font("Arial", Font.PLAIN, 12));
            field.setPreferredSize(new Dimension(120, 32));

            field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(215, 222, 232)
                    ),
                    BorderFactory.createEmptyBorder(5, 8, 5, 8)
            ));
        }
    }

    private void aturComboBox(JComboBox<?>... combos) {

        for (JComboBox<?> combo : combos) {

            combo.setFont(new Font("Arial", Font.PLAIN, 12));
            combo.setBackground(Color.WHITE);
            combo.setPreferredSize(new Dimension(120, 32));
        }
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
        tombol.setBorder(
                BorderFactory.createEmptyBorder(9, 15, 9, 15)
        );

        return tombol;
    }

    private void tambahJenis() {

        if (!akunAktif.isAdmin()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Anda tidak memiliki hak akses untuk melakukan tindakan ini!",
                    "Akses Ditolak",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Mengambil data dari form
        String kode = txtKodeJenis.getText().trim();
        String nama = txtNamaJenis.getText().trim();
        String kategori = txtKategori.getText().trim();
        String teksBatas = txtBatasMinimum.getText().trim();
        String teksHarga = txtHarga.getText().trim();

        // Validasi kolom kosong
        if (kode.isEmpty() || nama.isEmpty()
                || kategori.isEmpty() || teksBatas.isEmpty()
                || teksHarga.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Semua data jenis barang harus diisi!");
            return;
        }

        try {
            int batasMinimum = Integer.parseInt(teksBatas);
            double harga = Double.parseDouble(teksHarga);

            // Validasi batas minimum
            if (batasMinimum <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Batas minimum harus lebih dari 0!");
                return;
            }

            // Validasi harga
            if (harga < 0) {
                JOptionPane.showMessageDialog(this,
                        "Harga tidak boleh negatif!");
                return;
            }

            JenisBarang jenis = new JenisBarang(
                    kode, nama, kategori, batasMinimum, harga);

            if (service.tambahJenisBarang(jenis, akunAktif)) {

                JOptionPane.showMessageDialog(this,
                        "Jenis barang berhasil ditambahkan!");

                kosongkanFormJenis();
                refreshComboJenis();

            } else {
                JOptionPane.showMessageDialog(this,
                        "Kode jenis sudah digunakan atau kapasitas penuh!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Batas minimum harus berupa bilangan bulat "
                    + "dan harga harus berupa angka!");
        }
    }

    private void hapusJenis() {

        // Memeriksa hak akses
        if (!akunAktif.isAdmin()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Anda tidak memiliki hak akses untuk melakukan tindakan ini!",
                    "Akses Ditolak",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Mengambil kode jenis barang
        String kode = txtKodeJenis.getText().trim();

        if (kode.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Masukkan kode jenis barang yang ingin dihapus!"
            );
            txtKodeJenis.requestFocus();
            return;
        }

        // Memeriksa keberadaan jenis barang
        JenisBarang jenis = service.cariJenisBarang(kode);

        if (jenis == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Jenis barang dengan kode tersebut tidak ditemukan!"
            );
            return;
        }

        // Konfirmasi penghapusan
        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Apakah kamu yakin ingin menghapus jenis barang berikut?\n\n"
                + "Kode Jenis: " + jenis.getKodeJenis() + "\n"
                + "Nama Jenis: " + jenis.getNamaJenis() + "\n"
                + "Kategori: " + jenis.getKategori() + "\n\n"
                + "Penghapusan tidak dapat dilakukan jika jenis barang "
                + "masih digunakan oleh inventaris atau antrean restok.",
                "Konfirmasi Hapus Jenis Barang",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        // Menghapus melalui service
        boolean berhasil = service.hapusJenisBarang(kode, akunAktif);

        if (berhasil) {

            JOptionPane.showMessageDialog(
                    this,
                    "Jenis barang berhasil dihapus!"
            );

            kosongkanFormJenis();
            refreshComboJenis();
            dashboardPanel.refreshDashboard();
            prioritasRestokPanel.refreshPrioritas();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Jenis barang tidak dapat dihapus!\n\n"
                    + "Pastikan tidak ada unit inventaris atau "
                    + "permintaan restok yang masih menggunakan "
                    + "jenis barang tersebut.",
                    "Penghapusan Ditolak",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void tambahBarang() {

        if (!akunAktif.isAdmin()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Anda tidak memiliki hak akses untuk melakukan tindakan ini!",
                    "Akses Ditolak",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String kode = txtKodeInventaris.getText().trim();
        String lokasi = txtLokasi.getText().trim();
        String keterangan = txtKeterangan.getText().trim();

        JenisBarang jenis = (JenisBarang) cmbJenis.getSelectedItem();
        KondisiBarang kondisi = (KondisiBarang) cmbKondisi.getSelectedItem();

        // Validasi kode inventaris
        if (kode.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Kode inventaris harus diisi!");
            return;
        }

        // Validasi lokasi
        if (lokasi.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Lokasi barang harus diisi!");
            return;
        }

        // Validasi jenis barang
        if (jenis == null) {
            JOptionPane.showMessageDialog(this,
                    "Tambahkan jenis barang terlebih dahulu!");
            return;
        }

        // Validasi kondisi barang
        if (kondisi == null) {
            JOptionPane.showMessageDialog(this,
                    "Kondisi barang harus dipilih!");
            return;
        }

        Barang barang = new Barang(
                kode, jenis, kondisi, lokasi, keterangan);

        if (service.tambahBarang(barang, akunAktif)) {

            JOptionPane.showMessageDialog(this,
                    "Barang berhasil ditambahkan!");

            kosongkanFormBarang();
            refreshTabel();
            dashboardPanel.refreshDashboard();
            prioritasRestokPanel.refreshPrioritas();

        } else {
            JOptionPane.showMessageDialog(this,
                    "Kode inventaris sudah digunakan atau jenis tidak ditemukan!");
        }
    }

    private void ubahKondisiBarang() {

        if (!akunAktif.isAdmin()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Anda tidak memiliki hak akses untuk melakukan tindakan ini!",
                    "Akses Ditolak",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Memeriksa apakah pengguna memilih barang
        int baris = tabelBarang.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih barang yang ingin diubah kondisinya!");
            return;
        }

        // Mengambil kode inventaris
        String kode = modelTabel.getValueAt(baris, 0).toString();

        // Mengambil kondisi barang saat ini
        Barang barang = service.cariBarang(kode);

        if (barang == null) {
            JOptionPane.showMessageDialog(this,
                    "Data barang tidak ditemukan!");
            return;
        }

        KondisiBarang kondisiLama = barang.getKondisi();

        // Menampilkan pilihan kondisi baru
        KondisiBarang[] pilihan = KondisiBarang.values();

        KondisiBarang kondisiBaru = (KondisiBarang) JOptionPane.showInputDialog(
                this,
                "Kondisi saat ini: " + kondisiLama
                + "\nPilih kondisi barang yang baru:",
                "Ubah Kondisi Barang",
                JOptionPane.QUESTION_MESSAGE,
                null,
                pilihan,
                kondisiLama
        );

        // Jika pengguna membatalkan pilihan
        if (kondisiBaru == null) {
            return;
        }

        // Memeriksa apakah kondisi berubah
        if (kondisiBaru == kondisiLama) {
            JOptionPane.showMessageDialog(this,
                    "Kondisi barang tidak mengalami perubahan!");
            return;
        }

        boolean berhasil = service.ubahKondisi(kode, kondisiBaru, akunAktif);

        if (berhasil) {

            JOptionPane.showMessageDialog(this,
                    "Kondisi barang berhasil diperbarui!");

            refreshTabel();
            dashboardPanel.refreshDashboard();
            prioritasRestokPanel.refreshPrioritas();

        } else {
            JOptionPane.showMessageDialog(this,
                    "Gagal mengubah kondisi barang!");
        }
    }

    private void ubahLokasiBarang() {

        if (!akunAktif.isAdmin()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Anda tidak memiliki hak akses untuk melakukan tindakan ini!",
                    "Akses Ditolak",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Memeriksa apakah pengguna memilih barang
        int baris = tabelBarang.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih barang yang ingin diubah lokasinya!");
            return;
        }

        // Mengambil kode inventaris
        String kode = modelTabel.getValueAt(baris, 0).toString();

        // Mencari data barang
        Barang barang = service.cariBarang(kode);

        if (barang == null) {
            JOptionPane.showMessageDialog(this,
                    "Data barang tidak ditemukan!");
            return;
        }

        // Mengambil lokasi saat ini
        String lokasiLama = barang.getLokasi();

        // Memasukkan lokasi baru
        String lokasiBaru = JOptionPane.showInputDialog(
                this,
                "Lokasi saat ini: " + lokasiLama
                + "\nMasukkan lokasi penyimpanan baru:",
                "Ubah Lokasi Barang",
                JOptionPane.QUESTION_MESSAGE
        );

        // Jika pengguna membatalkan
        if (lokasiBaru == null) {
            return;
        }

        // Validasi lokasi kosong
        if (lokasiBaru.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Lokasi baru tidak boleh kosong!");
            return;
        }

        // Memeriksa apakah lokasi berubah
        if (lokasiBaru.trim().equalsIgnoreCase(lokasiLama)) {
            JOptionPane.showMessageDialog(this,
                    "Lokasi barang tidak mengalami perubahan!");
            return;
        }

        // Memperbarui lokasi melalui service
        boolean berhasil = service.ubahLokasi(kode, lokasiBaru, akunAktif);

        if (berhasil) {

            JOptionPane.showMessageDialog(this,
                    "Lokasi barang berhasil diperbarui!");

            refreshTabel();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Gagal mengubah lokasi barang!");
        }
    }

    private void hapusBarang() {

        if (!akunAktif.isAdmin()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Anda tidak memiliki hak akses untuk melakukan tindakan ini!",
                    "Akses Ditolak",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Memeriksa apakah pengguna memilih barang
        int baris = tabelBarang.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih barang yang ingin dihapus!");
            return;
        }

        // Mengambil kode inventaris
        String kode = modelTabel.getValueAt(baris, 0).toString();

        // Memeriksa keberadaan barang
        Barang barang = service.cariBarang(kode);

        if (barang == null) {
            JOptionPane.showMessageDialog(this,
                    "Data barang tidak ditemukan!");
            refreshTabel();
            return;
        }

        // Mengambil informasi barang
        String nama = barang.getJenisBarang().getNamaJenis();
        KondisiBarang kondisi = barang.getKondisi();

        // Konfirmasi penghapusan
        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Apakah kamu yakin ingin menghapus barang berikut?\n\n"
                + "Kode Inventaris: " + kode + "\n"
                + "Nama Barang: " + nama + "\n"
                + "Kondisi: " + kondisi,
                "Konfirmasi Hapus Barang",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            boolean berhasil = service.hapusBarang(kode, akunAktif);

            if (berhasil) {

                JOptionPane.showMessageDialog(this,
                        "Barang berhasil dihapus!");

                refreshTabel();
                dashboardPanel.refreshDashboard();
                prioritasRestokPanel.refreshPrioritas();

            } else {
                JOptionPane.showMessageDialog(this,
                        "Barang gagal dihapus!");
            }
        }
    }

    private void refreshComboJenis() {

        cmbJenis.removeAllItems();

        // Mengambil seluruh jenis barang
        JenisBarang[] daftar = service.getDaftarJenis();

        // Mengurutkan berdasarkan nama jenis barang A-Z
        Arrays.sort(
                daftar,
                (a, b) -> String.CASE_INSENSITIVE_ORDER.compare(
                        a.getNamaJenis(),
                        b.getNamaJenis()
                )
        );

        // Memasukkan jenis barang yang sudah diurutkan
        for (JenisBarang jenis : daftar) {
            cmbJenis.addItem(jenis);
        }
    }

    // Mencari barang berdasarkan beberapa atribut
    private void cariBarang() {

        String kataKunci = txtPencarian.getText()
                .trim()
                .toLowerCase();

        modelTabel.setRowCount(0);

        Barang[] daftar = service.getDaftarBarang();

        // Urutkan berdasarkan nama jenis barang A-Z
        // Jika jenis sama, urutkan berdasarkan kode inventaris
        Arrays.sort(daftar, (a, b) -> {

            int hasilNama = String.CASE_INSENSITIVE_ORDER.compare(
                    a.getJenisBarang().getNamaJenis(),
                    b.getJenisBarang().getNamaJenis()
            );

            if (hasilNama != 0) {
                return hasilNama;
            }

            return String.CASE_INSENSITIVE_ORDER.compare(
                    a.getKodeInventaris(),
                    b.getKodeInventaris()
            );
        });

        for (Barang barang : daftar) {

            String kode = barang.getKodeInventaris().toLowerCase();

            String nama = barang.getJenisBarang()
                    .getNamaJenis().toLowerCase();

            String kategori = barang.getJenisBarang()
                    .getKategori().toLowerCase();

            String lokasi = barang.getLokasi().toLowerCase();

            // Memeriksa kecocokan kata kunci
            if (kode.contains(kataKunci)
                    || nama.contains(kataKunci)
                    || kategori.contains(kataKunci)
                    || lokasi.contains(kataKunci)) {

                modelTabel.addRow(new Object[]{
                    barang.getKodeInventaris(),
                    barang.getJenisBarang().getNamaJenis(),
                    barang.getKondisi(),
                    barang.getLokasi(),
                    barang.getKeterangan()
                });
            }
        }
    }

    private void refreshTabel() {
        cariBarang();
    }

    // Memperbarui seluruh tampilan setelah penerimaan restok
    public void refreshDataSetelahRestok() {

        // Memperbarui tabel barang
        refreshTabel();

        // Memperbarui statistik dashboard
        dashboardPanel.refreshDashboard();

        // Memperbarui prioritas restok
        prioritasRestokPanel.refreshPrioritas();
    }

    private void kosongkanFormJenis() {
        txtKodeJenis.setText("");
        txtNamaJenis.setText("");
        txtKategori.setText("");
        txtBatasMinimum.setText("");
        txtHarga.setText("");
    }

    private void kosongkanFormBarang() {
        txtKodeInventaris.setText("");
        txtLokasi.setText("");
        txtKeterangan.setText("");
    }
}
