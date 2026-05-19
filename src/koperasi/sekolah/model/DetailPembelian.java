package koperasi.sekolah.model;

public class DetailPembelian {
    private int idDetailPembelian;
    private int idPembelian;
    private int idBarang;
    private int qty;
    private double hargaBeli;
    private double subtotal;

    private String kodeBarang;
    private String namaBarang;

    public DetailPembelian() {}

    public int getIdDetailPembelian() { return idDetailPembelian; }
    public void setIdDetailPembelian(int idDetailPembelian) { this.idDetailPembelian = idDetailPembelian; }

    public int getIdPembelian() { return idPembelian; }
    public void setIdPembelian(int idPembelian) { this.idPembelian = idPembelian; }

    public int getIdBarang() { return idBarang; }
    public void setIdBarang(int idBarang) { this.idBarang = idBarang; }

    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }

    public double getHargaBeli() { return hargaBeli; }
    public void setHargaBeli(double hargaBeli) { this.hargaBeli = hargaBeli; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public String getKodeBarang() { return kodeBarang; }
    public void setKodeBarang(String kodeBarang) { this.kodeBarang = kodeBarang; }

    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }
}
