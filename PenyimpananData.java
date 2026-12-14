
package InventarisLab;

import java.io.*;
import java.nio.file.*;

public class PenyimpananData {

    private static final String NAMA_FILE = "data_inventaris.dat";
    private static final String FILE_TEMP = "data_inventaris.tmp";
    private static final String FILE_BACKUP = "data_inventaris.bak";

    // Menyimpan data aplikasi
    public static boolean simpan(
            ManajemenAkun manajemenAkun,
            InventarisService service) {

        DataAplikasi data = new DataAplikasi(
                manajemenAkun,
                service
        );

        Path fileUtama = Paths.get(NAMA_FILE);
        Path fileSementara = Paths.get(FILE_TEMP);
        Path fileBackup = Paths.get(FILE_BACKUP);

        try {
            // Tulis data baru ke file sementara
            try (ObjectOutputStream output =
                    new ObjectOutputStream(
                            new FileOutputStream(FILE_TEMP))) {

                output.writeObject(data);
                output.flush();
            }

            // Buat backup dari data lama jika tersedia
            if (Files.exists(fileUtama)) {
                Files.copy(
                        fileUtama,
                        fileBackup,
                        StandardCopyOption.REPLACE_EXISTING
                );
            }

            // Ganti file utama dengan data terbaru
            try {
                Files.move(
                        fileSementara,
                        fileUtama,
                        StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE
                );
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(
                        fileSementara,
                        fileUtama,
                        StandardCopyOption.REPLACE_EXISTING
                );
            }

            return true;

        } catch (IOException e) {
            System.out.println(
                    "Gagal menyimpan data: " + e.getMessage()
            );

            return false;
        }
    }

    // Membaca data aplikasi
    public static DataAplikasi muat() {

        // Coba membaca file utama terlebih dahulu
        DataAplikasi data = bacaFile(NAMA_FILE);

        if (data != null) {
            return data;
        }

        // Jika file utama gagal dibaca, gunakan backup
        System.out.println(
                "Mencoba memulihkan data dari backup..."
        );

        data = bacaFile(FILE_BACKUP);

        if (data != null) {
            System.out.println(
                    "Data berhasil dipulihkan dari backup."
            );
            return data;
        }

        return null;
    }

    // Membaca satu file penyimpanan
    private static DataAplikasi bacaFile(String namaFile) {

        File file = new File(namaFile);

        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream input =
                new ObjectInputStream(
                        new FileInputStream(file))) {

            Object objek = input.readObject();

            if (objek instanceof DataAplikasi) {
                return (DataAplikasi) objek;
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println(
                    "Gagal membaca " + namaFile + ": "
                    + e.getMessage()
            );
        }

        return null;
    }
}