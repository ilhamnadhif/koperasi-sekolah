package koperasi.sekolah.dao;

import koperasi.sekolah.config.DatabaseConnection;
import koperasi.sekolah.model.SupplierModel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SupplierDAO {

    public List<SupplierModel> getAll() throws SQLException {
        List<SupplierModel> list = new ArrayList<>();
        String sql = "SELECT s.*, u.username FROM supplier s JOIN users u ON s.id_user = u.id_user ORDER BY s.nama_supplier";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<SupplierModel> getAllActive() throws SQLException {
        List<SupplierModel> list = new ArrayList<>();
        String sql = "SELECT s.*, u.username FROM supplier s JOIN users u ON s.id_user = u.id_user WHERE s.status_supplier = 'Aktif' ORDER BY s.nama_supplier";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<SupplierModel> search(String keyword) throws SQLException {
        List<SupplierModel> list = new ArrayList<>();
        String sql = "SELECT s.*, u.username FROM supplier s JOIN users u ON s.id_user = u.id_user WHERE s.nama_supplier LIKE ? ORDER BY s.nama_supplier";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    public SupplierModel getById(int id) throws SQLException {
        String sql = "SELECT s.*, u.username FROM supplier s JOIN users u ON s.id_user = u.id_user WHERE s.id_supplier = ?";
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

    public SupplierModel getByUserId(int idUser) throws SQLException {
        String sql = "SELECT s.*, u.username FROM supplier s JOIN users u ON s.id_user = u.id_user WHERE s.id_user = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUser);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public boolean insert(SupplierModel s) throws SQLException {
        String sql = "INSERT INTO supplier (id_user, nama_supplier, no_hp, alamat, status_supplier) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, s.getIdUser());
            ps.setString(2, s.getNamaSupplier());
            ps.setString(3, s.getNoHp());
            ps.setString(4, s.getAlamat());
            ps.setString(5, s.getStatusSupplier());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(SupplierModel s) throws SQLException {
        String sql = "UPDATE supplier SET nama_supplier = ?, no_hp = ?, alamat = ?, status_supplier = ? WHERE id_supplier = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getNamaSupplier());
            ps.setString(2, s.getNoHp());
            ps.setString(3, s.getAlamat());
            ps.setString(4, s.getStatusSupplier());
            ps.setInt(5, s.getIdSupplier());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateStatus(int idSupplier, String status) throws SQLException {
        String sql = "UPDATE supplier SET status_supplier = ? WHERE id_supplier = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, idSupplier);
            return ps.executeUpdate() > 0;
        }
    }

    private SupplierModel mapRow(ResultSet rs) throws SQLException {
        SupplierModel s = new SupplierModel();
        s.setIdSupplier(rs.getInt("id_supplier"));
        s.setIdUser(rs.getInt("id_user"));
        s.setNamaSupplier(rs.getString("nama_supplier"));
        s.setNoHp(rs.getString("no_hp"));
        s.setAlamat(rs.getString("alamat"));
        s.setStatusSupplier(rs.getString("status_supplier"));
        try {
            s.setUsername(rs.getString("username"));
        } catch (SQLException e) {
            // username may not be in result set
        }
        return s;
    }
}
