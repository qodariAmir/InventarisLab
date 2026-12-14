
package InventarisLab;

import java.io.Serializable;

public class Akun implements Serializable {

    private static final long serialVersionUID = 1L;

    private String namaLengkap;
    private String username;
    private String password;
    private boolean admin;

    public Akun(
            String namaLengkap,
            String username,
            String password,
            boolean admin) {

        this.namaLengkap = namaLengkap;
        this.username = username;
        this.password = password;
        this.admin = admin;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean isAdmin() {
        return admin;
    }

    public String getPeran() {
        return admin ? "ADMINISTRATOR" : "USER";
    }
}
