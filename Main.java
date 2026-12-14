package InventarisLab;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ManajemenAkun manajemenAkun;
            InventarisService service;

            // Memuat data yang sudah pernah disimpan
            DataAplikasi data = PenyimpananData.muat();

            if (data == null) {

                // Jika belum ada data, buat data baru
                manajemenAkun = new ManajemenAkun();
                service = new InventarisService();

            } else {

                // Jika ada, gunakan data sebelumnya
                manajemenAkun = data.getManajemenAkun();
                service = data.getService();
            }

            // Membuat mekanisme penyimpanan otomatis
            Runnable aksiSimpan = () -> {
                boolean berhasil = PenyimpananData.simpan(
                        manajemenAkun,
                        service
                );

                if (!berhasil) {
                    System.out.println(
                            "Peringatan: Data gagal disimpan!"
                    );
                }
            };

            // Menghubungkan penyimpanan ke pengelola akun
            manajemenAkun.setAksiSimpan(aksiSimpan);

            // Menghubungkan penyimpanan ke inventaris
            service.setAksiSimpan(aksiSimpan);

            // Menyimpan data awal jika belum ada file
            aksiSimpan.run();

            // Membuka halaman login
            LoginFrame login = new LoginFrame(
                    manajemenAkun,
                    service
            );

            login.setVisible(true);
        });
    }
}