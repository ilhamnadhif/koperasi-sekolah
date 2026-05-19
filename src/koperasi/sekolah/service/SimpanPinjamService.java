package koperasi.sekolah.service;

import koperasi.sekolah.dao.SimpananDAO;
import koperasi.sekolah.dao.PinjamanDAO;
import koperasi.sekolah.dao.AnggotaDAO;
import koperasi.sekolah.model.Simpanan;
import koperasi.sekolah.model.Pinjaman;
import koperasi.sekolah.model.Anggota;
import java.sql.SQLException;
import java.util.List;

public class SimpanPinjamService {

    private SimpananDAO simpananDAO = new SimpananDAO();
    private PinjamanDAO pinjamanDAO = new PinjamanDAO();
    private AnggotaDAO anggotaDAO = new AnggotaDAO();

    public void ajukanSimpanan(Simpanan simpanan) throws Exception {
        if (simpanan.getNominal() <= 0) {
            throw new IllegalArgumentException("Nominal simpanan harus lebih dari 0.");
        }

        Anggota anggota = anggotaDAO.getById(simpanan.getIdAnggota());
        if (anggota == null || "Nonaktif".equals(anggota.getStatusAnggota())) {
            throw new IllegalArgumentException("Anggota tidak ditemukan atau nonaktif.");
        }

        simpananDAO.insert(simpanan);
    }

    public void setujuiSimpanan(int idSimpanan, int idAdmin) throws Exception {
        Simpanan simpanan = simpananDAO.getById(idSimpanan);
        if (simpanan == null) {
            throw new IllegalArgumentException("Data simpanan tidak ditemukan.");
        }
        if (!"Pending".equals(simpanan.getStatus())) {
            throw new IllegalArgumentException("Hanya simpanan dengan status Pending yang dapat disetujui.");
        }

        simpananDAO.approve(idSimpanan, idAdmin);

        Anggota anggota = anggotaDAO.getById(simpanan.getIdAnggota());
        double saldoBaru = anggota.getSaldoSimpanan() + simpanan.getNominal();
        anggotaDAO.updateSaldo(simpanan.getIdAnggota(), saldoBaru);
    }

    public void tolakSimpanan(int idSimpanan, int idAdmin, String catatan) throws Exception {
        Simpanan simpanan = simpananDAO.getById(idSimpanan);
        if (simpanan == null) {
            throw new IllegalArgumentException("Data simpanan tidak ditemukan.");
        }
        if (!"Pending".equals(simpanan.getStatus())) {
            throw new IllegalArgumentException("Hanya simpanan dengan status Pending yang dapat ditolak.");
        }

        simpananDAO.reject(idSimpanan, idAdmin, catatan != null ? catatan : "");
    }

    public void ajukanPinjaman(Pinjaman pinjaman) throws Exception {
        if (pinjaman.getNominal() <= 0) {
            throw new IllegalArgumentException("Nominal pinjaman harus lebih dari 0.");
        }

        Anggota anggota = anggotaDAO.getById(pinjaman.getIdAnggota());
        if (anggota == null || "Nonaktif".equals(anggota.getStatusAnggota())) {
            throw new IllegalArgumentException("Anggota tidak ditemukan atau nonaktif.");
        }

        pinjamanDAO.insert(pinjaman);
    }

    public void setujuiPinjaman(int idPinjaman, int idAdmin) throws Exception {
        Pinjaman pinjaman = pinjamanDAO.getById(idPinjaman);
        if (pinjaman == null) {
            throw new IllegalArgumentException("Data pinjaman tidak ditemukan.");
        }
        if (!"Pending".equals(pinjaman.getStatus())) {
            throw new IllegalArgumentException("Hanya pinjaman dengan status Pending yang dapat disetujui.");
        }

        pinjamanDAO.approve(idPinjaman, idAdmin);
    }

    public void tolakPinjaman(int idPinjaman, int idAdmin, String catatan) throws Exception {
        Pinjaman pinjaman = pinjamanDAO.getById(idPinjaman);
        if (pinjaman == null) {
            throw new IllegalArgumentException("Data pinjaman tidak ditemukan.");
        }
        if (!"Pending".equals(pinjaman.getStatus())) {
            throw new IllegalArgumentException("Hanya pinjaman dengan status Pending yang dapat ditolak.");
        }

        pinjamanDAO.reject(idPinjaman, idAdmin, catatan != null ? catatan : "");
    }

    public void lunasiPinjaman(int idPinjaman, int idAdmin) throws Exception {
        Pinjaman pinjaman = pinjamanDAO.getById(idPinjaman);
        if (pinjaman == null) {
            throw new IllegalArgumentException("Data pinjaman tidak ditemukan.");
        }
        if (!"Disetujui".equals(pinjaman.getStatus())) {
            throw new IllegalArgumentException("Hanya pinjaman dengan status Disetujui yang dapat dilunasi.");
        }

        pinjamanDAO.markLunas(idPinjaman, idAdmin);
    }

    public List<Simpanan> getSimpananPending() throws SQLException {
        return simpananDAO.getByStatus("Pending");
    }

    public List<Simpanan> getAllSimpanan() throws SQLException {
        return simpananDAO.getAll();
    }

    public List<Simpanan> getSimpananByAnggota(int idAnggota) throws SQLException {
        return simpananDAO.getByAnggotaId(idAnggota);
    }

    public List<Pinjaman> getPinjamanPending() throws SQLException {
        return pinjamanDAO.getByStatus("Pending");
    }

    public List<Pinjaman> getAllPinjaman() throws SQLException {
        return pinjamanDAO.getAll();
    }

    public List<Pinjaman> getPinjamanByAnggota(int idAnggota) throws SQLException {
        return pinjamanDAO.getByAnggotaId(idAnggota);
    }
}
