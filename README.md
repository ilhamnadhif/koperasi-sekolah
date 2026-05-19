# 📚 README - Sistem Informasi Koperasi Sekolah (Koperasi Sekolah)

> **Panduan lengkap NetBeans** — memahami struktur project Java desktop, arsitektur layered, JDBC, Swing GUI, dan alur aplikasi koperasi dari nol sampai bisa jalan.

---

## DAFTAR ISI

1. [Deskripsi Aplikasi](#1-deskripsi-aplikasi)
2. [Teknologi yang Digunakan](#2-teknologi-yang-digunakan)
3. [Arsitektur Aplikasi](#3-arsitektur-aplikasi)
4. [Struktur Folder & File — Penjelasan Super Lengkap](#4-struktur-folder--file--penjelasan-super-lengkap)
   - [4.1 Folder Root](#41-folder-root)
   - [4.2 `src/koperasi/sekolah/` — Source Code Utama](#42-srckoperasisekolah--source-code-utama)
   - [4.3 `config/` — Konfigurasi Koneksi Database](#43-config--konfigurasi-koneksi-database)
   - [4.4 `model/` — Kelas Data (POJO/DTO)](#44-model--kelas-data-pojodto)
   - [4.5 `dao/` — Data Access Object (Akses Database)](#45-dao--data-access-object-akses-database)
   - [4.6 `service/` — Business Logic Layer](#46-service--business-logic-layer)
   - [4.7 `util/` — Utility / Helper](#47-util--utility--helper)
   - [4.8 `view/` — User Interface (Tampilan)](#48-view--user-interface-tampilan)
   - [4.9 `database/` — Skema Database](#49-database--skema-database)
   - [4.10 `nbproject/` — Konfigurasi NetBeans](#410-nbproject--konfigurasi-netbeans)
   - [4.11 `build/` — Hasil Kompilasi](#411-build--hasil-kompilasi)
   - [4.12 `PRD_*.txt` — Dokumen Spesifikasi](#412-prd_txt--dokumen-spesifikasi)
5. [Cara Menjalankan Aplikasi](#5-cara-menjalankan-aplikasi)
6. [Alur Login dan Role Pengguna](#6-alur-login-dan-role-pengguna)
7. [Konsep Penting untuk Dipelajari](#7-konsep-penting-untuk-dipelajari)
8. [Latihan untuk Mahasiswa](#8-latihan-untuk-mahasiswa)

---

## 1. DESKRIPSI APLIKASI

**Koperasi Sekolah (Sistem Informasi Koperasi Sekolah)** adalah aplikasi **desktop** berbasis Java yang digunakan untuk mengelola operasional koperasi sekolah secara digital. Aplikasi ini menangani:

| Fitur Utama | Deskripsi |
|---|---|
| **Manajemen Barang** | CRUD data barang (alat tulis, buku, dll), tracking stok, stok minimum, stok menipis/habis |
| **Manajemen Anggota** | CRUD data anggota koperasi (siswa), tracking saldo simpanan |
| **Manajemen Supplier** | CRUD data pemasok barang |
| **Manajemen User** | CRUD user sistem beserta role-nya |
| **Transaksi Penjualan** | Point-of-sale ke anggota atau pembeli umum, auto-kurangi stok |
| **Transaksi Pembelian** | Pembelian barang dari supplier, auto-tambah stok |
| **Simpanan** | Anggota mengajukan simpanan, admin menyetujui/menolak, saldo otomatis bertambah saat disetujui |
| **Pinjaman** | Anggota mengajukan pinjaman, admin menyetujui/menolak, bisa ditandai lunas |
| **Laporan** | Laporan penjualan, pembelian, anggota, supplier, stok (dengan filter tanggal & status) |
| **Multi-role** | 4 role: Admin, Kasir, Anggota, Supplier — tiap role punya hak akses berbeda |

Aplikasi ini **bukan aplikasi web**, melainkan aplikasi **desktop** yang berjalan langsung di komputer menggunakan Java Swing.

---

## 2. TEKNOLOGI YANG DIGUNAKAN

| Teknologi | Versi | Fungsi |
|---|---|---|
| **Java** | 25 | Bahasa pemrograman utama |
| **Java Swing** | *(bawaan JDK)* | Framework GUI untuk tampilan desktop (JFrame, JPanel, JTable, JDialog, dll) |
| **JDBC** | *(bawaan JDK)* | API untuk koneksi dan operasi database (Java Database Connectivity) |
| **MySQL** | 8+ | Database server |
| **MySQL Connector/J** | 9.6.0 | Driver JDBC — jembatan antara Java dan MySQL |
| **NetBeans IDE** | 24+ | IDE dengan GUI Builder (drag-and-drop Swing components) |
| **Apache Ant** | *(bawaan NetBeans)* | Build tool — kompilasi, packaging, running |
| **Nimbus LookAndFeel** | *(bawaan JDK)* | Tema tampilan modern untuk Swing |
| **java.security.MessageDigest** | *(bawaan JDK)* | Hashing password dengan SHA-256 |

> **Catatan penting**: Project ini **tidak menggunakan Maven atau Gradle**. Build menggunakan **Apache Ant** bawaan NetBeans. Library MySQL Connector ditambahkan secara manual (bukan dari dependency manager).

---

## 3. ARSITEKTUR APLIKASI

Aplikasi menggunakan pola **Layered Architecture** (arsitektur berlapis), yaitu pemisahan kode berdasarkan tanggung jawab:

```
┌─────────────────────────────────────────────┐
│  VIEW LAYER  (view/)                        │
│  JFrame, JDialog, JPanel — tampilan GUI     │
│  Menggunakan NetBeans GUI Builder           │
│  File .java + .form                         │
├─────────────────────────────────────────────┤
│  SERVICE LAYER  (service/)                  │
│  Business logic, validasi, orkestrasi       │
│  Contoh: cek stok sebelum jual, hitung      │
│  subtotal, auto-update stok                 │
├─────────────────────────────────────────────┤
│  DAO LAYER  (dao/)                          │
│  Data Access Object — semua query SQL       │
│  INSERT, SELECT, UPDATE, DELETE             │
│  Gunakan PreparedStatement (amankan SQLi)  │
├─────────────────────────────────────────────┤
│  MODEL LAYER  (model/)                      │
│  POJO — Plain Old Java Object              │
│  Hanya atribut + getter/setter              │
│  Representasi 1:1 dengan tabel database     │
├─────────────────────────────────────────────┤
│  DATABASE  (MySQL)                          │
│  Tabel: users, barang, anggota, supplier,   │
│  penjualan, pembelian, simpanan, pinjaman   │
└─────────────────────────────────────────────┘
```

**Alur data sederhana:**

```
User klik tombol di form
    → View panggil Service
        → Service validasi & proses bisnis
            → Service panggil DAO
                → DAO kirim SQL ke Database
                → Database kembalikan hasil
            → DAO kembalikan ke Service
        → Service kembalikan ke View
    → View tampilkan hasil ke user
```

---

## 4. STRUKTUR FOLDER & FILE — PENJELASAN SUPER LENGKAP

### 4.1 Folder Root

```
koperasi-sekolah/          ← Folder project (root)
├── README.md              ← File ini — dokumentasi lengkap
├── build.xml              ← Script build Apache Ant
├── manifest.mf            ← Metadata JAR (versi, main-class)
├── database/              ← Skema database
├── src/                   ← Semua source code Java
├── build/                 ← Hasil kompilasi (.class)
├── nbproject/             ← Konfigurasi NetBeans IDE
└── PRD_*.txt              ← Dokumen Product Requirement Document
```

---

#### `build.xml`
File script **Apache Ant**. Fungsinya:
- Menentukan cara meng-compile project (javac)
- Menentukan cara me-running project (java)
- Menentukan cara membuat file JAR (packaging)
- NetBeans otomatis generate file ini saat project dibuat

Analoginya: ini seperti `package.json` scripts di Node.js, atau `Makefile` di C/C++.

Isinya pendek — hanya meng-import `nbproject/build-impl.xml` (file build hasil generate NetBeans yang lebih panjang).

#### `manifest.mf`
File metadata untuk file JAR. Isinya:
```
Manifest-Version: 1.0
X-COMMENT: Main-Class akan ditambahkan otomatis oleh build
```
Menentukan versi manifest dan memberi tahu sistem bahwa `Main-Class` (kelas utama yang dijalankan) akan ditambahkan saat build.

---

### 4.2 `src/koperasi/sekolah/` — Source Code Utama

```
src/koperasi/sekolah/
├── KoperasiSekolah.java    ← Main class (entry point)
├── config/                  ← Konfigurasi (database)
├── dao/                     ← Data Access Object
├── model/                   ← Kelas data / POJO
├── service/                 ← Business logic
├── util/                    ← Utility / helper
└── view/                    ← User interface (Swing)
    ├── LoginForm.java
    ├── dashboard/            ← JFrame dashboard per role
    ├── dialog/               ← JDialog CRUD form
    └── panel/                ← JPanel isi konten
```

---

#### `KoperasiSekolah.java` — Main Class (Entry Point)

```java
package koperasi.sekolah;
// ...
public class KoperasiSekolah {
    public static void main(String[] args) {
        // Set look-and-feel Nimbus (tema modern)
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // Fallback ke default
        }
        // Buka login form
        new LoginForm().setVisible(true);
    }
}
```

**Yang terjadi saat aplikasi dijalankan:**
1. Java mencari method `main()` — ini adalah gerbang masuk (entry point) setiap aplikasi Java
2. `UIManager.setLookAndFeel()` mengubah tema tampilan ke **Nimbus** (lebih modern daripada tema default Metal)
3. `new LoginForm().setVisible(true)` membuat dan menampilkan form login — user akan melihat jendela login pertama kali

> **Konsep**: Setiap aplikasi Java wajib punya SATU method `public static void main(String[] args)`. Java Virtual Machine (JVM) akan mengeksekusi method ini saat aplikasi dijalankan.

---

### 4.3 `config/` — Konfigurasi Koneksi Database

#### `DatabaseConnection.java`

Kelas ini bertanggung jawab penuh untuk koneksi ke database MySQL.

```java
public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/koperasi_sekolah";
    private static final String USER = "root";
    private static final String PASS = "root";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static Connection connection;
```

**Konsep penting yang bisa dipelajari:**

| Konsep | Penjelasan |
|---|---|
| **Singleton Pattern** | Hanya SATU objek `Connection` di seluruh aplikasi (hemat resource) |
| **JDBC URL Format** | `jdbc:mysql://[host]:[port]/[nama_database]` |
| **Driver JDBC** | `com.mysql.cj.jdbc.Driver` — class dari library MySQL Connector yang menerjemahkan perintah Java ke protokol MySQL |
| **`static` block** | `Class.forName(DRIVER)` dipanggil sekali saat class pertama kali dimuat — mendaftarkan driver MySQL ke JDBC DriverManager |
| **`Connection`** | Interface dari `java.sql` — merepresentasikan satu koneksi ke database |

**Cara kerja method `getConnection()`:**
```
Pertama dipanggil → koneksi null → buat koneksi baru → simpan → return
Kedua dipanggil   → koneksi sudah ada → langsung return (tidak buat baru)
```

**Catatan keamanan**: Dalam aplikasi production, URL/username/password sebaiknya disimpan di file konfigurasi terpisah (`.properties` file atau environment variable), tidak di-hardcode di source code.

---

### 4.4 `model/` — Kelas Data (POJO/DTO)

Model adalah representasi data dalam bentuk objek Java. Setiap class model **1:1 dengan tabel di database**. Semua field dienkapsulasi (private) dan diakses lewat getter/setter.

#### `User.java`
```java
public class User {
    private int idUser;
    private String username;
    private String password;
    private String role;        // Admin, Kasir, Anggota, Supplier
    private String statusUser;  // Aktif, Nonaktif
    // getter & setter ...
}
```
**Terkait tabel**: `users(id_user, username, password, role, status_user)`

#### `Anggota.java`
```java
public class Anggota {
    private int idAnggota;
    private int idUser;         // Foreign key ke users
    private String nisNisn;
    private String namaAnggota;
    private String kelas;
    private String noHp;
    private String alamat;
    private double saldoSimpanan;
    private String statusAnggota;
    // Tambahan untuk keperluan JOIN
    private String username;    // dari table users (JOIN)
    // getter & setter ...
}
```
**Terkait tabel**: `anggota(id_anggota, id_user, nis_nisn, nama_anggota, kelas, no_hp, alamat, saldo_simpanan, status_anggota)`

#### `Barang.java`
```java
public class Barang {
    private int idBarang;
    private String kodeBarang;
    private String namaBarang;
    private double hargaBeli;
    private double hargaJual;
    private int stok;
    private int stokMinimum;
    private String satuan;        // pcs, pack, box, dll
    private String statusBarang;  // Aman, Menipis, Habis
    private String createdAt;
    private String updatedAt;
    // getter & setter ...
}
```
**Terkait tabel**: `barang(id_barang, kode_barang, nama_barang, harga_beli, harga_jual, stok, stok_minimum, satuan, status_barang, created_at, updated_at)`

#### `SupplierModel.java`
**Terkait tabel**: `supplier(id_supplier, id_user, nama_supplier, no_hp, alamat, status_supplier)`

#### `Penjualan.java`
```java
public class Penjualan {
    private int idPenjualan;
    private String tanggal;
    private int idUser;
    private int idAnggota;       // nullable (pembeli umum = null)
    private String namaPembeli;  // untuk pembeli umum
    private double total;
    // Tambahan JOIN
    private String username;
    private String namaAnggota;
    // Detail transaksi (1 penjualan → banyak detail)
    private List<DetailPenjualan> detailList;
    // getter & setter ...
}
```
**Hubungan relasi**: 1 Penjualan → N DetailPenjualan (One-to-Many). Detail disimpan di `List<DetailPenjualan>`.

#### `DetailPenjualan.java`
**Terkait tabel**: `detail_penjualan(id_detail_penjualan, id_penjualan, id_barang, qty, harga_jual, subtotal)`

#### `Pembelian.java`
**Terkait tabel**: `pembelian(id_pembelian, tanggal, id_user, id_supplier, total)`

#### `DetailPembelian.java`
**Terkait tabel**: `detail_pembelian(id_detail_pembelian, id_pembelian, id_barang, qty, harga_beli, subtotal)`

#### `Simpanan.java`
**Terkait tabel**: `simpanan(id_simpanan, id_anggota, tanggal_pengajuan, nominal, status, keterangan, id_admin, tanggal_approval, catatan_admin)`

Status simpanan: `Pending` → `Disetujui` / `Ditolak`

#### `Pinjaman.java`
**Terkait tabel**: `pinjaman(id_pinjaman, id_anggota, tanggal_pengajuan, nominal, status, keterangan, id_admin, tanggal_approval, catatan_admin)`

Status pinjaman: `Pending` → `Disetujui` / `Ditolak` → `Lunas`

> **Konsep OOP**: Ini adalah contoh **Encapsulation** — atribut dibuat `private`, diakses lewat method `getXxx()` / `setXxx()`. Ini melindungi data dari akses langsung yang tidak terkontrol.

---

### 4.5 `dao/` — Data Access Object (Akses Database)

DAO adalah layer yang bertanggung jawab **khusus untuk komunikasi dengan database**. Semua query SQL (INSERT, SELECT, UPDATE, DELETE) ada di sini. Tidak ada business logic di layer ini.

Pola umum setiap method DAO:
```java
public List<Barang> getAll() {
    List<Barang> list = new ArrayList<>();
    String sql = "SELECT * FROM barang";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            Barang b = new Barang();
            b.setIdBarang(rs.getInt("id_barang"));
            b.setNamaBarang(rs.getString("nama_barang"));
            // ... set field lain
            list.add(b);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return list;
}
```

#### Daftar DAO dan Fungsinya:

| File | Tanggung Jawab |
|---|---|
| **`UserDAO.java`** | `login(username, password)` → cek kredensial; CRUD user; cek username exist; reset password; getAll/search/getById |
| **`AnggotaDAO.java`** | CRUD anggota; getAllActive; search; cek NIS exist; updateStatus; updateSaldo; getByUserId |
| **`BarangDAO.java`** | CRUD barang; getAllActive; cek kode exist; updateStok (+/-); updateHargaBeli; getStokMenipis (stok ≤ stok_minimum); getStokHabis (stok = 0); isUsedInTransaction (cek apakah barang pernah dipakai di transaksi) |
| **`SupplierDAO.java`** | CRUD supplier; getAllActive; search; getByUserId |
| **`PenjualanDAO.java`** | insertPenjualan (header) + insertDetail (items); getAll; searchByDate (filter tanggal); getDetailsByPenjualanId (ambil item-item dari satu transaksi) |
| **`PembelianDAO.java`** | insertPembelian + insertDetail; getAll; getBySupplierId; searchByDate; getDetailsByPembelianId |
| **`SimpananDAO.java`** | insert (pengajuan); approve (update status + update saldo anggota); reject; getByStatus (filter Pending/Disetujui/Ditolak); getAll; getByAnggotaId (riwayat simpanan per anggota); getById |
| **`PinjamanDAO.java`** | insert; approve; reject; markLunas; getByStatus; getAll; getByAnggotaId; getById |

**Konsep penting di DAO:**

| Konsep | Penjelasan |
|---|---|
| **`PreparedStatement`** | Query dengan parameter `?` — mencegah SQL Injection (user tidak bisa menyisipkan perintah SQL berbahaya lewat input) |
| **`ResultSet`** | Hasil query SELECT — cursor yang bisa digerakkan (`rs.next()`) untuk membaca tiap baris hasil |
| **`try-with-resources`** | Syntax `try (Resource r = ...) { }` — otomatis menutup Connection, PreparedStatement, dan ResultSet setelah selesai (tidak perlu explicit `.close()`) |
| **Mapping** | Mengubah `ResultSet` → objek Model (disebut Object-Relational Mapping manual, tanpa ORM seperti Hibernate) |

---

### 4.6 `service/` — Business Logic Layer

Service adalah layer yang berisi **logika bisnis**. Service memanggil DAO, melakukan validasi, perhitungan, dan mengorkestrasi operasi yang melibatkan beberapa DAO.

#### `AuthService.java`
```java
public User login(String username, String password, String role) {
    // 1. Hash password dengan SHA-256
    String hashedPassword = PasswordUtil.hash(password);
    // 2. Panggil DAO untuk cek kredensial
    User user = userDAO.login(username, hashedPassword, role);
    // 3. Kalau null → login gagal
    return user;
}
```

Method `resetPassword(int userId)` juga ada di sini — mereset password ke default `123` yang sudah di-hash.

#### `PenjualanService.java`

Logika penjualan (yang paling kompleks):
```
1. Validasi stok → apakah stok cukup untuk semua item?
2. Hitung subtotal = qty × hargaJual untuk tiap item
3. Hitung total = jumlah semua subtotal
4. Insert header penjualan ke tabel penjualan
5. Insert detail penjualan ke tabel detail_penjualan
6. Kurangi stok barang (auto-update stok di tabel barang)
```
Service ini menggunakan **transaksi database** (setAutoCommit(false)) sehingga jika ada error di tengah proses, semua perubahan dibatalkan (rollback).

#### `PembelianService.java`

Logika pembelian dari supplier:
```
1. Validasi qty > 0 dan harga beli > 0
2. Hitung subtotal dan total
3. Insert header pembelian
4. Insert detail pembelian
5. Tambah stok barang (auto-update)
6. Update harga beli barang (jika ada perubahan)
```
Juga menggunakan transaksi database.

#### `SimpanPinjamService.java`

Mengelola simpanan dan pinjaman:
- **Simpanan**: ajukan (insert dengan status Pending) → approve (update status + tambah saldo anggota) / reject
- **Pinjaman**: ajukan → approve / reject → tandai lunas (markLunas)

**Validasi nama method**: method `ajukanSimpanan()` dan `ajukanPinjaman()` hanya untuk role **Anggota**. Method `approveSimpanan()`, `rejectSimpanan()`, dll hanya untuk role **Admin**.

---

### 4.7 `util/` — Utility / Helper

#### `PasswordUtil.java`

Fungsi tunggal: meng-hash password menggunakan algoritma **SHA-256**.

```java
public static String hash(String password) {
    MessageDigest md = MessageDigest.getInstance("SHA-256");
    byte[] hash = md.digest(password.getBytes());
    // Konversi byte[] ke hex string
    StringBuilder hexString = new StringBuilder();
    for (byte b : hash) {
        hexString.append(String.format("%02x", b));
    }
    return hexString.toString();
}
```

**Mengapa password di-hash?** Karena password tidak boleh disimpan sebagai teks biasa di database. Jika database bocor, password asli tetap aman. SHA-256 menghasilkan string 64 karakter hex yang tidak bisa dikembalikan ke teks asli (one-way function).

#### `TableUtil.java`

Helper untuk operasi JTable yang sering digunakan:
- Membuat `DefaultTableModel` yang **read-only** (cell tidak bisa diedit user)
- Membersihkan semua baris di tabel (`clearTable()`)
- Mengambil ID dari baris yang dipilih user (`getSelectedId()`)

---

### 4.8 `view/` — User Interface (Tampilan)

Semua UI dibuat dengan **Java Swing** menggunakan **NetBeans GUI Builder** (drag-and-drop editor). Setiap file `.java` punya pasangan file `.form` (file XML yang menyimpan layout GUI).

#### `LoginForm.java` — Form Login

JFrame awal yang muncul saat aplikasi dijalankan.

Komponen:
- JTextField: input username
- JPasswordField: input password
- JComboBox: pilih role (Admin, Kasir, Anggota, Supplier)

Alur login:
```
User isi username, password, pilih role → klik Login
    → AuthService.login(username, password, role)
        → Password di-hash
        → UserDAO.login(...) cek ke database
        → Cocok? Return object User
    → Dashboard muncul sesuai role
    → LoginForm ditutup
```

**Routing berdasarkan role:**
- `role.equals("Admin")` → buka `AdminDashboardForm`
- `role.equals("Kasir")` → buka `KasirDashboardForm`
- `role.equals("Anggota")` → buka `AnggotaDashboardForm`
- `role.equals("Supplier")` → buka `SupplierDashboardForm`

#### Dashboard (4 file)

| File | Role | Fitur yang Tersedia |
|---|---|---|
| **`AdminDashboardForm.java`** | Admin | SEMUA fitur: Master Data (Barang, Anggota, Supplier, User), Transaksi (Penjualan, Pembelian), Simpan Pinjam (Approval Simpanan, Approval Pinjaman, Riwayat Simpanan, Riwayat Pinjaman), Laporan (Penjualan, Pembelian, Anggota, Supplier, Stok) |
| **`KasirDashboardForm.java`** | Kasir | Terbatas: Tambah Anggota (via dialog), Penjualan (via panel) |
| **`AnggotaDashboardForm.java`** | Anggota | Menampilkan saldo di header; Pembelian Barang, Ajukan Simpanan, Ajukan Pinjaman, Status Simpanan, Status Pinjaman |
| **`SupplierDashboardForm.java`** | Supplier | Input Pembelian Barang, Riwayat Pembelian (milik supplier tersebut) |

**Pola dashboard:**
```
┌──────────────────────────────┐
│  Header: judul + info user   │
├────────┬─────────────────────┤
│Sidebar │ Content Panel       │
│(menu)  │ (JPanel berganti)   │
│        │                     │
│Btn 1   │  isi konten         │
│Btn 2   │                     │
│Btn 3   │                     │
│Logout  │                     │
└────────┴─────────────────────┘
```

Sidebar berisi tombol-tombol menu. Content panel adalah satu JPanel besar yang isinya diganti-ganti menggunakan `CardLayout` atau `removeAll()` + `add()` + `revalidate()` + `repaint()` ketika user klik menu.

#### Dialog (4 file) — JDialog CRUD Form

Dialog adalah jendela **modal** (user harus menutup dialog dulu sebelum bisa berinteraksi dengan jendela utama).

| File | Fungsi |
|---|---|
| **`AnggotaDialog.java`** | Form tambah/edit anggota. Input: NIS, Nama, Kelas, No HP, Alamat. Untuk anggota baru, otomatis membuat user account (username=NIS, password=123). |
| **`BarangDialog.java`** | Form tambah/edit barang. Input: Kode, Nama, Harga Beli, Harga Jual, Stok, Stok Minimum, Satuan. |
| **`SupplierDialog.java`** | Form tambah/edit supplier. Input: Nama, No HP, Alamat. Otomatis membuat user account untuk supplier baru. |
| **`UserDialog.java`** | Form tambah/edit user. Input: Username, Password, Role, Status. Untuk edit, password field opsional. |

Dialog dipanggil dari Panel dengan parameter `parent` (JFrame) dan `title`. Dialog menggunakan `setModal(true)` sehingga memblokir jendela utama saat terbuka.

#### Panel (20 file) — JPanel Content

Panel adalah JPanel yang menjadi konten utama di dashboard. Inilah daftar lengkap panel:

**Panel Dashboard:**

| File | Fungsi |
|---|---|
| **`DashboardHomePanel.java`** | Halaman utama/welcome. Menampilkan judul aplikasi dan informasi umum. |

**Panel Master Data (CRUD Table + Search + Delete):**

| File | Fungsi |
|---|---|
| **`BarangPanel.java`** | Tabel daftar barang + search + tombol Tambah/Edit (via BarangDialog) + tombol Hapus. Menampilkan status stok (Aman/Menipis/Habis). |
| **`AnggotaPanel.java`** | Tabel daftar anggota + search + CRUD. Admin bisa full CRUD, Kasir hanya bisa tambah. Menampilkan saldo simpanan. |
| **`SupplierPanel.java`** | Tabel daftar supplier + search + CRUD via SupplierDialog. |
| **`UserPanel.java`** | Tabel daftar user + search + Tambah/Edit (via UserDialog) + Reset Password. Menampilkan role dan status user. |

**Panel Transaksi:**

| File | Fungsi |
|---|---|
| **`PenjualanPanel.java`** | **Point-of-Sale panel**. Layout: atas = pilih anggota (combo box) atau pembeli umum (text field); bawah kiri = pilih barang + qty + tombol Tambah; bawah kanan = tabel keranjang (cart) + total + tombol Simpan. Saat Simpan diklik, validasi stok, insert ke database, kurangi stok. |
| **`PembelianPanel.java`** | **Purchase panel**. Layout: pilih supplier (combo box); pilih barang + qty + harga beli + tombol Tambah; tabel keranjang + total + tombol Simpan. Saat Simpan, insert ke database, tambah stok, update harga beli. |

**Panel Simpan Pinjam (untuk Anggota):**

| File | Fungsi |
|---|---|
| **`AjukanSimpananPanel.java`** | Form pengajuan simpanan. Input: nominal + keterangan. Validasi: nominal > 0. Setelah submit, simpanan berstatus "Pending" menunggu approval admin. |
| **`AjukanPinjamanPanel.java`** | Form pengajuan pinjaman. Input: nominal + keterangan. Status "Pending". |

**Panel Simpan Pinjam (untuk Admin):**

| File | Fungsi |
|---|---|
| **`ApprovalSimpananPanel.java`** | Tabel daftar simpanan **Pending**. Admin bisa: Setujui (update status → Disetujui, tambah saldo anggota) atau Tolak (update status → Ditolak, beri catatan). |
| **`ApprovalPinjamanPanel.java`** | Tabel daftar pinjaman **Pending**. Admin bisa: Setujui, Tolak, atau Tandai Lunas (untuk pinjaman yang sudah Disetujui). |

**Panel Riwayat:**

| File | Fungsi |
|---|---|
| **`RiwayatSimpananPanel.java`** | Tabel read-only semua riwayat simpanan. Admin lihat semua, Anggota lihat punya sendiri. |
| **`RiwayatPinjamanPanel.java`** | Tabel read-only semua riwayat pinjaman. |
| **`RiwayatPembelianPanel.java`** | Tabel read-only riwayat pembelian. Supplier hanya lihat milik sendiri. |

**Panel Laporan:**

| File | Fungsi |
|---|---|
| **`LaporanPenjualanPanel.java`** | Tabel laporan penjualan dengan filter tanggal (dari - sampai). Menampilkan total penjualan per periode. |
| **`LaporanPembelianPanel.java`** | Tabel laporan pembelian dengan filter tanggal. |
| **`LaporanAnggotaPanel.java`** | Tabel laporan anggota dengan search. |
| **`LaporanSupplierPanel.java`** | Tabel laporan supplier dengan search. |
| **`LaporanStokPanel.java`** | Tabel laporan stok barang dengan search + filter status (Semua / Stok Menipis / Stok Habis). Menampilkan status Aman/Menipis/Habis. |

---

### 4.9 `database/` — Skema Database

#### `schema.sql`

File ini berisi script SQL lengkap untuk:
1. **Membuat database**: `CREATE DATABASE koperasi_sekolah`
2. **Membuat 10 tabel** dengan constraint PRIMARY KEY, FOREIGN KEY, AUTO_INCREMENT
3. **Seed data**: data awal untuk testing (user admin, kasir, anggota, supplier, dan 5 barang)

**Cara menggunakan:**
```bash
# Di terminal / command prompt
mysql -u root -p < database/schema.sql
```
Atau copy-paste isi file ke phpMyAdmin / MySQL Workbench.

**Struktur 10 tabel:**

```
┌──────────┐     ┌───────────────┐     ┌───────────────────┐
│  users   │────▶│    anggota    │────▶│     simpanan       │
└──────────┘     └───────────────┘     └───────────────────┘
     │                                      │
     │           ┌───────────────┐          │
     ├──────────▶│   supplier    │     ┌───────────────────┐
     │           └───────────────┘     │     pinjaman       │
     │                                 └───────────────────┘
     │           ┌───────────────┐
     ├──────────▶│   penjualan   │────▶ detail_penjualan
     │           └───────────────┘
     │           ┌───────────────┐
     ├──────────▶│   pembelian   │────▶ detail_pembelian
     │           └───────────────┘
     │
     ▼
┌──────────┐
│  barang  │◀──── detail_penjualan (id_barang)
└──────────┘◀──── detail_pembelian (id_barang)
```

**Tipe relasi:**
- `users` → `anggota`: One-to-One (1 user = 1 anggota, tapi tidak semua user adalah anggota)
- `users` → `supplier`: One-to-One
- `users` → `penjualan`: One-to-Many (1 user bisa melakukan banyak penjualan)
- `users` → `pembelian`: One-to-Many
- `users` → `simpanan` (sebagai admin): One-to-Many
- `users` → `pinjaman` (sebagai admin): One-to-Many
- `anggota` → `simpanan`: One-to-Many (1 anggota bisa mengajukan banyak simpanan)
- `anggota` → `pinjaman`: One-to-Many
- `supplier` → `pembelian`: One-to-Many
- `penjualan` → `detail_penjualan`: One-to-Many
- `pembelian` → `detail_pembelian`: One-to-Many
- `barang` → `detail_penjualan`: One-to-Many
- `barang` → `detail_pembelian`: One-to-Many

> **Konsep Database**: FOREIGN KEY memastikan integritas data. Contoh: tidak bisa insert detail_penjualan dengan `id_barang` yang tidak ada di tabel barang.

---

### 4.10 `nbproject/` — Konfigurasi NetBeans

Folder ini dibuat dan dikelola oleh NetBeans IDE. **Jangan diedit manual** kecuali tahu apa yang dilakukan.

```
nbproject/
├── build-impl.xml        ← Script build detail (auto-generated, 1771 baris)
├── genfiles.properties   ← Metadata NetBeans
├── project.xml           ← Definisi project (tipe project, classpath)
├── project.properties    ← Konfigurasi project (main class, JDK version, library path)
└── private/
    └── private.properties  ← Konfigurasi lokal (tidak di-share ke Git)
```

#### `project.xml`
```xml
<type>org.netbeans.modules.java.j2seproject</type>
<configuration>
    <data xmlns="http://www.netbeans.org/ns/j2se-project/3">
        <name>koperasi-sekolah</name>
        ...
    </data>
</configuration>
```
Menandakan ini project **Java SE** (bukan Java Web, bukan Maven, bukan Gradle).

#### `project.properties`
Properti penting:
```properties
main.class=koperasi.sekolah.KoperasiSekolah       # Class yang punya method main()
javac.source=25                                    # Versi Java source
javac.target=25                                    # Versi Java compiled bytecode
file.reference.mysql-connector-j-9.6.0.jar=...     # Path ke library MySQL Connector
source.encoding=UTF-8                              # Encoding file
```

> **Konsep**: `javac.source` = versi syntax Java yang digunakan di source code. `javac.target` = versi bytecode yang dihasilkan. Biasanya disamakan.

---

### 4.11 `build/` — Hasil Kompilasi

```
build/
├── built-jar.properties    ← Metadata JAR terakhir
├── classes/                 ← Hasil kompilasi (.class files)
│   └── koperasi/sekolah/    ← Struktur package mengikuti struktur folder src/
│       ├── KoperasiSekolah.class
│       ├── config/DatabaseConnection.class
│       ├── dao/...
│       ├── model/...
│       ├── service/...
│       ├── util/...
│       └── view/...
│           ├── LoginForm.class + LoginForm.form
│           ├── dashboard/...
│           ├── dialog/...
│           └── panel/...
├── empty/                   ← Folder kosong (NetBeans internal use)
└── generated-sources/       ← Generated code (misalnya dari annotation processor)
```

Setiap file `.java` dikompilasi menjadi file `.class` (Java bytecode). File `.form` (XML layout dari GUI Builder) juga disalin ke folder build karena dibutuhkan saat runtime oleh NetBeans GUI Builder.

> **Konsep**: Source code (`.java`) dibaca manusia. Bytecode (`.class`) dibaca JVM. Saat kamu Run project di NetBeans, NetBeans menjalankan `javac` untuk compile `.java` → `.class`, lalu `java` untuk menjalankan `.class`.

---

### 4.12 `PRD_*.txt` — Dokumen Spesifikasi

`PRD_Sistem_Informasi_Koperasi_Sekolah_v1.4_Final.txt` adalah **Product Requirement Document** — dokumen spesifikasi lengkap aplikasi. Berisi:
- Latar belakang dan tujuan aplikasi
- Fitur-fitur yang harus ada
- Alur bisnis (flowchart)
- Spesifikasi teknis
- Desain database

Dokumen ini adalah panduan untuk developer (sebelum coding dimulai).

---

## 5. CARA MENJALANKAN APLIKASI

### Prasyarat

1. **Java JDK 25** terinstall ([download](https://jdk.java.net/25/))
2. **MySQL Server** berjalan di `localhost:3306` ([download](https://dev.mysql.com/downloads/mysql/))
3. **NetBeans IDE 24+** ([download](https://netbeans.apache.org/))
4. **MySQL Connector/J 9.6.0** ([download](https://dev.mysql.com/downloads/connector/j/))

### Langkah-langkah

#### 1. Setup Database
```bash
# Buka terminal, masuk ke folder project
cd /Users/ilham/NetBeansProjects/koperasi-sekolah

# Jalankan script SQL untuk membuat database dan tabel
mysql -u root -p < database/schema.sql
# Password: root (atau sesuaikan dengan password MySQL kamu)
```

#### 2. Konfigurasi Koneksi Database
Buka file `src/koperasi/sekolah/config/DatabaseConnection.java`.

Sesuaikan jika berbeda:
```java
private static final String URL  = "jdbc:mysql://localhost:3306/koperasi_sekolah";
private static final String USER = "root";        // ganti jika username MySQL berbeda
private static final String PASS = "root";        // ganti jika password MySQL berbeda
```

#### 3. Tambahkan Library MySQL Connector
Di NetBeans:
1. Klik kanan project → **Properties**
2. Pilih **Libraries** → **Add JAR/Folder**
3. Cari file `mysql-connector-j-9.6.0.jar`
4. Klik **OK**

#### 4. Jalankan Aplikasi
- Tekan **F6** (Run) di NetBeans, atau
- Klik kanan project → **Run**

#### 5. Login
Setelah aplikasi terbuka, login dengan salah satu akun seed:

| Username | Password | Role | Hak Akses |
|---|---|---|---|
| `admin` | `admin123` | Admin | Semua fitur |
| `kasir` | `123` | Kasir | Tambah Anggota, Penjualan |
| `anggota1` | `123` | Anggota | Pembelian, Ajukan Simpanan/Pinjaman, Status |
| `supplier1` | `123` | Supplier | Input Pembelian, Riwayat Pembelian |

---

## 6. ALUR LOGIN DAN ROLE PENGGUNA

```
┌─────────────────────────────────────────────────┐
│                  LOGIN FORM                      │
│         Username / Password / Role              │
└──────────────┬──────────────────────────────────┘
               │
     ┌─────────┼──────────┬───────────┐
     ▼         ▼          ▼           ▼
┌─────────┐┌────────┐┌─────────┐┌────────────┐
│ Admin   ││ Kasir  ││ Anggota ││ Supplier   │
├─────────┤├────────┤├─────────┤├────────────┤
│• Barang ││• Anggota││• Pembeli││• Input     │
│• Anggota││ (Tambah)│  an     ││  Pembelian │
│• Supplier│• Penjual││• Simpan ││• Riwayat   │
│• User   ││  an    ││• Pinjam ││  Pembelian │
│• Penjual││        ││• Status ││  (sendiri) │
│  an     ││        ││  Simpan ││            │
│• Pembeli││        ││• Status ││            │
│  an     ││        ││  Pinjam ││            │
│• Approve││        ││• Saldo  ││            │
│  Simpan ││        ││         ││            │
│  Pinjam ││        ││         ││            │
│• Laporan││        ││         ││            │
└─────────┘└────────┘└─────────┘└────────────┘
```

---

## 7. KONSEP PENTING UNTUK DIPELAJARI

Sebagai mahasiswa yang baru belajar NetBeans dan Java, berikut konsep-konsep kunci yang bisa dipelajari dari project ini:

### A. Konsep Java Dasar
| Konsep | Lokasi Contoh | Penjelasan |
|---|---|---|
| **Class & Object** | Semua file `.java` | Class = blueprint. Object = instance (`new NamaClass()`) |
| **Encapsulation** | `model/*.java` | Atribut private + getter/setter publik |
| **Inheritance** | `view/panel/*.java` extends `JPanel` | JPanel adalah parent class |
| **Interface** | `dao/*.java` menggunakan `Connection`, `PreparedStatement`, `ResultSet` | Interface dari `java.sql` package |
| **Package** | `package koperasi.sekolah.dao;` di setiap file | Mengelompokkan class berdasarkan fungsi |
| **import** | `import javax.swing.*;` | Mengimpor class dari package lain |
| **static** | `DatabaseConnection.getConnection()` | Method static = bisa dipanggil tanpa object |
| **final** | `private static final String URL = ...` | Variabel konstan, tidak bisa diubah |

### B. Konsep JDBC & Database
| Konsep | Penjelasan |
|---|---|
| **JDBC Driver** | Jembatan antara Java dan database. Tanpa driver, Java tidak bisa "bicara" dengan MySQL |
| **Connection** | Satu koneksi ke database. Dibuka sekali, digunakan berkali-kali |
| **PreparedStatement** | Query dengan placeholder `?`. Lebih aman dari SQL Injection dibanding `Statement` biasa |
| **ResultSet** | Menyimpan hasil query SELECT. Bisa di-loop dengan `while (rs.next())` |
| **try-with-resources** | Otomatis close resource (Connection, Statement, ResultSet) |

### C. Konsep Swing GUI
| Konsep | Penjelasan |
|---|---|
| **JFrame** | Jendela utama aplikasi (ada title bar, minimize, maximize, close) |
| **JDialog** | Jendela pop-up modal (harus ditutup dulu sebelum interaksi dengan jendela utama) |
| **JPanel** | Container / "kanvas" untuk menampung komponen lain |
| **JTable** | Tampilan data dalam bentuk tabel (baris + kolom) |
| **JComboBox** | Dropdown pilihan |
| **GroupLayout** | Layout manager yang paling fleksibel — digunakan oleh NetBeans GUI Builder |
| **Event Handling** | `btnSimpan.addActionListener(e -> { ... })` — kode yang dijalankan saat tombol diklik |
| **LookAndFeel** | Tema visual aplikasi (Metal = default, Nimbus = lebih modern) |

### D. Konsep Arsitektur
| Konsep | Penjelasan |
|---|---|
| **Separation of Concerns** | Tiap layer punya tanggung jawab sendiri. View tidak boleh langsung akses database. |
| **Singleton Pattern** | `DatabaseConnection` — satu instance untuk seluruh aplikasi |
| **DAO Pattern** | Data Access Object — memisahkan kode database dari kode bisnis dan UI |
| **Service Layer** | Tempat business logic — validasi, perhitungan, transaksi multi-tabel |

### E. File .form di NetBeans
Setiap file `.java` yang dibuat dengan **GUI Builder** punya pasangan file `.form`. File `.form` adalah file XML yang menyimpan layout komponen GUI (posisi tombol, text field, dll). GUI Builder membaca file `.form` untuk menampilkan tampilan visual, lalu men-generate method `initComponents()` di file `.java`.

> **PENTING**: Jangan hapus file `.form`! Tanpanya, NetBeans tidak bisa membuka GUI Builder untuk form tersebut.

---

## 8. LATIHAN UNTUK MAHASISWA

Berikut beberapa latihan untuk memperdalam pemahaman:

### Level 1 — Pemula (Memahami Kode)
1. **Trace alur login**: Buka `LoginForm.java` → `AuthService.java` → `UserDAO.java`. Pahami step-by-step apa yang terjadi saat user klik Login.
2. **Trace alur insert data**: Buka `BarangPanel.java` → `BarangDialog.java` → `BarangDAO.java`. Pahami bagaimana data barang baru masuk ke database.
3. **Baca `schema.sql`**: Pahami setiap tabel, kolom, tipe data, PRIMARY KEY, FOREIGN KEY.

### Level 2 — Menengah (Modifikasi Kode)
4. **Tambah field baru**: Tambahkan field `jenis_kelamin` (L/P) di tabel `anggota`, model, DAO, dan form dialog.
5. **Tambah validasi**: Tambahkan validasi NIS tidak boleh kosong, Nama Anggota minimal 3 karakter.
6. **Tambah role baru**: Buat role "Kepala Sekolah" yang hanya bisa melihat laporan (read-only).
7. **Ganti tema warna**: Coba ubah LookAndFeel dari Nimbus ke Metal, atau coba library eksternal seperti FlatLaf.

### Level 3 — Lanjutan (Fitur Baru)
8. **Export laporan ke Excel**: Tambahkan library Apache POI dan buat tombol "Export Excel" di panel laporan.
9. **Tambah pencatatan cicilan pinjaman**: Modifikasi tabel `pinjaman`, tambah tabel `cicilan`, buat form pembayaran cicilan.
10. **Tambah foto barang**: Tambahkan field `foto` di tabel `barang`, dan tampilkan di `BarangDialog`.
11. **Konversi ke JavaFX**: Buat ulang tampilan dengan JavaFX (framework GUI modern pengganti Swing).
12. **Konversi ke Maven**: Ubah project dari Ant ke Maven. Buat `pom.xml`, atur dependency MySQL Connector via Maven.

---

## PENUTUP

Project ini adalah contoh lengkap aplikasi Java desktop **real-world** yang mencakup:
- Koneksi database dengan JDBC
- Arsitektur berlapis (View → Service → DAO → Database)
- Multi-role user dengan hak akses berbeda
- Transaksi database (commit/rollback)
- GUI dengan Java Swing dan NetBeans GUI Builder

Semoga README ini membantu pemahaman. Selamat belajar!

---

**Dibuat untuk pembelajaran mahasiswa. Project: Koperasi Sekolah (Sistem Informasi Koperasi Sekolah).**
