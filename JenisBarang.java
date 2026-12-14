package InventarisLab;
import java.io.Serializable;

public class JenisBarang implements Serializable {

    private static final long serialVersionUID = 1L;

    private String kodeJenis;
    private String namaJenis;
    private String kategori;
    private int batasMinimum;
    private double hargaSatuan;

    // Constructor
    public JenisBarang(String kodeJenis, String namaJenis,
            String kategori, int batasMinimum,
            double hargaSatuan) {
        this.kodeJenis = kodeJenis;
        this.namaJenis = namaJenis;
        this.kategori = kategori;
        this.batasMinimum = batasMinimum;
        this.hargaSatuan = hargaSatuan;
    }

    // Getter
    public String getKodeJenis() {
        return kodeJenis;
    }

    public String getNamaJenis() {
        return namaJenis;
    }

    public String getKategori() {
        return kategori;
    }

    public int getBatasMinimum() {
        return batasMinimum;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    // Setter
    public void setNamaJenis(String namaJenis) {
        this.namaJenis = namaJenis;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public void setBatasMinimum(int batasMinimum) {
        this.batasMinimum = batasMinimum;
    }

    public void setHargaSatuan(double hargaSatuan) {
        this.hargaSatuan = hargaSatuan;
    }

    @Override
    public String toString() {
        return namaJenis;
    }
}
