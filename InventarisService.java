package InventarisLab;

import java.io.Serializable;

public class InventarisService implements Serializable {

    private static final long serialVersionUID = 1L;

    private BinarySearchTree bst;
    private QueueRestok queue;

    private JenisBarang[] daftarJenis;
    private int jumlahJenis;
    private transient Runnable aksiSimpan;

    public InventarisService() {

        bst = new BinarySearchTree();
        queue = new QueueRestok(100);

        daftarJenis = new JenisBarang[100];
        jumlahJenis = 0;
    }

    // Memeriksa hak akses administrator
    private boolean isAdmin(Akun akun) {
        return akun != null && akun.isAdmin();
    }

    // Mencari jenis barang berdasarkan kode
    public JenisBarang cariJenisBarang(String kodeJenis) {

        if (kodeJenis == null) {
            return null;
        }

        for (int i = 0; i < jumlahJenis; i++) {

            if (daftarJenis[i].getKodeJenis().equals(kodeJenis)) {
                return daftarJenis[i];
            }
        }

        return null;
    }

    // Menambahkan jenis barang (Admin)
    public boolean tambahJenisBarang(
            JenisBarang jenis,
            Akun akun) {

        if (!isAdmin(akun) || jenis == null) {
            return false;
        }

        if (cariJenisBarang(jenis.getKodeJenis()) != null) {
            return false;
        }

        if (jumlahJenis == daftarJenis.length) {
            return false;
        }

        daftarJenis[jumlahJenis] = jenis;
        jumlahJenis++;
        simpanJikaAda();

        return true;
    }

    // Menghapus jenis barang (Admin)
    public boolean hapusJenisBarang(
            String kodeJenis,
            Akun akun) {

        // Memeriksa hak akses
        if (!isAdmin(akun)) {
            return false;
        }

        if (kodeJenis == null || kodeJenis.trim().isEmpty()) {
            return false;
        }

        String kode = kodeJenis.trim();

        // Memastikan jenis barang tersedia
        JenisBarang jenis = cariJenisBarang(kode);

        if (jenis == null) {
            return false;
        }

        // Memeriksa apakah masih ada unit inventaris
        Barang[] daftarBarang = bst.getSemuaBarang();

        for (Barang barang : daftarBarang) {

            if (barang.getJenisBarang().getKodeJenis()
                    .equalsIgnoreCase(kode)) {

                return false;
            }
        }

        // Memeriksa apakah masih ada permintaan restok
        PermintaanRestok[] daftarAntrean
                = queue.getDaftarAntrean();

        for (PermintaanRestok permintaan : daftarAntrean) {

            if (permintaan.getKodeJenis()
                    .equalsIgnoreCase(kode)) {

                return false;
            }
        }

        // Mencari posisi jenis barang dalam array
        int index = -1;

        for (int i = 0; i < jumlahJenis; i++) {

            if (daftarJenis[i].getKodeJenis()
                    .equalsIgnoreCase(kode)) {

                index = i;
                break;
            }
        }

        if (index == -1) {
            return false;
        }

        // Menggeser elemen setelah data yang dihapus
        for (int i = index; i < jumlahJenis - 1; i++) {
            daftarJenis[i] = daftarJenis[i + 1];
        }

        daftarJenis[jumlahJenis - 1] = null;
        jumlahJenis--;
        simpanJikaAda();

        return true;
    }

    // Mengambil seluruh jenis barang
    public JenisBarang[] getDaftarJenis() {

        JenisBarang[] hasil = new JenisBarang[jumlahJenis];

        for (int i = 0; i < jumlahJenis; i++) {
            hasil[i] = daftarJenis[i];
        }

        return hasil;
    }

    // Menambahkan unit barang (Admin)
    public boolean tambahBarang(
            Barang barang,
            Akun akun) {

        if (!isAdmin(akun)) {
            return false;
        }

        return tambahBarangInternal(barang);
    }

    // Proses internal penambahan barang
    // Digunakan juga untuk penerimaan restok
    private boolean tambahBarangInternal(Barang barang) {

        if (barang == null
                || barang.getJenisBarang() == null
                || barang.getKodeInventaris() == null) {
            return false;
        }

        if (cariBarang(barang.getKodeInventaris()) != null) {
            return false;
        }

        JenisBarang jenis = cariJenisBarang(
                barang.getJenisBarang().getKodeJenis()
        );

        if (jenis == null) {
            return false;
        }

        Barang dataBaru = new Barang(
                barang.getKodeInventaris(),
                jenis,
                barang.getKondisi(),
                barang.getLokasi(),
                barang.getKeterangan()
        );

        bst.insert(dataBaru);
        simpanJikaAda();

        return true;
    }

    // Mencari unit barang
    public Barang cariBarang(String kodeInventaris) {
        return bst.search(kodeInventaris);
    }

    // Mengambil seluruh unit barang
    public Barang[] getDaftarBarang() {
        return bst.getSemuaBarang();
    }

