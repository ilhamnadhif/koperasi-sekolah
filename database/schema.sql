-- ============================================================
-- SISTEM INFORMASI KOPERASI SEKOLAH
-- Database Schema + Seed Data
-- Versi 1.4 Final
-- ============================================================

CREATE DATABASE IF NOT EXISTS koperasi_sekolah;
USE koperasi_sekolah;

-- ============================================================
-- 1. Tabel users
-- ============================================================
CREATE TABLE users (
    id_user INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL COMMENT 'Admin, Kasir, Anggota, Supplier',
    status_user VARCHAR(20) NOT NULL DEFAULT 'Aktif' COMMENT 'Aktif, Nonaktif'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 2. Tabel barang
-- ============================================================
CREATE TABLE barang (
    id_barang INT AUTO_INCREMENT PRIMARY KEY,
    kode_barang VARCHAR(30) NOT NULL UNIQUE,
    nama_barang VARCHAR(100) NOT NULL,
    harga_beli DOUBLE NOT NULL DEFAULT 0,
    harga_jual DOUBLE NOT NULL DEFAULT 0,
    stok INT NOT NULL DEFAULT 0,
    stok_minimum INT NOT NULL DEFAULT 5,
    satuan VARCHAR(30) NOT NULL DEFAULT 'pcs',
    status_barang VARCHAR(20) NOT NULL DEFAULT 'Aktif' COMMENT 'Aktif, Nonaktif',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 3. Tabel anggota
-- ============================================================
CREATE TABLE anggota (
    id_anggota INT AUTO_INCREMENT PRIMARY KEY,
    id_user INT NOT NULL,
    nis_nisn VARCHAR(30) NOT NULL UNIQUE,
    nama_anggota VARCHAR(100) NOT NULL,
    kelas VARCHAR(30) NOT NULL,
    no_hp VARCHAR(30),
    alamat TEXT,
    saldo_simpanan DOUBLE NOT NULL DEFAULT 0,
    status_anggota VARCHAR(20) NOT NULL DEFAULT 'Aktif' COMMENT 'Aktif, Nonaktif',
    FOREIGN KEY (id_user) REFERENCES users(id_user) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 4. Tabel supplier
-- ============================================================
CREATE TABLE supplier (
    id_supplier INT AUTO_INCREMENT PRIMARY KEY,
    id_user INT NOT NULL,
    nama_supplier VARCHAR(100) NOT NULL,
    no_hp VARCHAR(30),
    alamat TEXT,
    status_supplier VARCHAR(20) NOT NULL DEFAULT 'Aktif' COMMENT 'Aktif, Nonaktif',
    FOREIGN KEY (id_user) REFERENCES users(id_user) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 5. Tabel penjualan
-- ============================================================
CREATE TABLE penjualan (
    id_penjualan INT AUTO_INCREMENT PRIMARY KEY,
    tanggal DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    id_user INT NOT NULL COMMENT 'User yang melakukan transaksi',
    id_anggota INT NULL COMMENT 'NULL jika pembeli umum',
    nama_pembeli VARCHAR(100) NOT NULL DEFAULT 'Umum',
    total DOUBLE NOT NULL DEFAULT 0,
    FOREIGN KEY (id_user) REFERENCES users(id_user),
    FOREIGN KEY (id_anggota) REFERENCES anggota(id_anggota)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 6. Tabel detail_penjualan
-- ============================================================
CREATE TABLE detail_penjualan (
    id_detail_penjualan INT AUTO_INCREMENT PRIMARY KEY,
    id_penjualan INT NOT NULL,
    id_barang INT NOT NULL,
    qty INT NOT NULL,
    harga_jual DOUBLE NOT NULL COMMENT 'Harga jual saat transaksi',
    subtotal DOUBLE NOT NULL,
    FOREIGN KEY (id_penjualan) REFERENCES penjualan(id_penjualan) ON DELETE CASCADE,
    FOREIGN KEY (id_barang) REFERENCES barang(id_barang)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 7. Tabel pembelian
-- ============================================================
CREATE TABLE pembelian (
    id_pembelian INT AUTO_INCREMENT PRIMARY KEY,
    tanggal DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    id_user INT NOT NULL COMMENT 'Admin atau Supplier yang input',
    id_supplier INT NOT NULL,
    total DOUBLE NOT NULL DEFAULT 0,
    FOREIGN KEY (id_user) REFERENCES users(id_user),
    FOREIGN KEY (id_supplier) REFERENCES supplier(id_supplier)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 8. Tabel detail_pembelian
-- ============================================================
CREATE TABLE detail_pembelian (
    id_detail_pembelian INT AUTO_INCREMENT PRIMARY KEY,
    id_pembelian INT NOT NULL,
    id_barang INT NOT NULL,
    qty INT NOT NULL,
    harga_beli DOUBLE NOT NULL COMMENT 'Harga beli saat transaksi',
    subtotal DOUBLE NOT NULL,
    FOREIGN KEY (id_pembelian) REFERENCES pembelian(id_pembelian) ON DELETE CASCADE,
    FOREIGN KEY (id_barang) REFERENCES barang(id_barang)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 9. Tabel simpanan
-- ============================================================
CREATE TABLE simpanan (
    id_simpanan INT AUTO_INCREMENT PRIMARY KEY,
    id_anggota INT NOT NULL,
    tanggal_pengajuan DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    nominal DOUBLE NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'Pending' COMMENT 'Pending, Disetujui, Ditolak',
    keterangan TEXT,
    id_admin INT NULL COMMENT 'Admin yang melakukan approval',
    tanggal_approval DATETIME NULL,
    catatan_admin TEXT,
    FOREIGN KEY (id_anggota) REFERENCES anggota(id_anggota),
    FOREIGN KEY (id_admin) REFERENCES users(id_user)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 10. Tabel pinjaman
-- ============================================================
CREATE TABLE pinjaman (
    id_pinjaman INT AUTO_INCREMENT PRIMARY KEY,
    id_anggota INT NOT NULL,
    tanggal_pengajuan DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    nominal DOUBLE NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'Pending' COMMENT 'Pending, Disetujui, Ditolak, Lunas',
    keterangan TEXT,
    id_admin INT NULL COMMENT 'Admin yang melakukan approval',
    tanggal_approval DATETIME NULL,
    catatan_admin TEXT,
    FOREIGN KEY (id_anggota) REFERENCES anggota(id_anggota),
    FOREIGN KEY (id_admin) REFERENCES users(id_user)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- SEED DATA
-- ============================================================

-- Password: admin123  (SHA-256 hash)
INSERT INTO users (username, password, role, status_user) VALUES
('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'Admin', 'Aktif'),
('kasir', 'a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3', 'Kasir', 'Aktif'),
('anggota1', 'a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3', 'Anggota', 'Aktif'),
('supplier1', 'a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3', 'Supplier', 'Aktif');

-- Seed anggota
INSERT INTO anggota (id_user, nis_nisn, nama_anggota, kelas, no_hp, alamat) VALUES
(3, '12345678', 'Ahmad Fauzi', 'XII-RPL', '08123456789', 'Jl. Merdeka No.10');

-- Seed supplier
INSERT INTO supplier (id_user, nama_supplier, no_hp, alamat) VALUES
(4, 'Toko ATK Makmur', '08567890123', 'Jl. Pahlawan No.45');

-- Seed barang
INSERT INTO barang (kode_barang, nama_barang, harga_beli, harga_jual, stok, stok_minimum, satuan) VALUES
('BRG-001', 'Buku Tulis 38 Lembar', 3500, 5000, 100, 10, 'pcs'),
('BRG-002', 'Pensil 2B', 2000, 3000, 150, 10, 'pcs'),
('BRG-003', 'Pulpen Hitam', 2500, 4000, 200, 15, 'pcs'),
('BRG-004', 'Penghapus', 1500, 2500, 80, 10, 'pcs'),
('BRG-005', 'Penggaris 30cm', 3000, 5000, 60, 5, 'pcs');
