package koperasi.sekolah.dao;

import koperasi.sekolah.config.DatabaseConnection;
import koperasi.sekolah.model.Penjualan;
import koperasi.sekolah.model.DetailPenjualan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PenjualanDAO {

    public int insertPenjualan(Penjualan p) throws SQLException {
        String sql = "INSERT INTO penjualan (id_user, id_anggota, nama_pembeli, total) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getIdUser());
            if (p.getIdAnggota() != null) {
                ps.setInt(2, p.getIdAnggota());
            } else {
                ps.setNull(2, Types.INTEGER);
            }
            ps.setString(3, p.getNamaPembeli());
            ps.setDouble(4, p.getTotal());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    public boolean insertDetail(DetailPenjualan d) throws SQLException {
        String sql = "INSERT INTO detail_penjualan (id_penjualan, id_barang, qty, harga_jual, subtotal) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, d.getIdPenjualan());
            ps.setInt(2, d.getIdBarang());
            ps.setInt(3, d.getQty());
            ps.setDouble(4, d.getHargaJual());
            ps.setDouble(5, d.getSubtotal());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Penjualan> getAll() throws SQLException {
        List<Penjualan> list = new ArrayList<>();
        String sql = "SELECT p.*, u.username, COALESCE(a.nama_anggota, p.nama_pembeli) AS nama_anggota_display " +
                     "FROM penjualan p " +
                     "JOIN users u ON p.id_user = u.id_user " +
                     "LEFT JOIN anggota a ON p.id_anggota = a.id_anggota " +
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

    public List<Penjualan> searchByDate(Date startDate, Date endDate) throws SQLException {
        List<Penjualan> list = new ArrayList<>();
        String sql = "SELECT p.*, u.username, COALESCE(a.nama_anggota, p.nama_pembeli) AS nama_anggota_display " +
                     "FROM penjualan p " +
                     "JOIN users u ON p.id_user = u.id_user " +
                     "LEFT JOIN anggota a ON p.id_anggota = a.id_anggota " +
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

    public List<Penjualan> getAllWithDetails() throws SQLException {
        List<Penjualan> list = getAll();
        for (Penjualan p : list) {
            p.setDetailList(getDetailsByPenjualanId(p.getIdPenjualan()));
        }
        return list;
    }

    public List<Penjualan> searchByDateWithDetails(Date startDate, Date endDate) throws SQLException {
        List<Penjualan> list = searchByDate(startDate, endDate);
        for (Penjualan p : list) {
            p.setDetailList(getDetailsByPenjualanId(p.getIdPenjualan()));
        }
        return list;
    }

    public List<DetailPenjualan> getDetailsByPenjualanId(int idPenjualan) throws SQLException {
        List<DetailPenjualan> list = new ArrayList<>();
        String sql = "SELECT d.*, b.kode_barang, b.nama_barang " +
                     "FROM detail_penjualan d " +
                     "JOIN barang b ON d.id_barang = b.id_barang " +
                     "WHERE d.id_penjualan = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPenjualan);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DetailPenjualan d = new DetailPenjualan();
                    d.setIdDetailPenjualan(rs.getInt("id_detail_penjualan"));
                    d.setIdPenjualan(rs.getInt("id_penjualan"));
                    d.setIdBarang(rs.getInt("id_barang"));
                    d.setQty(rs.getInt("qty"));
                    d.setHargaJual(rs.getDouble("harga_jual"));
                    d.setSubtotal(rs.getDouble("subtotal"));
                    d.setKodeBarang(rs.getString("kode_barang"));
                    d.setNamaBarang(rs.getString("nama_barang"));
                    list.add(d);
                }
            }
        }
        return list;
    }

    private Penjualan mapRow(ResultSet rs) throws SQLException {
        Penjualan p = new Penjualan();
        p.setIdPenjualan(rs.getInt("id_penjualan"));
        p.setTanggal(rs.getTimestamp("tanggal"));
        p.setIdUser(rs.getInt("id_user"));
        int idAnggota = rs.getInt("id_anggota");
        if (!rs.wasNull()) {
            p.setIdAnggota(idAnggota);
        }
        p.setNamaPembeli(rs.getString("nama_pembeli"));
        p.setTotal(rs.getDouble("total"));
        p.setUsername(rs.getString("username"));
        try {
            p.setNamaAnggota(rs.getString("nama_anggota_display"));
        } catch (SQLException e) {
            p.setNamaAnggota(p.getNamaPembeli());
        }
        return p;
    }
}
