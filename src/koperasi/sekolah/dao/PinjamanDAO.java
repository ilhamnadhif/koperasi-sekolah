package koperasi.sekolah.dao;

import koperasi.sekolah.config.DatabaseConnection;
import koperasi.sekolah.model.Pinjaman;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PinjamanDAO {

    public boolean insert(Pinjaman p) throws SQLException {
        String sql = "INSERT INTO pinjaman (id_anggota, nominal, keterangan) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getIdAnggota());
            ps.setDouble(2, p.getNominal());
            ps.setString(3, p.getKeterangan());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean approve(int idPinjaman, int idAdmin) throws SQLException {
        String sql = "UPDATE pinjaman SET status = 'Disetujui', id_admin = ?, tanggal_approval = NOW() WHERE id_pinjaman = ? AND status = 'Pending'";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAdmin);
            ps.setInt(2, idPinjaman);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean reject(int idPinjaman, int idAdmin, String catatan) throws SQLException {
        String sql = "UPDATE pinjaman SET status = 'Ditolak', id_admin = ?, tanggal_approval = NOW(), catatan_admin = ? WHERE id_pinjaman = ? AND status = 'Pending'";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAdmin);
            ps.setString(2, catatan);
            ps.setInt(3, idPinjaman);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean markLunas(int idPinjaman, int idAdmin) throws SQLException {
        String sql = "UPDATE pinjaman SET status = 'Lunas', id_admin = ?, tanggal_approval = NOW() WHERE id_pinjaman = ? AND status = 'Disetujui'";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAdmin);
            ps.setInt(2, idPinjaman);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Pinjaman> getByStatus(String status) throws SQLException {
        List<Pinjaman> list = new ArrayList<>();
        String sql = "SELECT p.*, a.nama_anggota, a.nis_nisn " +
                     "FROM pinjaman p " +
                     "JOIN anggota a ON p.id_anggota = a.id_anggota " +
                     "WHERE p.status = ? " +
                     "ORDER BY p.tanggal_pengajuan DESC";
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

    public List<Pinjaman> getAll() throws SQLException {
        List<Pinjaman> list = new ArrayList<>();
        String sql = "SELECT p.*, a.nama_anggota, a.nis_nisn " +
                     "FROM pinjaman p " +
                     "JOIN anggota a ON p.id_anggota = a.id_anggota " +
                     "ORDER BY p.tanggal_pengajuan DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<Pinjaman> getByAnggotaId(int idAnggota) throws SQLException {
        List<Pinjaman> list = new ArrayList<>();
        String sql = "SELECT p.*, a.nama_anggota, a.nis_nisn " +
                     "FROM pinjaman p " +
                     "JOIN anggota a ON p.id_anggota = a.id_anggota " +
                     "WHERE p.id_anggota = ? " +
                     "ORDER BY p.tanggal_pengajuan DESC";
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

    public Pinjaman getById(int id) throws SQLException {
        String sql = "SELECT p.*, a.nama_anggota, a.nis_nisn " +
                     "FROM pinjaman p " +
                     "JOIN anggota a ON p.id_anggota = a.id_anggota " +
                     "WHERE p.id_pinjaman = ?";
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

    private Pinjaman mapRow(ResultSet rs) throws SQLException {
        Pinjaman p = new Pinjaman();
        p.setIdPinjaman(rs.getInt("id_pinjaman"));
        p.setIdAnggota(rs.getInt("id_anggota"));
        p.setTanggalPengajuan(rs.getTimestamp("tanggal_pengajuan"));
        p.setNominal(rs.getDouble("nominal"));
        p.setStatus(rs.getString("status"));
        p.setKeterangan(rs.getString("keterangan"));
        int idAdmin = rs.getInt("id_admin");
        if (!rs.wasNull()) {
            p.setIdAdmin(idAdmin);
        }
        p.setTanggalApproval(rs.getTimestamp("tanggal_approval"));
        p.setCatatanAdmin(rs.getString("catatan_admin"));
        p.setNamaAnggota(rs.getString("nama_anggota"));
        p.setNisNisn(rs.getString("nis_nisn"));
        return p;
    }
}
