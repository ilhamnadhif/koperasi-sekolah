package koperasi.sekolah.model;

public class SupplierModel {
    private int idSupplier;
    private int idUser;
    private String namaSupplier;
    private String noHp;
    private String alamat;
    private String statusSupplier;

    private String username;

    public SupplierModel() {}

    public int getIdSupplier() { return idSupplier; }
    public void setIdSupplier(int idSupplier) { this.idSupplier = idSupplier; }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public String getNamaSupplier() { return namaSupplier; }
    public void setNamaSupplier(String namaSupplier) { this.namaSupplier = namaSupplier; }

    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) { this.noHp = noHp; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    public String getStatusSupplier() { return statusSupplier; }
    public void setStatusSupplier(String statusSupplier) { this.statusSupplier = statusSupplier; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    @Override
    public String toString() {
        return namaSupplier;
    }
}
