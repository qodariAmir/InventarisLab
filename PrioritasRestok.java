package InventarisLab;

public class PrioritasRestok {

    private String kodeJenis;
    private String namaJenis;
    private int stokBaik;
    private int batasMinimum;
    private int kekurangan;

    public PrioritasRestok(
        String kodeJenis,
        String namaJenis,
        int stokBaik,
        int batasMinimum
    ) {
        this.kodeJenis = kodeJenis;
        this.namaJenis = namaJenis;
        this.stokBaik = stokBaik;
        this.batasMinimum = batasMinimum;

        this.kekurangan = batasMinimum - stokBaik;
    }

    public String getKodeJenis() {
        return kodeJenis;
    }

    public String getNamaJenis() {
        return namaJenis;
    }

    public int getStokBaik() {
        return stokBaik;
    }

    public int getBatasMinimum() {
        return batasMinimum;
    }

    public int getKekurangan() {
        return kekurangan;
    }
}
