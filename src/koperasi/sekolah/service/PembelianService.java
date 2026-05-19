package koperasi.sekolah.service;

import koperasi.sekolah.dao.PembelianDAO;
import koperasi.sekolah.dao.BarangDAO;
import koperasi.sekolah.model.Pembelian;
import koperasi.sekolah.model.DetailPembelian;
import koperasi.sekolah.model.Barang;
import java.sql.SQLException;
import java.util.List;

public class PembelianService {

    private PembelianDAO pembelianDAO = new PembelianDAO();
    private BarangDAO barangDAO = new BarangDAO();

    public void simpanPembelian(Pembelian pembelian, List<DetailPembelian> detailList) throws Exception {

        for (DetailPembelian d : detailList) {
            if (d.getQty() <= 0) {
                throw new IllegalArgumentException("Qty harus lebih dari 0.");
            }
            if (d.getHargaBeli() < 0) {
                throw new IllegalArgumentException("Harga beli tidak boleh minus.");
            }

            Barang barang = barangDAO.getById(d.getIdBarang());
            if (barang == null || "Nonaktif".equals(barang.getStatusBarang())) {
                throw new IllegalArgumentException("Barang tidak tersedia atau nonaktif: " + d.getNamaBarang());
            }
        }

        double total = 0;
        for (DetailPembelian d : detailList) {
            d.setSubtotal(d.getHargaBeli() * d.getQty());
            total += d.getSubtotal();
        }
        pembelian.setTotal(total);

        int idPembelian = pembelianDAO.insertPembelian(pembelian);
        if (idPembelian == -1) {
            throw new SQLException("Gagal menyimpan header pembelian.");
        }

        for (DetailPembelian d : detailList) {
            d.setIdPembelian(idPembelian);
            pembelianDAO.insertDetail(d);

            Barang barang = barangDAO.getById(d.getIdBarang());
            int stokBaru = barang.getStok() + d.getQty();
            barangDAO.updateStok(d.getIdBarang(), stokBaru);

            barangDAO.updateHargaBeli(d.getIdBarang(), d.getHargaBeli());
        }
    }

    public List<Pembelian> getAllPembelian() throws SQLException {
        return pembelianDAO.getAll();
    }

    public List<Pembelian> getPembelianBySupplier(int idSupplier) throws SQLException {
        return pembelianDAO.getBySupplierId(idSupplier);
    }

    public List<Pembelian> getLaporanByTanggal(java.sql.Date start, java.sql.Date end) throws SQLException {
        return pembelianDAO.searchByDate(start, end);
    }
}
