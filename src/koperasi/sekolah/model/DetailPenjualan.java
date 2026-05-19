package koperasi.sekolah.model;

public class DetailPenjualan {
    private int idDetailPenjualan;
    private int idPenjualan;
    private int idBarang;
    private int qty;
    private double hargaJual;
    private double subtotal;

    private String kodeBarang;
    private String namaBarang;

    public DetailPenjualan() {}

    public int getIdDetailPenjualan() { return idDetailPenjualan; }
    public void setIdDetailPenjualan(int idDetailPenjualan) { this.idDetailPenjualan = idDetailPenjualan; }

    public int getIdPenjualan() { return idPenjualan; }
    public void setIdPenjualan(int idPenjualan) { this.idPenjualan = idPenjualan; }

    public int getIdBarang() { return idBarang; }
    public void setIdBarang(int idBarang) { this.idBarang = idBarang; }

    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }

    public double getHargaJual() { return hargaJual; }
    public void setHargaJual(double hargaJual) { this.hargaJual = hargaJual; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public String getKodeBarang() { return kodeBarang; }
    public void setKodeBarang(String kodeBarang) { this.kodeBarang = kodeBarang; }

    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }
}
