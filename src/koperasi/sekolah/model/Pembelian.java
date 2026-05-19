package koperasi.sekolah.model;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Pembelian {
    private int idPembelian;
    private Timestamp tanggal;
    private int idUser;
    private int idSupplier;
    private double total;

    private String username;
    private String namaSupplier;

    private List<DetailPembelian> detailList = new ArrayList<>();

    public Pembelian() {}

    public int getIdPembelian() { return idPembelian; }
    public void setIdPembelian(int idPembelian) { this.idPembelian = idPembelian; }

    public Timestamp getTanggal() { return tanggal; }
    public void setTanggal(Timestamp tanggal) { this.tanggal = tanggal; }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public int getIdSupplier() { return idSupplier; }
    public void setIdSupplier(int idSupplier) { this.idSupplier = idSupplier; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getNamaSupplier() { return namaSupplier; }
    public void setNamaSupplier(String namaSupplier) { this.namaSupplier = namaSupplier; }

    public List<DetailPembelian> getDetailList() { return detailList; }
    public void setDetailList(List<DetailPembelian> detailList) { this.detailList = detailList; }
}
