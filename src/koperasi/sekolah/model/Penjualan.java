package koperasi.sekolah.model;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Penjualan {
    private int idPenjualan;
    private Timestamp tanggal;
    private int idUser;
    private Integer idAnggota;  // nullable
    private String namaPembeli;
    private double total;

    private String username;
    private String namaAnggota;

    private List<DetailPenjualan> detailList = new ArrayList<>();

    public Penjualan() {}

    public int getIdPenjualan() { return idPenjualan; }
    public void setIdPenjualan(int idPenjualan) { this.idPenjualan = idPenjualan; }

    public Timestamp getTanggal() { return tanggal; }
    public void setTanggal(Timestamp tanggal) { this.tanggal = tanggal; }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public Integer getIdAnggota() { return idAnggota; }
    public void setIdAnggota(Integer idAnggota) { this.idAnggota = idAnggota; }

    public String getNamaPembeli() { return namaPembeli; }
    public void setNamaPembeli(String namaPembeli) { this.namaPembeli = namaPembeli; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getNamaAnggota() { return namaAnggota; }
    public void setNamaAnggota(String namaAnggota) { this.namaAnggota = namaAnggota; }

    public List<DetailPenjualan> getDetailList() { return detailList; }
    public void setDetailList(List<DetailPenjualan> detailList) { this.detailList = detailList; }
}
