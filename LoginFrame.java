package InventarisLab;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private ManajemenAkun manajemenAkun;
    private InventarisService service;

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    private JTextField txtNamaDaftar;
    private JTextField txtUsernameDaftar;
    private JPasswordField txtPasswordDaftar;
    private JPasswordField txtKonfirmasiPassword;

    private CardLayout cardLayout;
    private JPanel panelUtama;

    private final Color NAVY = new Color(23, 45, 77);
    private final Color BLUE = new Color(39, 110, 180);
    private final Color TEAL = new Color(35, 170, 160);
    private final Color BACKGROUND = new Color(247, 249, 252);
    private final Color TEXT = new Color(45, 55, 72);
    private final Color MUTED = new Color(125, 137, 153);

    public LoginFrame(
            ManajemenAkun manajemenAkun,
            InventarisService service) {

        this.manajemenAkun = manajemenAkun;
        this.service = service;

        setTitle("Inventaris Laboratorium Komputer");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        panelUtama = new JPanel(cardLayout);

        panelUtama.add(buatPanelLogin(), "LOGIN");
        panelUtama.add(buatPanelRegistrasi(), "REGISTRASI");

        add(panelUtama);

        cardLayout.show(panelUtama, "LOGIN");
        SwingUtilities.invokeLater(() -> txtUsername.requestFocusInWindow());
    }

    // =========================
    // PANEL IDENTITAS APLIKASI
    // =========================
    private JPanel buatPanelBranding() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(NAVY);
        panel.setBorder(BorderFactory.createEmptyBorder(
                55, 40, 45, 35
        ));

        JLabel lblLogo = new JLabel("IL");
        lblLogo.setFont(new Font("Arial", Font.BOLD, 27));
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
        lblLogo.setOpaque(true);
        lblLogo.setBackground(BLUE);
        lblLogo.setPreferredSize(new Dimension(65, 65));
        lblLogo.setMaximumSize(new Dimension(65, 65));
        lblLogo.setMinimumSize(new Dimension(65, 65));
        lblLogo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblNama = new JLabel("INVENTARIS");
        lblNama.setFont(new Font("Arial", Font.BOLD, 27));
        lblNama.setForeground(Color.WHITE);
        lblNama.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblNama2 = new JLabel("LABORATORIUM");
        lblNama2.setFont(new Font("Arial", Font.BOLD, 27));
        lblNama2.setForeground(Color.WHITE);
        lblNama2.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblKomputer = new JLabel("KOMPUTER");
        lblKomputer.setFont(new Font("Arial", Font.BOLD, 27));
        lblKomputer.setForeground(TEAL);
        lblKomputer.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblDeskripsi = new JLabel(
                "<html>"
                + "Sistem pengelolaan dan pemantauan<br>"
                + "inventaris barang laboratorium komputer."
                + "</html>"
        );
        lblDeskripsi.setFont(new Font("Arial", Font.PLAIN, 13));
        lblDeskripsi.setForeground(new Color(205, 215, 230));
        lblDeskripsi.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblFitur = new JLabel(
                "<html>"
                + "✓ Pengelolaan data barang<br><br>"
                + "✓ Pemantauan kondisi inventaris<br><br>"
                + "✓ Prioritas kebutuhan restok<br><br>"
                + "✓ Manajemen permintaan barang"
                + "</html>"
        );
        lblFitur.setFont(new Font("Arial", Font.PLAIN, 13));
        lblFitur.setForeground(Color.WHITE);
        lblFitur.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblFooter = new JLabel(
                "INVENTORY MANAGEMENT SYSTEM"
        );
        lblFooter.setFont(new Font("Arial", Font.BOLD, 10));
        lblFooter.setForeground(new Color(150, 170, 195));
        lblFooter.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(lblLogo);
        panel.add(Box.createVerticalStrut(35));
        panel.add(lblNama);
        panel.add(Box.createVerticalStrut(3));
        panel.add(lblNama2);
        panel.add(Box.createVerticalStrut(3));
        panel.add(lblKomputer);
        panel.add(Box.createVerticalStrut(20));
        panel.add(lblDeskripsi);
        panel.add(Box.createVerticalStrut(35));
        panel.add(lblFitur);
        panel.add(Box.createVerticalGlue());
        panel.add(lblFooter);

        return panel;
    }

    // =========================
    // HALAMAN LOGIN
    // =========================
    private JPanel buatPanelLogin() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND);

        panel.add(buatPanelBranding(), BorderLayout.WEST);

        JPanel konten = new JPanel();
        konten.setLayout(new BoxLayout(konten, BoxLayout.Y_AXIS));
        konten.setBackground(Color.WHITE);
        konten.setBorder(BorderFactory.createEmptyBorder(
                75, 65, 65, 65
        ));

        JLabel lblJudul = new JLabel("Selamat Datang!");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 29));
        lblJudul.setForeground(NAVY);
        lblJudul.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSubjudul = new JLabel(
                "Silakan masuk untuk melanjutkan ke aplikasi."
        );
        lblSubjudul.setFont(new Font("Arial", Font.PLAIN, 13));
        lblSubjudul.setForeground(MUTED);
        lblSubjudul.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtUsername = buatInput();
        txtPassword = new JPasswordField();
        aturInput(txtPassword);
        txtUsername.setToolTipText("Masukkan username akun Anda");
        txtPassword.setToolTipText("Masukkan password akun Anda");

        char echoLogin = txtPassword.getEchoChar();

        JCheckBox cekPassword = new JCheckBox("Tampilkan password");
        cekPassword.setFont(new Font("Arial", Font.PLAIN, 11));
        cekPassword.setForeground(MUTED);
        cekPassword.setBackground(Color.WHITE);
        cekPassword.setFocusPainted(false);
        cekPassword.setAlignmentX(Component.LEFT_ALIGNMENT);

        cekPassword.addActionListener(e -> {
            if (cekPassword.isSelected()) {
                txtPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar(echoLogin);
            }
        });

        JButton btnLogin = buatTombol("MASUK", BLUE);
        JButton btnRegistrasi = buatTombol(
                "BUAT AKUN BARU", new Color(235, 241, 248)
        );
        btnRegistrasi.setForeground(NAVY);

        btnLogin.addActionListener(e -> prosesLogin());

        btnRegistrasi.addActionListener(e
                -> cardLayout.show(panelUtama, "REGISTRASI")
        );

        konten.add(lblJudul);
        konten.add(Box.createVerticalStrut(10));
        konten.add(lblSubjudul);
        konten.add(Box.createVerticalStrut(40));

        konten.add(buatLabel("Username"));
        konten.add(Box.createVerticalStrut(9));
        konten.add(txtUsername);
        konten.add(Box.createVerticalStrut(22));

        konten.add(buatLabel("Password"));
        konten.add(Box.createVerticalStrut(9));
        konten.add(txtPassword);
        konten.add(Box.createVerticalStrut(5));
        konten.add(cekPassword);
        konten.add(Box.createVerticalStrut(25));

        konten.add(btnLogin);
        konten.add(Box.createVerticalStrut(13));
        konten.add(btnRegistrasi);

        JPanel pembungkus = new JPanel(new GridBagLayout());
        pembungkus.setBackground(Color.WHITE);
        pembungkus.add(konten);

        panel.add(pembungkus, BorderLayout.CENTER);

        return panel;
    }

    // =========================
    // HALAMAN REGISTRASI
    // =========================
    private JPanel buatPanelRegistrasi() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND);

        panel.add(buatPanelBranding(), BorderLayout.WEST);

        JPanel konten = new JPanel();
        konten.setLayout(new BoxLayout(konten, BoxLayout.Y_AXIS));
        konten.setBackground(Color.WHITE);
        konten.setBorder(BorderFactory.createEmptyBorder(
                38, 65, 35, 65
        ));

        JLabel lblJudul = new JLabel("Buat Akun Baru");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 27));
        lblJudul.setForeground(NAVY);
        lblJudul.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSubjudul = new JLabel(
                "Lengkapi informasi berikut untuk mendaftar."
        );
        lblSubjudul.setFont(new Font("Arial", Font.PLAIN, 12));
        lblSubjudul.setForeground(MUTED);
        lblSubjudul.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtNamaDaftar = buatInput();
        txtUsernameDaftar = buatInput();

        txtPasswordDaftar = new JPasswordField();
        aturInput(txtPasswordDaftar);

        txtKonfirmasiPassword = new JPasswordField();
        aturInput(txtKonfirmasiPassword);

        char echoDaftar = txtPasswordDaftar.getEchoChar();
        char echoKonfirmasi = txtKonfirmasiPassword.getEchoChar();

        JCheckBox cekPasswordDaftar = new JCheckBox(
                "Tampilkan password"
        );

        cekPasswordDaftar.setFont(new Font("Arial", Font.PLAIN, 11));
        cekPasswordDaftar.setForeground(MUTED);
        cekPasswordDaftar.setBackground(Color.WHITE);
        cekPasswordDaftar.setFocusPainted(false);
        cekPasswordDaftar.setAlignmentX(Component.LEFT_ALIGNMENT);

        cekPasswordDaftar.addActionListener(e -> {
            if (cekPasswordDaftar.isSelected()) {
                txtPasswordDaftar.setEchoChar((char) 0);
                txtKonfirmasiPassword.setEchoChar((char) 0);
            } else {
                txtPasswordDaftar.setEchoChar(echoDaftar);
                txtKonfirmasiPassword.setEchoChar(echoKonfirmasi);
            }
        });

        JButton btnDaftar = buatTombol("DAFTAR SEKARANG", BLUE);

        JButton btnKembali = buatTombol(
                "KEMBALI KE LOGIN",
                new Color(235, 241, 248)
        );
        btnKembali.setForeground(NAVY);

        btnDaftar.addActionListener(e -> prosesRegistrasi());

        btnKembali.addActionListener(e
                -> cardLayout.show(panelUtama, "LOGIN")
        );

        konten.add(lblJudul);
        konten.add(Box.createVerticalStrut(7));
        konten.add(lblSubjudul);
        konten.add(Box.createVerticalStrut(22));

        konten.add(buatLabel("Nama Lengkap"));
        konten.add(Box.createVerticalStrut(5));
        konten.add(txtNamaDaftar);
        konten.add(Box.createVerticalStrut(11));

        konten.add(buatLabel("Username"));
        konten.add(Box.createVerticalStrut(5));
        konten.add(txtUsernameDaftar);
        konten.add(Box.createVerticalStrut(11));

        konten.add(buatLabel("Password"));
        konten.add(Box.createVerticalStrut(5));
        konten.add(txtPasswordDaftar);
        konten.add(Box.createVerticalStrut(5));

        konten.add(buatLabel("Konfirmasi Password"));
        konten.add(Box.createVerticalStrut(5));
        konten.add(txtKonfirmasiPassword);
        konten.add(Box.createVerticalStrut(5));
        konten.add(cekPasswordDaftar);
        konten.add(Box.createVerticalStrut(15));

        konten.add(btnDaftar);
        konten.add(Box.createVerticalStrut(10));
        konten.add(btnKembali);

        JPanel pembungkus = new JPanel(new GridBagLayout());
        pembungkus.setBackground(Color.WHITE);
        pembungkus.add(konten);

        panel.add(pembungkus, BorderLayout.CENTER);

        return panel;
    }

    // =========================
    // PROSES LOGIN
    // =========================
    private void prosesLogin() {

        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Username dan password harus diisi!");
            return;
        }

        Akun akun = manajemenAkun.login(username, password);

        if (akun == null) {
            JOptionPane.showMessageDialog(this,
                    "Username atau password salah!",
                    "Login Gagal",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Selamat datang, " + akun.getNamaLengkap() + "!");

        MainFrame mainFrame = new MainFrame(
                service,
                manajemenAkun,
                akun
        );

        mainFrame.setVisible(true);
        dispose();
    }

    // =========================
    // PROSES REGISTRASI
    // =========================
    private void prosesRegistrasi() {

        String nama = txtNamaDaftar.getText().trim();
        String username = txtUsernameDaftar.getText().trim();
        String password = new String(txtPasswordDaftar.getPassword());
        String konfirmasi = new String(
                txtKonfirmasiPassword.getPassword()
        );

        if (nama.isEmpty() || username.isEmpty()
                || password.isEmpty() || konfirmasi.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Semua kolom harus diisi!");
            return;
        }

        if (!password.equals(konfirmasi)) {
            JOptionPane.showMessageDialog(this,
                    "Konfirmasi password tidak sesuai!");
            return;
        }

        boolean berhasil = manajemenAkun.registrasi(
                nama, username, password
        );

        if (!berhasil) {
            JOptionPane.showMessageDialog(this,
                    "Registrasi gagal!\n"
                    + "Username mungkin sudah digunakan "
                    + "atau kapasitas akun sudah penuh.");
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Registrasi berhasil!\n"
                + "Silakan login menggunakan akun baru.");

        txtNamaDaftar.setText("");
        txtUsernameDaftar.setText("");
        txtPasswordDaftar.setText("");
        txtKonfirmasiPassword.setText("");

        txtUsername.setText(username);
        txtPassword.setText("");

        cardLayout.show(panelUtama, "LOGIN");
    }

    private JLabel buatLabel(String teks) {

        JLabel label = new JLabel(teks);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(NAVY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    private JTextField buatInput() {

        JTextField input = new JTextField();
        aturInput(input);

        input.setToolTipText("Masukkan informasi pada kolom ini");

        return input;
    }

    private void aturInput(JTextField input) {

        input.setFont(new Font("Arial", Font.PLAIN, 14));
        input.setForeground(TEXT);
        input.setBackground(new Color(250, 251, 253));
        input.setCaretColor(BLUE);

        javax.swing.border.Border borderNormal
                = BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(215, 223, 233)
                        ),
                        BorderFactory.createEmptyBorder(
                                8, 12, 8, 12
                        )
                );

        javax.swing.border.Border borderFokus
                = BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BLUE, 2
                        ),
                        BorderFactory.createEmptyBorder(
                                7, 11, 7, 11
                        )
                );

        input.setBorder(borderNormal);

        input.addFocusListener(
                new java.awt.event.FocusAdapter() {

            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                input.setBorder(borderFokus);
                input.setBackground(Color.WHITE);
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                input.setBorder(borderNormal);
                input.setBackground(new Color(250, 251, 253));
            }
        });

        input.setPreferredSize(new Dimension(320, 42));
        input.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 42
        ));
        input.setAlignmentX(Component.LEFT_ALIGNMENT);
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

        tombol.setPreferredSize(new Dimension(320, 43));
        tombol.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 43
        ));
        tombol.setAlignmentX(Component.LEFT_ALIGNMENT);

        Color warnaNormal = warna;
        Color warnaHover = warna.darker();

        tombol.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                tombol.setBackground(warnaHover);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                tombol.setBackground(warnaNormal);
            }
        });

        return tombol;

    }
}
