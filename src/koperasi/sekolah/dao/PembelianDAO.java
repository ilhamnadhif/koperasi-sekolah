package koperasi.sekolah.dao;

import koperasi.sekolah.config.DatabaseConnection;
import koperasi.sekolah.model.Pembelian;
import koperasi.sekolah.model.DetailPembelian;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PembelianDAO {

    public int insertPembelian(Pembelian p) throws SQLException {
        String sql = "INSERT INTO pembelian (id_user, id_supplier, total) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getIdUser());
            ps.setInt(2, p.getIdSupplier());
            ps.setDouble(3, p.getTotal());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    public boolean insertDetail(DetailPembelian d) throws SQLException {
        String sql = "INSERT INTO detail_pembelian (id_pembelian, id_barang, qty, harga_beli, subtotal) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, d.getIdPembelian());
            ps.setInt(2, d.getIdBarang());
            ps.setInt(3, d.getQty());
            ps.setDouble(4, d.getHargaBeli());
            ps.setDouble(5, d.getSubtotal());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Pembelian> getAll() throws SQLException {
        List<Pembelian> list = new ArrayList<>();
        String sql = "SELECT p.*, u.username, s.nama_supplier " +
                     "FROM pembelian p " +
                     "JOIN users u ON p.id_user = u.id_user " +
                     "JOIN supplier s ON p.id_supplier = s.id_supplier " +
                     "ORDER BY p.tanggal DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<Pembelian> getBySupplierId(int idSupplier) throws SQLException {
        List<Pembelian> list = new ArrayList<>();
        String sql = "SELECT p.*, u.username, s.nama_supplier " +
                     "FROM pembelian p " +
                     "JOIN users u ON p.id_user = u.id_user " +
                     "JOIN supplier s ON p.id_supplier = s.id_supplier " +
                     "WHERE p.id_supplier = ? " +
                     "ORDER BY p.tanggal DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSupplier);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    public List<Pembelian> searchByDate(Date startDate, Date endDate) throws SQLException {
        List<Pembelian> list = new ArrayList<>();
        String sql = "SELECT p.*, u.username, s.nama_supplier " +
                     "FROM pembelian p " +
                     "JOIN users u ON p.id_user = u.id_user " +
                     "JOIN supplier s ON p.id_supplier = s.id_supplier " +
                     "WHERE DATE(p.tanggal) BETWEEN ? AND ? " +
                     "ORDER BY p.tanggal DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, startDate);
            ps.setDate(2, endDate);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    public List<DetailPembelian> getDetailsByPembelianId(int idPembelian) throws SQLException {
        List<DetailPembelian> list = new ArrayList<>();
        String sql = "SELECT d.*, b.kode_barang, b.nama_barang " +
                     "FROM detail_pembelian d " +
                     "JOIN barang b ON d.id_barang = b.id_barang " +
                     "WHERE d.id_pembelian = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPembelian);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DetailPembelian d = new DetailPembelian();
                    d.setIdDetailPembelian(rs.getInt("id_detail_pembelian"));
                    d.setIdPembelian(rs.getInt("id_pembelian"));
                    d.setIdBarang(rs.getInt("id_barang"));
                    d.setQty(rs.getInt("qty"));
                    d.setHargaBeli(rs.getDouble("harga_beli"));
                    d.setSubtotal(rs.getDouble("subtotal"));
                    d.setKodeBarang(rs.getString("kode_barang"));
                    d.setNamaBarang(rs.getString("nama_barang"));
                    list.add(d);
                }
            }
        }
        return list;
    }

    private Pembelian mapRow(ResultSet rs) throws SQLException {
        Pembelian p = new Pembelian();
        p.setIdPembelian(rs.getInt("id_pembelian"));
        p.setTanggal(rs.getTimestamp("tanggal"));
        p.setIdUser(rs.getInt("id_user"));
        p.setIdSupplier(rs.getInt("id_supplier"));
        p.setTotal(rs.getDouble("total"));
        p.setUsername(rs.getString("username"));
        p.setNamaSupplier(rs.getString("nama_supplier"));
        return p;
    }
}
