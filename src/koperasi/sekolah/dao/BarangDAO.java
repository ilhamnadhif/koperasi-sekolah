package koperasi.sekolah.dao;

import koperasi.sekolah.config.DatabaseConnection;
import koperasi.sekolah.model.Barang;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BarangDAO {

    public List<Barang> getAll() throws SQLException {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT * FROM barang ORDER BY kode_barang";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<Barang> getAllActive() throws SQLException {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT * FROM barang WHERE status_barang = 'Aktif' ORDER BY kode_barang";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<Barang> search(String keyword) throws SQLException {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT * FROM barang WHERE kode_barang LIKE ? OR nama_barang LIKE ? ORDER BY kode_barang";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    public Barang getById(int id) throws SQLException {
        String sql = "SELECT * FROM barang WHERE id_barang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public Barang getByKode(String kode) throws SQLException {
        String sql = "SELECT * FROM barang WHERE kode_barang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public boolean isKodeExists(String kode) throws SQLException {
        String sql = "SELECT COUNT(*) FROM barang WHERE kode_barang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    public boolean insert(Barang b) throws SQLException {
        String sql = "INSERT INTO barang (kode_barang, nama_barang, harga_beli, harga_jual, stok, stok_minimum, satuan, status_barang) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getKodeBarang());
            ps.setString(2, b.getNamaBarang());
            ps.setDouble(3, b.getHargaBeli());
            ps.setDouble(4, b.getHargaJual());
            ps.setInt(5, b.getStok());
            ps.setInt(6, b.getStokMinimum());
            ps.setString(7, b.getSatuan());
            ps.setString(8, b.getStatusBarang());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(Barang b) throws SQLException {
        String sql = "UPDATE barang SET kode_barang = ?, nama_barang = ?, harga_beli = ?, harga_jual = ?, stok = ?, stok_minimum = ?, satuan = ?, status_barang = ? WHERE id_barang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getKodeBarang());
            ps.setString(2, b.getNamaBarang());
            ps.setDouble(3, b.getHargaBeli());
            ps.setDouble(4, b.getHargaJual());
            ps.setInt(5, b.getStok());
            ps.setInt(6, b.getStokMinimum());
            ps.setString(7, b.getSatuan());
            ps.setString(8, b.getStatusBarang());
            ps.setInt(9, b.getIdBarang());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateStatus(int idBarang, String status) throws SQLException {
        String sql = "UPDATE barang SET status_barang = ? WHERE id_barang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, idBarang);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateStok(int idBarang, int stokBaru) throws SQLException {
        String sql = "UPDATE barang SET stok = ? WHERE id_barang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, stokBaru);
            ps.setInt(2, idBarang);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateHargaBeli(int idBarang, double hargaBeliBaru) throws SQLException {
        String sql = "UPDATE barang SET harga_beli = ? WHERE id_barang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, hargaBeliBaru);
            ps.setInt(2, idBarang);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Barang> getStokMenipis() throws SQLException {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT * FROM barang WHERE stok <= stok_minimum AND stok > 0 AND status_barang = 'Aktif' ORDER BY stok ASC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<Barang> getStokHabis() throws SQLException {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT * FROM barang WHERE stok = 0 AND status_barang = 'Aktif' ORDER BY nama_barang";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public boolean isUsedInTransaction(int idBarang) throws SQLException {
        String sql = "SELECT (SELECT COUNT(*) FROM detail_penjualan WHERE id_barang = ?) + (SELECT COUNT(*) FROM detail_pembelian WHERE id_barang = ?) AS total";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idBarang);
            ps.setInt(2, idBarang);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }
        }
        return false;
    }

    private Barang mapRow(ResultSet rs) throws SQLException {
        Barang b = new Barang();
        b.setIdBarang(rs.getInt("id_barang"));
        b.setKodeBarang(rs.getString("kode_barang"));
        b.setNamaBarang(rs.getString("nama_barang"));
        b.setHargaBeli(rs.getDouble("harga_beli"));
        b.setHargaJual(rs.getDouble("harga_jual"));
        b.setStok(rs.getInt("stok"));
        b.setStokMinimum(rs.getInt("stok_minimum"));
        b.setSatuan(rs.getString("satuan"));
        b.setStatusBarang(rs.getString("status_barang"));
        b.setCreatedAt(rs.getTimestamp("created_at"));
        b.setUpdatedAt(rs.getTimestamp("updated_at"));
        return b;
    }
}
