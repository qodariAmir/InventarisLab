package InventarisLab;

public class MinHeap {

    private PrioritasRestok[] heap;
    private int ukuran;

    public MinHeap(int kapasitas) {
        heap = new PrioritasRestok[kapasitas];
        ukuran = 0;
    }

    // Membandingkan prioritas dua barang
    private boolean lebihPrioritas(
        PrioritasRestok a,
        PrioritasRestok b
    ) {
        if (a.getKekurangan() != b.getKekurangan()) {
            return a.getKekurangan() > b.getKekurangan();
        }

        return a.getKodeJenis().compareTo(b.getKodeJenis()) < 0;
    }

    // Menambahkan data ke Min Heap
    public void insert(PrioritasRestok data) {

        if (ukuran == heap.length) {
            System.out.println("Heap sudah penuh!");
            return;
        }

        heap[ukuran] = data;

        int index = ukuran;
        ukuran++;

        while (index > 0) {

            int parent = (index - 1) / 2;

            if (lebihPrioritas(heap[index], heap[parent])) {

                PrioritasRestok sementara = heap[index];
                heap[index] = heap[parent];
                heap[parent] = sementara;

                index = parent;

            } else {
                break;
            }
        }
    }

    // Mengambil data dengan prioritas tertinggi
    public PrioritasRestok extractMin() {

        if (ukuran == 0) {
            return null;
        }

        PrioritasRestok hasil = heap[0];

        heap[0] = heap[ukuran - 1];
        heap[ukuran - 1] = null;
        ukuran--;

        int index = 0;

        while (true) {

            int kiri = (2 * index) + 1;
            int kanan = (2 * index) + 2;
            int prioritas = index;

            if (kiri < ukuran &&
                lebihPrioritas(heap[kiri], heap[prioritas])) {
                prioritas = kiri;
            }

            if (kanan < ukuran &&
                lebihPrioritas(heap[kanan], heap[prioritas])) {
                prioritas = kanan;
            }

            if (prioritas != index) {

                PrioritasRestok sementara = heap[index];
                heap[index] = heap[prioritas];
                heap[prioritas] = sementara;

                index = prioritas;

            } else {
                break;
            }
        }

        return hasil;
    }

    public boolean isEmpty() {
        return ukuran == 0;
    }

    public int getUkuran() {
        return ukuran;
    }
}

