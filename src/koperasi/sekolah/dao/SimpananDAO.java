package koperasi.sekolah.dao;

import koperasi.sekolah.config.DatabaseConnection;
import koperasi.sekolah.model.Simpanan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SimpananDAO {

    public boolean insert(Simpanan s) throws SQLException {
        String sql = "INSERT INTO simpanan (id_anggota, nominal, keterangan) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, s.getIdAnggota());
            ps.setDouble(2, s.getNominal());
            ps.setString(3, s.getKeterangan());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean approve(int idSimpanan, int idAdmin) throws SQLException {
        String sql = "UPDATE simpanan SET status = 'Disetujui', id_admin = ?, tanggal_approval = NOW() WHERE id_simpanan = ? AND status = 'Pending'";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAdmin);
            ps.setInt(2, idSimpanan);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean reject(int idSimpanan, int idAdmin, String catatan) throws SQLException {
        String sql = "UPDATE simpanan SET status = 'Ditolak', id_admin = ?, tanggal_approval = NOW(), catatan_admin = ? WHERE id_simpanan = ? AND status = 'Pending'";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAdmin);
            ps.setString(2, catatan);
            ps.setInt(3, idSimpanan);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Simpanan> getByStatus(String status) throws SQLException {
        List<Simpanan> list = new ArrayList<>();
        String sql = "SELECT s.*, a.nama_anggota, a.nis_nisn " +
                     "FROM simpanan s " +
                     "JOIN anggota a ON s.id_anggota = a.id_anggota " +
                     "WHERE s.status = ? " +
                     "ORDER BY s.tanggal_pengajuan DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    public List<Simpanan> getAll() throws SQLException {
        List<Simpanan> list = new ArrayList<>();
        String sql = "SELECT s.*, a.nama_anggota, a.nis_nisn " +
                     "FROM simpanan s " +
                     "JOIN anggota a ON s.id_anggota = a.id_anggota " +
                     "ORDER BY s.tanggal_pengajuan DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<Simpanan> getByAnggotaId(int idAnggota) throws SQLException {
        List<Simpanan> list = new ArrayList<>();
        String sql = "SELECT s.*, a.nama_anggota, a.nis_nisn " +
                     "FROM simpanan s " +
                     "JOIN anggota a ON s.id_anggota = a.id_anggota " +
                     "WHERE s.id_anggota = ? " +
                     "ORDER BY s.tanggal_pengajuan DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAnggota);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    public Simpanan getById(int id) throws SQLException {
        String sql = "SELECT s.*, a.nama_anggota, a.nis_nisn " +
                     "FROM simpanan s " +
                     "JOIN anggota a ON s.id_anggota = a.id_anggota " +
                     "WHERE s.id_simpanan = ?";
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

    private Simpanan mapRow(ResultSet rs) throws SQLException {
        Simpanan s = new Simpanan();
        s.setIdSimpanan(rs.getInt("id_simpanan"));
        s.setIdAnggota(rs.getInt("id_anggota"));
        s.setTanggalPengajuan(rs.getTimestamp("tanggal_pengajuan"));
        s.setNominal(rs.getDouble("nominal"));
        s.setStatus(rs.getString("status"));
        s.setKeterangan(rs.getString("keterangan"));
        int idAdmin = rs.getInt("id_admin");
        if (!rs.wasNull()) {
            s.setIdAdmin(idAdmin);
        }
        s.setTanggalApproval(rs.getTimestamp("tanggal_approval"));
        s.setCatatanAdmin(rs.getString("catatan_admin"));
        s.setNamaAnggota(rs.getString("nama_anggota"));
        s.setNisNisn(rs.getString("nis_nisn"));
        return s;
    }
}
