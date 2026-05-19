package koperasi.sekolah.model;

public class Anggota {
    private int idAnggota;
    private int idUser;
    private String nisNisn;
    private String namaAnggota;
    private String kelas;
    private String noHp;
    private String alamat;
    private double saldoSimpanan;
    private String statusAnggota;

    private String username;

    public Anggota() {}

    public int getIdAnggota() { return idAnggota; }
    public void setIdAnggota(int idAnggota) { this.idAnggota = idAnggota; }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public String getNisNisn() { return nisNisn; }
    public void setNisNisn(String nisNisn) { this.nisNisn = nisNisn; }

    public String getNamaAnggota() { return namaAnggota; }
    public void setNamaAnggota(String namaAnggota) { this.namaAnggota = namaAnggota; }

    public String getKelas() { return kelas; }
    public void setKelas(String kelas) { this.kelas = kelas; }

    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) { this.noHp = noHp; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    public double getSaldoSimpanan() { return saldoSimpanan; }
    public void setSaldoSimpanan(double saldoSimpanan) { this.saldoSimpanan = saldoSimpanan; }

    public String getStatusAnggota() { return statusAnggota; }
    public void setStatusAnggota(String statusAnggota) { this.statusAnggota = statusAnggota; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    @Override
    public String toString() {
        return nisNisn + " - " + namaAnggota;
    }
}
