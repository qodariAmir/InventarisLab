package InventarisLab;
import java.io.Serializable;

public class BinarySearchTree implements Serializable {

    private static final long serialVersionUID = 1L;

    private Node root;

    public BinarySearchTree() {
        root = null;
    }

    public void insert(Barang barang) {
        root = insertRec(root, barang);
    }

    private Node insertRec(Node current, Barang barang) {

        if (current == null) {
            return new Node(barang);
        }

        String kodeBaru = barang.getKodeInventaris();
        String kodeSekarang = current.data.getKodeInventaris();

        int hasil = kodeBaru.compareTo(kodeSekarang);

        if (hasil < 0) {
            current.left = insertRec(current.left, barang);
        } else if (hasil > 0) {
            current.right = insertRec(current.right, barang);
        } else {
            System.out.println("Kode inventaris sudah digunakan!");
        }

        return current;
    }

    public Barang search(String kode) {
        Node hasil = searchRec(root, kode);

        if (hasil == null) {
            return null;
        }

        return hasil.data;
    }

    private Node searchRec(Node current, String kode) {

        if (current == null) {
            return null;
        }

        int hasil = kode.compareTo(
                current.data.getKodeInventaris()
        );

        if (hasil == 0) {
            return current;
        } else if (hasil < 0) {
            return searchRec(current.left, kode);
        } else {
            return searchRec(current.right, kode);
        }
    }

    public void tampilkanInorder() {
        inorderRec(root);
    }

    private void inorderRec(Node current) {

        if (current != null) {
            inorderRec(current.left);

            System.out.println(
                    current.data.getKodeInventaris()
                    + " - "
                    + current.data.getJenisBarang().getNamaJenis()
                    + " - "
                    + current.data.getKondisi()
            );

            inorderRec(current.right);
        }
    }

    public boolean updateKondisi(String kode,
            KondisiBarang kondisiBaru) {

        Barang barang = search(kode);

        if (barang == null) {
            return false;
        }

        barang.setKondisi(kondisiBaru);
        return true;
    }

    public void delete(String kode) {
        root = deleteRec(root, kode);
    }

    private Node deleteRec(Node current, String kode) {

        if (current == null) {
            return null;
        }

        int hasil = kode.compareTo(
                current.data.getKodeInventaris()
        );

        if (hasil < 0) {
            current.left = deleteRec(current.left, kode);
        } else if (hasil > 0) {
            current.right = deleteRec(current.right, kode);
        } else {

            // Kasus 1: Tidak memiliki anak
            if (current.left == null && current.right == null) {
                return null;
            }

            // Kasus 2: Hanya memiliki anak kanan
            if (current.left == null) {
                return current.right;
            }

            // Kasus 2: Hanya memiliki anak kiri
            if (current.right == null) {
                return current.left;
            }

            // Kasus 3: Memiliki dua anak
            Node penerus = cariTerkecil(current.right);

            current.data = penerus.data;

            current.right = deleteRec(
                    current.right,
                    penerus.data.getKodeInventaris()
            );
        }

        return current;
    }

    private Node cariTerkecil(Node current) {
        while (current.left != null) {
            current = current.left;
        }

        return current;
    }

    public RekapInventaris hitungRekap() {
        RekapInventaris rekap = new RekapInventaris();

        hitungRekapRec(root, rekap);

        return rekap;
    }

    private void hitungRekapRec(Node current, RekapInventaris rekap) {

        if (current != null) {

            rekap.tambahBarang(current.data);

            hitungRekapRec(current.left, rekap);
            hitungRekapRec(current.right, rekap);
        }
    }

    public Barang[] getSemuaBarang() {

        int jumlah = hitungJumlahNode(root);

        Barang[] daftar = new Barang[jumlah];

        isiDaftarBarang(root, daftar, new int[]{0});

        return daftar;
    }

    private int hitungJumlahNode(Node current) {

        if (current == null) {
            return 0;
        }

        return 1
                + hitungJumlahNode(current.left)
                + hitungJumlahNode(current.right);
    }

    private void isiDaftarBarang(
            Node current,
            Barang[] daftar,
            int[] index
    ) {

        if (current != null) {

            isiDaftarBarang(current.left, daftar, index);

            daftar[index[0]] = current.data;
            index[0]++;

            isiDaftarBarang(current.right, daftar, index);
        }
    }
}
