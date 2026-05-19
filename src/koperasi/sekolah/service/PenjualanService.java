package koperasi.sekolah.service;

import koperasi.sekolah.dao.PenjualanDAO;
import koperasi.sekolah.dao.BarangDAO;
import koperasi.sekolah.model.Penjualan;
import koperasi.sekolah.model.DetailPenjualan;
import koperasi.sekolah.model.Barang;
import java.sql.SQLException;
import java.util.List;

public class PenjualanService {

    private PenjualanDAO penjualanDAO = new PenjualanDAO();
    private BarangDAO barangDAO = new BarangDAO();

    public void simpanPenjualan(Penjualan penjualan, List<DetailPenjualan> detailList) throws Exception {

        for (DetailPenjualan d : detailList) {
            if (d.getQty() <= 0) {
                throw new IllegalArgumentException("Qty harus lebih dari 0.");
            }

            Barang barang = barangDAO.getById(d.getIdBarang());
            if (barang == null || "Nonaktif".equals(barang.getStatusBarang())) {
                throw new IllegalArgumentException("Barang tidak tersedia atau nonaktif: " + d.getNamaBarang());
            }
            if (barang.getStok() < d.getQty()) {
                throw new IllegalArgumentException("Stok tidak cukup untuk: " + barang.getNamaBarang()
                    + " (Stok: " + barang.getStok() + ", Diminta: " + d.getQty() + ")");
            }
        }

        double total = 0;
        for (DetailPenjualan d : detailList) {
            Barang barang = barangDAO.getById(d.getIdBarang());
            d.setHargaJual(barang.getHargaJual());
            d.setSubtotal(d.getHargaJual() * d.getQty());
            total += d.getSubtotal();
        }
        penjualan.setTotal(total);

        int idPenjualan = penjualanDAO.insertPenjualan(penjualan);
        if (idPenjualan == -1) {
            throw new SQLException("Gagal menyimpan header penjualan.");
        }

        for (DetailPenjualan d : detailList) {
            d.setIdPenjualan(idPenjualan);
            penjualanDAO.insertDetail(d);

            Barang barang = barangDAO.getById(d.getIdBarang());
            int stokBaru = barang.getStok() - d.getQty();
            barangDAO.updateStok(d.getIdBarang(), stokBaru);
        }
    }

    public List<Penjualan> getAllPenjualan() throws SQLException {
        return penjualanDAO.getAll();
    }

    public List<Penjualan> getLaporanByTanggal(java.sql.Date start, java.sql.Date end) throws SQLException {
        return penjualanDAO.searchByDateWithDetails(start, end);
    }
}
