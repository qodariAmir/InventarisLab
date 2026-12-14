package InventarisLab;

import java.io.Serializable;

public class ManajemenAkun implements Serializable {

    private static final long serialVersionUID = 1L;

    private Akun[] daftarAkun;
    private int jumlahAkun;
    private transient Runnable aksiSimpan;

    // Akun administrator utama
    private final String USERNAME_ADMIN = "admin";
    private final String PASSWORD_ADMIN = "admin123";

    public ManajemenAkun() {

        daftarAkun = new Akun[100];
        jumlahAkun = 0;

        daftarAkun[jumlahAkun] = new Akun(
                "Administrator",
                USERNAME_ADMIN,
                PASSWORD_ADMIN,
                true
        );

        jumlahAkun++;
    }

    public boolean usernameSudahDigunakan(String username) {

        if (username == null) {
            return false;
        }

        for (int i = 0; i < jumlahAkun; i++) {

            if (daftarAkun[i].getUsername()
                    .equalsIgnoreCase(username.trim())) {
                return true;
            }
        }

        return false;
    }

    // Registrasi akun User
    public boolean registrasi(
            String nama,
            String username,
            String password) {

        if (nama == null || username == null || password == null) {
            return false;
        }

        if (nama.trim().isEmpty()
                || username.trim().isEmpty()
                || password.isEmpty()) {
            return false;
        }

        if (usernameSudahDigunakan(username)) {
            return false;
        }

        if (jumlahAkun >= daftarAkun.length) {
            return false;
        }

        daftarAkun[jumlahAkun] = new Akun(
                nama.trim(),
                username.trim(),
                password,
                false
        );

        jumlahAkun++;

        simpanJikaAda();

        return true;
    }

    // Login
    public Akun login(String username, String password) {

        if (username == null || password == null) {
            return null;
        }

        for (int i = 0; i < jumlahAkun; i++) {

            Akun akun = daftarAkun[i];

            if (akun.getUsername().equalsIgnoreCase(username.trim())
                    && akun.getPassword().equals(password)) {

                return akun;
            }
        }

        return null;
    }

    public int getJumlahAkun() {
        return jumlahAkun;
    }

    // Mengambil data akun berdasarkan indeks
    public Akun getAkun(int indeks) {

        if (indeks < 0 || indeks >= jumlahAkun) {
            return null;
        }

        return daftarAkun[indeks];
    }

    // Menghapus akun User (khusus Admin)
    public boolean hapusAkun(
            String username,
            Akun akunPeminta) {

        // Memastikan peminta adalah Admin
        if (akunPeminta == null || !akunPeminta.isAdmin()) {
            return false;
        }

        if (username == null || username.trim().isEmpty()) {
            return false;
        }

        String target = username.trim();

        // Mencari akun yang akan dihapus
        int index = -1;

        for (int i = 0; i < jumlahAkun; i++) {

            if (daftarAkun[i].getUsername()
                    .equalsIgnoreCase(target)) {

                index = i;
                break;
            }
        }

        // Akun tidak ditemukan
        if (index == -1) {
            return false;
        }

        Akun akunTarget = daftarAkun[index];

        // Tidak boleh menghapus akun Admin
        if (akunTarget.isAdmin()) {
            return false;
        }

        // Tidak boleh menghapus akun yang sedang digunakan
        if (akunTarget.getUsername()
                .equalsIgnoreCase(akunPeminta.getUsername())) {
            return false;
        }

        // Menggeser elemen array
        for (int i = index; i < jumlahAkun - 1; i++) {
            daftarAkun[i] = daftarAkun[i + 1];
        }

        daftarAkun[jumlahAkun - 1] = null;
        jumlahAkun--;

        simpanJikaAda();

        return true;
    }

    public void setAksiSimpan(Runnable aksiSimpan) {
        this.aksiSimpan = aksiSimpan;
    }

    private void simpanJikaAda() {
        if (aksiSimpan != null) {
            aksiSimpan.run();
        }
    }
}
