package koperasi.sekolah.dao;

import koperasi.sekolah.config.DatabaseConnection;
import koperasi.sekolah.model.Anggota;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnggotaDAO {

    public List<Anggota> getAll() throws SQLException {
        List<Anggota> list = new ArrayList<>();
        String sql = "SELECT a.*, u.username FROM anggota a JOIN users u ON a.id_user = u.id_user ORDER BY a.nis_nisn";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<Anggota> getAllActive() throws SQLException {
        List<Anggota> list = new ArrayList<>();
        String sql = "SELECT a.*, u.username FROM anggota a JOIN users u ON a.id_user = u.id_user WHERE a.status_anggota = 'Aktif' ORDER BY a.nis_nisn";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<Anggota> search(String keyword) throws SQLException {
        List<Anggota> list = new ArrayList<>();
        String sql = "SELECT a.*, u.username FROM anggota a JOIN users u ON a.id_user = u.id_user WHERE a.nis_nisn LIKE ? OR a.nama_anggota LIKE ? OR a.kelas LIKE ? ORDER BY a.nis_nisn";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ps.setString(3, kw);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    public Anggota getById(int id) throws SQLException {
        String sql = "SELECT a.*, u.username FROM anggota a JOIN users u ON a.id_user = u.id_user WHERE a.id_anggota = ?";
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

    public Anggota getByUserId(int idUser) throws SQLException {
        String sql = "SELECT a.*, u.username FROM anggota a JOIN users u ON a.id_user = u.id_user WHERE a.id_user = ?";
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

    public boolean isNisExists(String nis) throws SQLException {
        String sql = "SELECT COUNT(*) FROM anggota WHERE nis_nisn = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nis);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    public boolean insert(Anggota a) throws SQLException {
        String sql = "INSERT INTO anggota (id_user, nis_nisn, nama_anggota, kelas, no_hp, alamat, status_anggota) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getIdUser());
            ps.setString(2, a.getNisNisn());
            ps.setString(3, a.getNamaAnggota());
            ps.setString(4, a.getKelas());
            ps.setString(5, a.getNoHp());
            ps.setString(6, a.getAlamat());
            ps.setString(7, a.getStatusAnggota());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(Anggota a) throws SQLException {
        String sql = "UPDATE anggota SET nis_nisn = ?, nama_anggota = ?, kelas = ?, no_hp = ?, alamat = ?, status_anggota = ? WHERE id_anggota = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getNisNisn());
            ps.setString(2, a.getNamaAnggota());
            ps.setString(3, a.getKelas());
            ps.setString(4, a.getNoHp());
            ps.setString(5, a.getAlamat());
            ps.setString(6, a.getStatusAnggota());
            ps.setInt(7, a.getIdAnggota());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateStatus(int idAnggota, String status) throws SQLException {
        String sql = "UPDATE anggota SET status_anggota = ? WHERE id_anggota = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, idAnggota);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateSaldo(int idAnggota, double saldoBaru) throws SQLException {
        String sql = "UPDATE anggota SET saldo_simpanan = ? WHERE id_anggota = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, saldoBaru);
            ps.setInt(2, idAnggota);
            return ps.executeUpdate() > 0;
        }
    }

    private Anggota mapRow(ResultSet rs) throws SQLException {
        Anggota a = new Anggota();
        a.setIdAnggota(rs.getInt("id_anggota"));
        a.setIdUser(rs.getInt("id_user"));
        a.setNisNisn(rs.getString("nis_nisn"));
        a.setNamaAnggota(rs.getString("nama_anggota"));
        a.setKelas(rs.getString("kelas"));
        a.setNoHp(rs.getString("no_hp"));
        a.setAlamat(rs.getString("alamat"));
        a.setSaldoSimpanan(rs.getDouble("saldo_simpanan"));
        a.setStatusAnggota(rs.getString("status_anggota"));
        try {
            a.setUsername(rs.getString("username"));
        } catch (SQLException e) {
            // username may not be in result set
        }
        return a;
    }
}
