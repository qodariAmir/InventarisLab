package InventarisLab;
import java.io.Serializable;

public class QueueRestok implements Serializable {

    private static final long serialVersionUID = 1L;

    private PermintaanRestok[] antrean;
    private int front;
    private int rear;
    private int ukuran;

    public QueueRestok(int kapasitas) {
        antrean = new PermintaanRestok[kapasitas];

        front = 0;
        rear = -1;
        ukuran = 0;
    }

    // Menambahkan permintaan ke antrean
    public void enqueue(PermintaanRestok data) {

        if (ukuran == antrean.length) {
            System.out.println("Antrean penuh!");
            return;
        }

        rear = (rear + 1) % antrean.length;

        antrean[rear] = data;
        ukuran++;

        System.out.println("Permintaan berhasil ditambahkan!");
    }

    // Mengambil permintaan paling depan
    public PermintaanRestok dequeue() {

        if (isEmpty()) {
            return null;
        }

        PermintaanRestok data = antrean[front];

        antrean[front] = null;
        front = (front + 1) % antrean.length;

        ukuran--;

        if (ukuran == 0) {
            front = 0;
            rear = -1;
        }

        return data;
    }

    // Melihat permintaan paling depan
    public PermintaanRestok peek() {

        if (isEmpty()) {
            return null;
        }

        return antrean[front];
    }

    // Memeriksa apakah antrean kosong
    public boolean isEmpty() {
        return ukuran == 0;
    }

    // Mengambil jumlah antrean
    public int getUkuran() {
        return ukuran;
    }

    // Menampilkan seluruh antrean
    public void tampilkanAntrean() {

        if (isEmpty()) {
            System.out.println("Antrean masih kosong!");
            return;
        }

        System.out.println("\n===== DAFTAR PERMINTAAN RESTOK =====");

        for (int i = 0; i < ukuran; i++) {

            int index = (front + i) % antrean.length;

            PermintaanRestok data = antrean[index];

            System.out.println("ID Permintaan : " + data.getIdPermintaan());
            System.out.println("Jenis Barang  : " + data.getNamaJenis());
            System.out.println("Jumlah        : " + data.getJumlahPermintaan());
            System.out.println("-----------------------------------");
        }
    }

    public PermintaanRestok[] getDaftarAntrean() {

        PermintaanRestok[] daftar
                = new PermintaanRestok[ukuran];

        for (int i = 0; i < ukuran; i++) {

            int index = (front + i) % antrean.length;

            daftar[i] = antrean[index];
        }

        return daftar;
    }
}
