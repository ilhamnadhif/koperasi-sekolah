package koperasi.sekolah.model;

import java.sql.Timestamp;

public class Simpanan {
    private int idSimpanan;
    private int idAnggota;
    private Timestamp tanggalPengajuan;
    private double nominal;
    private String status;
    private String keterangan;
    private Integer idAdmin;
    private Timestamp tanggalApproval;
    private String catatanAdmin;

    private String namaAnggota;
    private String nisNisn;

    public Simpanan() {}

    public int getIdSimpanan() { return idSimpanan; }
    public void setIdSimpanan(int idSimpanan) { this.idSimpanan = idSimpanan; }

    public int getIdAnggota() { return idAnggota; }
    public void setIdAnggota(int idAnggota) { this.idAnggota = idAnggota; }

    public Timestamp getTanggalPengajuan() { return tanggalPengajuan; }
    public void setTanggalPengajuan(Timestamp tanggalPengajuan) { this.tanggalPengajuan = tanggalPengajuan; }

    public double getNominal() { return nominal; }
    public void setNominal(double nominal) { this.nominal = nominal; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getKeterangan() { return keterangan; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }

    public Integer getIdAdmin() { return idAdmin; }
    public void setIdAdmin(Integer idAdmin) { this.idAdmin = idAdmin; }

    public Timestamp getTanggalApproval() { return tanggalApproval; }
    public void setTanggalApproval(Timestamp tanggalApproval) { this.tanggalApproval = tanggalApproval; }

    public String getCatatanAdmin() { return catatanAdmin; }
    public void setCatatanAdmin(String catatanAdmin) { this.catatanAdmin = catatanAdmin; }

    public String getNamaAnggota() { return namaAnggota; }
    public void setNamaAnggota(String namaAnggota) { this.namaAnggota = namaAnggota; }

    public String getNisNisn() { return nisNisn; }
    public void setNisNisn(String nisNisn) { this.nisNisn = nisNisn; }
}