    // Mengubah kondisi barang (Admin)
    public boolean ubahKondisi(
            String kodeInventaris,
            KondisiBarang kondisi,
            Akun akun) {

        if (!isAdmin(akun) || kondisi == null) {
            return false;
        }

        boolean berhasil = bst.updateKondisi(
                kodeInventaris,
                kondisi
        );

        if (berhasil) {
            simpanJikaAda();
        }

        return berhasil;
    }

    // Mengubah lokasi barang (Admin)
    public boolean ubahLokasi(
            String kodeInventaris,
            String lokasiBaru,
            Akun akun) {

        if (!isAdmin(akun)) {
            return false;
        }

        if (kodeInventaris == null || lokasiBaru == null
                || lokasiBaru.trim().isEmpty()) {
            return false;
        }

        Barang barang = cariBarang(kodeInventaris);

        if (barang == null) {
            return false;
        }

        barang.setLokasi(lokasiBaru.trim());
        simpanJikaAda();

        return true;
    }

    // Menghapus unit barang (Admin)
    public boolean hapusBarang(
            String kodeInventaris,
            Akun akun) {

        if (!isAdmin(akun)) {
            return false;
        }

        if (bst.search(kodeInventaris) == null) {
            return false;
        }

        bst.delete(kodeInventaris);
        simpanJikaAda();

        return true;
    }

    // Mengambil rekapitulasi terbaru
    public RekapInventaris getRekapInventaris() {
        return bst.hitungRekap();
    }

    // Mengambil daftar prioritas restok
    public PrioritasRestok[] getPrioritasRestok() {

        RekapInventaris rekap = bst.hitungRekap();

        MinHeap heap = rekap.buatPrioritasRestok();

        PrioritasRestok[] hasil
                = new PrioritasRestok[heap.getUkuran()];

        int index = 0;

        while (!heap.isEmpty()) {
            hasil[index] = heap.extractMin();
            index++;
        }

        return hasil;
    }

    // Menambahkan permintaan restok (Admin dan User)
    public boolean tambahPermintaan(
            String idPermintaan,
            String kodeJenis,
            int jumlah) {

        if (idPermintaan == null || idPermintaan.trim().isEmpty()
                || kodeJenis == null || kodeJenis.trim().isEmpty()) {
            return false;
        }

        if (jumlah <= 0) {
            return false;
        }

        String id = idPermintaan.trim();
        String kode = kodeJenis.trim();

        JenisBarang jenis = cariJenisBarang(kode);

        if (jenis == null) {
            return false;
        }

        PermintaanRestok[] daftar = queue.getDaftarAntrean();

        for (PermintaanRestok p : daftar) {
            if (p.getIdPermintaan().equalsIgnoreCase(id)) {
                return false;
            }
        }

        PermintaanRestok permintaan = new PermintaanRestok(
                id,
                jenis.getKodeJenis(),
                jenis.getNamaJenis(),
                jumlah
        );

        int ukuranSebelum = queue.getUkuran();

        queue.enqueue(permintaan);

        boolean berhasil = queue.getUkuran() > ukuranSebelum;

        if (berhasil) {
            simpanJikaAda();
        }

        return berhasil;
    }

    // Memproses permintaan terdepan (Admin)
    public PermintaanRestok prosesPermintaan(Akun akun) {

        if (!isAdmin(akun)) {
            return null;
        }

        PermintaanRestok permintaan = queue.dequeue();

        if (permintaan != null) {
            simpanJikaAda();
        }

        return permintaan;
    }

    // Menerima barang dari permintaan restok (Admin)
    public boolean terimaPermintaan(
            PermintaanRestok permintaan,
            Akun akun) {

        if (!isAdmin(akun) || permintaan == null) {
            return false;
        }

        JenisBarang jenis = cariJenisBarang(
                permintaan.getKodeJenis()
        );

        if (jenis == null || permintaan.getJumlahPermintaan() <= 0) {
            return false;
        }

        for (int i = 0; i < permintaan.getJumlahPermintaan(); i++) {

            String kodeInventaris = buatKodeInventaris(jenis);

            Barang barangBaru = new Barang(
                    kodeInventaris,
                    jenis,
                    KondisiBarang.BAIK,
                    "Belum ditentukan",
                    "Hasil penerimaan restok "
                    + permintaan.getIdPermintaan()
            );

            if (!tambahBarangInternal(barangBaru)) {
                return false;
            }
        }

        return true;
    }

    // Membuat kode inventaris secara otomatis
    private String buatKodeInventaris(JenisBarang jenis) {

        String nama = jenis.getNamaJenis()
                .replaceAll("[^a-zA-Z]", "")
                .toUpperCase();

        String prefix;

        if (nama.length() >= 3) {
            prefix = nama.substring(0, 3);
        } else {
            prefix = (nama + "XXX").substring(0, 3);
        }

        int nomor = 1;
        String kode;

        do {
            kode = prefix + String.format("%03d", nomor);
            nomor++;
        } while (cariBarang(kode) != null);

        return kode;
    }

    // Mengambil daftar antrean
    public PermintaanRestok[] getAntrean() {
        return queue.getDaftarAntrean();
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
