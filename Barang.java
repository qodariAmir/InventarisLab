package InventarisLab;
import java.io.Serializable;

public class Barang implements Serializable {

    private static final long serialVersionUID = 1L;
    private String kodeInventaris;
    private JenisBarang jenisBarang;
    private KondisiBarang kondisi;
    private String lokasi;
    private String keterangan;

    // Constructor
    public Barang(String kodeInventaris,
                  JenisBarang jenisBarang,
                  KondisiBarang kondisi,
                  String lokasi,
                  String keterangan) {

        this.kodeInventaris = kodeInventaris;
        this.jenisBarang = jenisBarang;
        this.kondisi = kondisi;
        this.lokasi = lokasi;
        this.keterangan = keterangan;
    }

    // Getter
    public String getKodeInventaris() {
        return kodeInventaris;
    }

    public JenisBarang getJenisBarang() {
        return jenisBarang;
    }

    public KondisiBarang getKondisi() {
        return kondisi;
    }

    public String getLokasi() {
        return lokasi;
    }

    public String getKeterangan() {
        return keterangan;
    }

    // Setter
    public void setKondisi(KondisiBarang kondisi) {
        this.kondisi = kondisi;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
}