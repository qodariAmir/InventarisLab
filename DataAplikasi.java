package InventarisLab;

import java.io.Serializable;

public class DataAplikasi implements Serializable {

    private static final long serialVersionUID = 1L;

    private ManajemenAkun manajemenAkun;
    private InventarisService service;

    public DataAplikasi(
            ManajemenAkun manajemenAkun,
            InventarisService service) {

        this.manajemenAkun = manajemenAkun;
        this.service = service;
    }

    public ManajemenAkun getManajemenAkun() {
        return manajemenAkun;
    }

    public InventarisService getService() {
        return service;
    }
}