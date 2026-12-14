package InventarisLab;
import java.io.Serializable;

public class PermintaanRestok implements Serializable {

    private static final long serialVersionUID = 1L;

    private String idPermintaan;
    private String kodeJenis;
    private String namaJenis;
    private int jumlahPermintaan;

    public PermintaanRestok(
        String idPermintaan,
        String kodeJenis,
        String namaJenis,
        int jumlahPermintaan
    ) {
        this.idPermintaan = idPermintaan;
        this.kodeJenis = kodeJenis;
        this.namaJenis = namaJenis;
        this.jumlahPermintaan = jumlahPermintaan;
    }

    public String getIdPermintaan() {
        return idPermintaan;
    }

    public String getKodeJenis() {
        return kodeJenis;
    }

    public String getNamaJenis() {
        return namaJenis;
    }

    public int getJumlahPermintaan() {
        return jumlahPermintaan;
    }
}
