package InventarisLab;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Arrays;

public class ManajemenAkunPanel extends JPanel {

    private ManajemenAkun manajemenAkun;
    private Akun akunAktif;

    private DefaultTableModel modelTabel;
    private JTable tabelAkun;
    private JLabel lblJumlahAkun;

    public ManajemenAkunPanel(
            ManajemenAkun manajemenAkun,
            Akun akunAktif) {

        this.manajemenAkun = manajemenAkun;
        this.akunAktif = akunAktif;

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Header
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel judul = new JLabel("Manajemen Akun");
        judul.setFont(new Font("Arial", Font.BOLD, 25));
        judul.setForeground(new Color(30, 45, 65));

        JLabel deskripsi = new JLabel(
                "Pengelolaan akun pengguna aplikasi inventaris"
        );
        deskripsi.setFont(new Font("Arial", Font.PLAIN, 13));
        deskripsi.setForeground(new Color(110, 120, 135));

        header.add(judul);
        header.add(Box.createVerticalStrut(7));
        header.add(deskripsi);

        add(header, BorderLayout.NORTH);

        // Konten
        JPanel konten = new JPanel(new BorderLayout(10, 15));
        konten.setBackground(Color.WHITE);
        konten.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        lblJumlahAkun = new JLabel();
        lblJumlahAkun.setFont(new Font("Arial", Font.BOLD, 14));
        lblJumlahAkun.setForeground(new Color(39, 110, 180));

        konten.add(lblJumlahAkun, BorderLayout.NORTH);

        String[] kolom = {
            "No", "Nama Lengkap", "Username", "Peran"
        };

        modelTabel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelAkun = new JTable(modelTabel);
        tabelAkun.setRowHeight(40);
        tabelAkun.setFont(new Font("Arial", Font.PLAIN, 12));
        tabelAkun.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tabelAkun.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        tabelAkun.getTableHeader().setBackground(
                new Color(23, 45, 77)
        );

        tabelAkun.getTableHeader().setForeground(Color.WHITE);

        konten.add(new JScrollPane(tabelAkun), BorderLayout.CENTER);

        // Tombol aksi
        JPanel panelAksi = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 5)
        );
        panelAksi.setBackground(Color.WHITE);

        JButton btnHapus = new JButton("Hapus Akun User");
        JButton btnRefresh = new JButton("Muat Ulang");

        btnHapus.setBackground(new Color(195, 65, 65));
        btnHapus.setForeground(Color.WHITE);
        btnHapus.setFocusPainted(false);

        btnRefresh.setBackground(new Color(90, 105, 125));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);

        panelAksi.add(btnHapus);
        panelAksi.add(btnRefresh);

        konten.add(panelAksi, BorderLayout.SOUTH);

        add(konten, BorderLayout.CENTER);

        btnHapus.addActionListener(e -> hapusAkun());
        btnRefresh.addActionListener(e -> refreshTabel());

        refreshTabel();
    }

    public void refreshTabel() {

        modelTabel.setRowCount(0);

        int jumlah = manajemenAkun.getJumlahAkun();

        // Menyalin akun ke array sementara
        Akun[] daftarAkun = new Akun[jumlah];

        for (int i = 0; i < jumlah; i++) {
            daftarAkun[i] = manajemenAkun.getAkun(i);
        }

        // Mengurutkan berdasarkan nama lengkap A-Z
        Arrays.sort(
                daftarAkun,
                (a, b) -> String.CASE_INSENSITIVE_ORDER.compare(
                        a.getNamaLengkap(),
                        b.getNamaLengkap()
                )
        );

        // Menampilkan akun yang sudah diurutkan
        for (int i = 0; i < daftarAkun.length; i++) {

            Akun akun = daftarAkun[i];

            modelTabel.addRow(new Object[]{
                i + 1,
                akun.getNamaLengkap(),
                akun.getUsername(),
                akun.getPeran()
            });
        }

        lblJumlahAkun.setText(
                "Jumlah akun terdaftar: " + jumlah
        );
    }

    private void hapusAkun() {

        if (akunAktif == null || !akunAktif.isAdmin()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Anda tidak memiliki hak akses!",
                    "Akses Ditolak",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int baris = tabelAkun.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Pilih akun yang ingin dihapus!"
            );
            return;
        }

        String username = modelTabel
                .getValueAt(baris, 2).toString();

        String peran = modelTabel
                .getValueAt(baris, 3).toString();

        if (peran.equals("ADMINISTRATOR")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Akun Administrator tidak dapat dihapus!"
            );
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Apakah kamu yakin ingin menghapus akun "
                + username + "?",
                "Konfirmasi Hapus Akun",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            boolean berhasil = manajemenAkun.hapusAkun(
                    username,
                    akunAktif
            );

            if (berhasil) {

                JOptionPane.showMessageDialog(
                        this,
                        "Akun berhasil dihapus!"
                );

                refreshTabel();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Akun gagal dihapus!"
                );
            }
        }
    }
}
