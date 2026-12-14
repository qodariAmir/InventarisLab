package InventarisLab;

public class RekapInventaris {

    private int totalBarang;
    private int totalBaik;
    private int totalRusakRingan;
    private int totalRusakBerat;

    private RekapJenisBarang[] daftarRekap;
    private int jumlahJenis;

    public RekapInventaris() {
        totalBarang = 0;
        totalBaik = 0;
        totalRusakRingan = 0;
        totalRusakBerat = 0;

        daftarRekap = new RekapJenisBarang[100];
        jumlahJenis = 0;
    }

    public void tambahBarang(Barang barang) {

        totalBarang++;

        KondisiBarang kondisi = barang.getKondisi();

        if (kondisi == KondisiBarang.BAIK) {
            totalBaik++;
        } else if (kondisi == KondisiBarang.RUSAK_RINGAN) {
            totalRusakRingan++;
        } else if (kondisi == KondisiBarang.RUSAK_BERAT) {
            totalRusakBerat++;
        }

        String kodeJenis = barang.getJenisBarang().getKodeJenis();
        String namaJenis = barang.getJenisBarang().getNamaJenis();

        RekapJenisBarang rekap = null;

        for (int i = 0; i < jumlahJenis; i++) {
            if (daftarRekap[i].getKodeJenis().equals(kodeJenis)) {
                rekap = daftarRekap[i];
                break;
            }
        }

        if (rekap == null && jumlahJenis < daftarRekap.length) {
            rekap = new RekapJenisBarang(
                    kodeJenis,
                    namaJenis,
                    barang.getJenisBarang().getBatasMinimum()
            );
            daftarRekap[jumlahJenis] = rekap;
            jumlahJenis++;
        }

        if (rekap != null) {
            rekap.tambahKondisi(kondisi);
        }
    }

    public int getTotalBarang() {
        return totalBarang;
    }

    public int getTotalBaik() {
        return totalBaik;
    }

    public int getTotalRusakRingan() {
        return totalRusakRingan;
    }

    public int getTotalRusakBerat() {
        return totalRusakBerat;
    }

    public int getJumlahJenis() {
        return jumlahJenis;
    }

    public RekapJenisBarang getRekapJenis(int index) {
        if (index >= 0 && index < jumlahJenis) {
            return daftarRekap[index];
        }
        return null;
    }

    public void tampilkanRekap() {

        System.out.println("\n===== REKAPITULASI INVENTARIS =====");

        System.out.println("Total Barang       : " + totalBarang);
        System.out.println("Kondisi Baik       : " + totalBaik);
        System.out.println("Rusak Ringan       : " + totalRusakRingan);
        System.out.println("Rusak Berat        : " + totalRusakBerat);

        System.out.println("\n===== REKAP BERDASARKAN JENIS =====");

        for (int i = 0; i < jumlahJenis; i++) {
            RekapJenisBarang r = daftarRekap[i];

            System.out.println("\nJenis Barang : " + r.getNamaJenis());
            System.out.println("Baik         : " + r.getBaik());
            System.out.println("Rusak Ringan : " + r.getRusakRingan());
            System.out.println("Rusak Berat  : " + r.getRusakBerat());
            System.out.println("Total        : " + r.getTotal());
        }
    }

    public MinHeap buatPrioritasRestok() {

        MinHeap heap = new MinHeap(jumlahJenis);

        for (int i = 0; i < jumlahJenis; i++) {

            RekapJenisBarang r = daftarRekap[i];

            if (r.getBaik() < r.getBatasMinimum()) {

                PrioritasRestok data = new PrioritasRestok(
                        r.getKodeJenis(),
                        r.getNamaJenis(),
                        r.getBaik(),
                        r.getBatasMinimum()
                );

                heap.insert(data);
            }
        }

        return heap;
    }

}
