package InventarisLab;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private JPanel mainPanel;
    private CardLayout cardLayout;

    private InventarisService service;
    private ManajemenAkun manajemenAkun;
    private Akun akunAktif;

    private DashboardPanel dashboardPanel;
    private DataBarangPanel dataBarangPanel;
    private PrioritasRestokPanel prioritasRestokPanel;
    private PermintaanRestokPanel permintaanRestokPanel;
    private ManajemenAkunPanel manajemenAkunPanel;

    private JButton btnDashboard;
    private JButton btnBarang;
    private JButton btnPrioritas;
    private JButton btnPermintaan;
    private JButton btnAkun;

    private Color warnaSidebar = new Color(23, 45, 77);
    private Color warnaTombol = new Color(39, 65, 99);
    private Color warnaAktif = new Color(39, 110, 180);
    private Color warnaLatar = new Color(245, 247, 250);

    public MainFrame(
            InventarisService service,
            ManajemenAkun manajemenAkun,
            Akun akunAktif) {

        this.service = service;
        this.manajemenAkun = manajemenAkun;
        this.akunAktif = akunAktif;

        setTitle("Aplikasi Inventaris Laboratorium Komputer");
        setSize(1100, 700);
        setMinimumSize(new Dimension(950, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Membuat seluruh panel aplikasi
        dashboardPanel = new DashboardPanel(service);
        prioritasRestokPanel = new PrioritasRestokPanel(service);

        dataBarangPanel = new DataBarangPanel(
                service,
                dashboardPanel,
                prioritasRestokPanel,
                akunAktif
        );

        permintaanRestokPanel = new PermintaanRestokPanel(
                service,
                () -> dataBarangPanel.refreshDataSetelahRestok(),
                akunAktif
        );

        manajemenAkunPanel = new ManajemenAkunPanel(
                manajemenAkun,
                akunAktif
        );

        // Membuat navigasi dan konten
        buatSidebar();
        buatAreaUtama();
    }

    private void buatSidebar() {

        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(warnaSidebar);

        // Identitas aplikasi
        JPanel panelJudul = new JPanel();
        panelJudul.setLayout(new BoxLayout(panelJudul, BoxLayout.Y_AXIS));
        panelJudul.setBackground(warnaSidebar);
        panelJudul.setBorder(
                BorderFactory.createEmptyBorder(30, 15, 35, 15)
        );

        JLabel judul = new JLabel("INVENTARIS LAB");
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("Arial", Font.BOLD, 19));
        judul.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subJudul = new JLabel("LABORATORIUM KOMPUTER");
        subJudul.setForeground(new Color(190, 205, 225));
        subJudul.setFont(new Font("Arial", Font.PLAIN, 10));
        subJudul.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelJudul.add(judul);
        panelJudul.add(Box.createVerticalStrut(8));
        panelJudul.add(subJudul);

        // Tombol navigasi
        JPanel menu = new JPanel(new GridLayout(5, 1, 0, 12));
        menu.setBackground(warnaSidebar);
        menu.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 20, 15)
        );

        btnDashboard = buatTombol("Dashboard");
        btnBarang = buatTombol("Data Barang");
        btnPrioritas = buatTombol("Prioritas Restok");
        btnPermintaan = buatTombol("Permintaan Restok");
        btnAkun = buatTombol("Manajemen Akun");
        btnAkun.setVisible(akunAktif.isAdmin());

        menu.add(btnDashboard);
        menu.add(btnBarang);
        menu.add(btnPrioritas);
        menu.add(btnPermintaan);
        menu.add(btnAkun);

        // Tombol Logout
        JButton btnLogout = buatTombol("Logout");

        btnLogout.setBackground(new Color(170, 55, 55));
        btnLogout.setHorizontalAlignment(SwingConstants.CENTER);
        btnLogout.addActionListener(e -> prosesLogout());

        JPanel panelLogout = new JPanel(new BorderLayout());
        panelLogout.setBackground(warnaSidebar);
        panelLogout.setBorder(
                BorderFactory.createEmptyBorder(0, 15, 10, 15)
        );

        panelLogout.add(btnLogout, BorderLayout.CENTER);

        // Informasi bagian bawah sidebar
        JLabel footer = new JLabel(
                "<html><center>Aplikasi Inventaris<br>"
                + "Laboratorium Komputer</center></html>",
                SwingConstants.CENTER
        );

        footer.setForeground(new Color(180, 195, 215));
        footer.setFont(new Font("Arial", Font.PLAIN, 11));
        footer.setBorder(
                BorderFactory.createEmptyBorder(15, 5, 20, 5)
        );

        sidebar.add(panelJudul, BorderLayout.NORTH);
        sidebar.add(menu, BorderLayout.CENTER);

        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.setBackground(warnaSidebar);

        panelBawah.add(panelLogout, BorderLayout.NORTH);
        panelBawah.add(footer, BorderLayout.SOUTH);

        sidebar.add(panelBawah, BorderLayout.SOUTH);

        add(sidebar, BorderLayout.WEST);
    }

    private void buatAreaUtama() {

        JPanel areaUtama = new JPanel(new BorderLayout());
        areaUtama.setBackground(warnaLatar);

        // Header aplikasi
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(
                BorderFactory.createEmptyBorder(18, 25, 18, 25)
        );

        JLabel judulHeader = new JLabel("Sistem Pengelolaan Inventaris");
        judulHeader.setFont(new Font("Arial", Font.BOLD, 19));
        judulHeader.setForeground(warnaSidebar);

        JLabel keterangan = new JLabel(
                "Pemantauan dan pengelolaan barang laboratorium komputer"
        );
        keterangan.setFont(new Font("Arial", Font.PLAIN, 12));
        keterangan.setForeground(Color.GRAY);

        JPanel teksHeader = new JPanel();
        teksHeader.setLayout(new BoxLayout(teksHeader, BoxLayout.Y_AXIS));
        teksHeader.setBackground(Color.WHITE);

        teksHeader.add(judulHeader);
        teksHeader.add(Box.createVerticalStrut(5));
        teksHeader.add(keterangan);

        header.add(teksHeader, BorderLayout.WEST);

        // Informasi akun yang sedang login
        JPanel panelAkun = new JPanel();
        panelAkun.setLayout(new BoxLayout(panelAkun, BoxLayout.Y_AXIS));
        panelAkun.setBackground(Color.WHITE);

        JLabel lblNamaAkun = new JLabel(akunAktif.getNamaLengkap());
        lblNamaAkun.setFont(new Font("Arial", Font.BOLD, 13));
        lblNamaAkun.setForeground(warnaSidebar);
        lblNamaAkun.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel lblPeran = new JLabel(akunAktif.getPeran());
        lblPeran.setFont(new Font("Arial", Font.BOLD, 10));
        lblPeran.setForeground(
                akunAktif.isAdmin()
                ? new Color(39, 110, 180)
                : new Color(30, 140, 100)
        );
        lblPeran.setAlignmentX(Component.RIGHT_ALIGNMENT);

        panelAkun.add(lblNamaAkun);
        panelAkun.add(Box.createVerticalStrut(5));
        panelAkun.add(lblPeran);

        header.add(panelAkun, BorderLayout.EAST);

        // Area perpindahan halaman
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(warnaLatar);

        mainPanel.add(dashboardPanel, "dashboard");
        mainPanel.add(dataBarangPanel, "barang");
        mainPanel.add(prioritasRestokPanel, "prioritas");
        mainPanel.add(permintaanRestokPanel, "permintaan");
        mainPanel.add(manajemenAkunPanel, "akun");

        // Navigasi halaman
        btnDashboard.addActionListener(e -> {
            tampilkanHalaman("dashboard", btnDashboard);
        });

        btnBarang.addActionListener(e -> {
            tampilkanHalaman("barang", btnBarang);
        });

        btnPrioritas.addActionListener(e -> {
            tampilkanHalaman("prioritas", btnPrioritas);
        });

        btnPermintaan.addActionListener(e -> {
            permintaanRestokPanel.refreshComboJenis();
            tampilkanHalaman("permintaan", btnPermintaan);
        });

        btnAkun.addActionListener(e -> {
            if (akunAktif.isAdmin()) {
                manajemenAkunPanel.refreshTabel();
                tampilkanHalaman("akun", btnAkun);
            }
        });

        areaUtama.add(header, BorderLayout.NORTH);
        areaUtama.add(mainPanel, BorderLayout.CENTER);

        add(areaUtama, BorderLayout.CENTER);

        // Halaman awal
        tampilkanHalaman("dashboard", btnDashboard);
    }

    private JButton buatTombol(String teks) {

        JButton tombol = new JButton(teks);

        tombol.setFocusPainted(false);
        tombol.setBorderPainted(false);
        tombol.setOpaque(true);
        tombol.setHorizontalAlignment(SwingConstants.LEFT);
        tombol.setBackground(warnaTombol);
        tombol.setForeground(Color.WHITE);
        tombol.setFont(new Font("Arial", Font.BOLD, 13));
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tombol.setBorder(
                BorderFactory.createEmptyBorder(12, 15, 12, 10)
        );

        return tombol;
    }

    private void tampilkanHalaman(
            String namaHalaman,
            JButton tombolAktif) {

        cardLayout.show(mainPanel, namaHalaman);

        JButton[] daftarTombol = {
            btnDashboard,
            btnBarang,
            btnPrioritas,
            btnPermintaan,
            btnAkun
        };

        for (JButton tombol : daftarTombol) {
            tombol.setBackground(warnaTombol);
        }

        tombolAktif.setBackground(warnaAktif);
    }

    private void prosesLogout() {

        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Apakah Anda yakin ingin logout?",
                "Konfirmasi Logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (pilihan == JOptionPane.YES_OPTION) {

            LoginFrame login = new LoginFrame(
                    manajemenAkun,
                    service
            );

            login.setVisible(true);
            dispose();
        }
    }
}
