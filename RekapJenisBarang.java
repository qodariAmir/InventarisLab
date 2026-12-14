package InventarisLab;

public class RekapJenisBarang {

    private String kodeJenis;
    private String namaJenis;

    private int baik;
    private int rusakRingan;
    private int rusakBerat;
    private int total;
    private int batasMinimum;

    public RekapJenisBarang(
            String kodeJenis,
            String namaJenis,
            int batasMinimum
    ) {
        this.kodeJenis = kodeJenis;
        this.namaJenis = namaJenis;
        this.batasMinimum = batasMinimum;

        this.baik = 0;
        this.rusakRingan = 0;
        this.rusakBerat = 0;
        this.total = 0;
    }

    public void tambahKondisi(KondisiBarang kondisi) {
        total++;

        if (kondisi == KondisiBarang.BAIK) {
            baik++;
        } else if (kondisi == KondisiBarang.RUSAK_RINGAN) {
            rusakRingan++;
        } else if (kondisi == KondisiBarang.RUSAK_BERAT) {
            rusakBerat++;
        }
    }

    public String getKodeJenis() {
        return kodeJenis;
    }

    public String getNamaJenis() {
        return namaJenis;
    }

    public int getBaik() {
        return baik;
    }

    public int getRusakRingan() {
        return rusakRingan;
    }

    public int getRusakBerat() {
        return rusakBerat;
    }

    public int getTotal() {
        return total;
    }

    public int getBatasMinimum() {
        return batasMinimum;
    }
}
