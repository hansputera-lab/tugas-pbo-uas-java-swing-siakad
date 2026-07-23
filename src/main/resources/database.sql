-- ============================================================
-- SIAKAD Database Schema + Sample Data
-- Database: siakad (MariaDB / MySQL compatible)
-- ============================================================

CREATE DATABASE IF NOT EXISTS siakad
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE siakad;

-- -----------------------------------------------------------
-- 1. MAHASISWA
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS mahasiswa (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    nim         VARCHAR(20)  NOT NULL UNIQUE,
    nama        VARCHAR(100) NOT NULL,
    alamat      TEXT,
    no_telp     VARCHAR(20),
    email       VARCHAR(100),
    jurusan     VARCHAR(50)  NOT NULL,
    angkatan    INT          NOT NULL,
    status      ENUM('aktif', 'cuti', 'lulus', 'keluar') NOT NULL DEFAULT 'aktif'
) ENGINE=InnoDB;

-- -----------------------------------------------------------
-- 2. DOSEN
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS dosen (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nip      VARCHAR(30)  NOT NULL UNIQUE,
    nama     VARCHAR(100) NOT NULL,
    alamat   TEXT,
    no_telp  VARCHAR(20),
    email    VARCHAR(100),
    jurusan  VARCHAR(50)  NOT NULL
) ENGINE=InnoDB;

-- -----------------------------------------------------------
-- 3. MATA KULIAH
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS mata_kuliah (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    kode_mk  VARCHAR(15)  NOT NULL UNIQUE,
    nama_mk  VARCHAR(100) NOT NULL,
    sks      INT          NOT NULL CHECK (sks IN (1,2,3,4,6)),
    semester INT          NOT NULL CHECK (semester BETWEEN 1 AND 14),
    jurusan  VARCHAR(50)  NOT NULL
) ENGINE=InnoDB;

-- -----------------------------------------------------------
-- 4. KELAS (jadwal perkuliahan)
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS kelas (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    kode_kelas    VARCHAR(20)  NOT NULL UNIQUE,
    id_mata_kuliah INT NOT NULL,
    id_dosen      INT NOT NULL,
    semester      INT          NOT NULL CHECK (semester BETWEEN 1 AND 14),
    tahun_ajaran  VARCHAR(20)  NOT NULL,
    hari          VARCHAR(10)  NOT NULL,
    jam_mulai     TIME         NOT NULL,
    jam_selesai   TIME         NOT NULL,
    ruang         VARCHAR(20)  NOT NULL,
    kuota         INT          NOT NULL DEFAULT 40,
    CONSTRAINT fk_kelas_mk   FOREIGN KEY (id_mata_kuliah) REFERENCES mata_kuliah(id) ON DELETE CASCADE,
    CONSTRAINT fk_kelas_dosen FOREIGN KEY (id_dosen)       REFERENCES dosen(id)       ON DELETE CASCADE
) ENGINE=InnoDB;

-- -----------------------------------------------------------
-- 5. KELAS_MAHASISWA (enrollment / KRS)
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS kelas_mahasiswa (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    id_kelas    INT NOT NULL,
    id_mahasiswa INT NOT NULL,
    CONSTRAINT fk_km_kelas     FOREIGN KEY (id_kelas)    REFERENCES kelas(id)     ON DELETE CASCADE,
    CONSTRAINT fk_km_mahasiswa FOREIGN KEY (id_mahasiswa) REFERENCES mahasiswa(id) ON DELETE CASCADE,
    UNIQUE KEY uk_kelas_mhs (id_kelas, id_mahasiswa)
) ENGINE=InnoDB;

-- -----------------------------------------------------------
-- 6. NILAI
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS nilai (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    id_kelas     INT NOT NULL,
    id_mahasiswa INT NOT NULL,
    tugas        DECIMAL(5,2) DEFAULT 0.00,
    uts          DECIMAL(5,2) DEFAULT 0.00,
    uas          DECIMAL(5,2) DEFAULT 0.00,
    akhir        DECIMAL(5,2) DEFAULT 0.00,
    huruf        CHAR(2)      DEFAULT NULL,
    CONSTRAINT fk_nilai_kelas     FOREIGN KEY (id_kelas)    REFERENCES kelas(id)     ON DELETE CASCADE,
    CONSTRAINT fk_nilai_mahasiswa FOREIGN KEY (id_mahasiswa) REFERENCES mahasiswa(id) ON DELETE CASCADE,
    UNIQUE KEY uk_nilai_kelas_mhs (id_kelas, id_mahasiswa)
) ENGINE=InnoDB;

-- -----------------------------------------------------------
-- 7. USERS (untuk login)
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS users (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    username     VARCHAR(50)  NOT NULL UNIQUE,
    password     VARCHAR(255) NOT NULL,
    role         ENUM('admin', 'dosen', 'mahasiswa') NOT NULL,
    id_referensi INT DEFAULT NULL
    -- FK tidak bisa dibuat karena satu kolom mereferensi dua tabel berbeda (dosen/mahasiswa).
    -- Validasi referensi dilakukan di logika aplikasi berdasarkan kolom `role`.
) ENGINE=InnoDB;


-- ============================================================
-- SAMPLE DATA
-- ============================================================

-- --- MAHASISWA ---
INSERT INTO mahasiswa (nim, nama, alamat, no_telp, email, jurusan, angkatan, status) VALUES
('24060121130001', 'Ahmad Fauzi',        'Jl. Merdeka No. 10, Semarang',     '081234567890', 'ahmad.fauzi@example.com',    'Informatika',       2021, 'aktif'),
('24060121130002', 'Budi Santoso',       'Jl. Diponegoro No. 25, Semarang', '081234567891', 'budi.santoso@example.com',   'Informatika',       2021, 'aktif'),
('24060121130003', 'Citra Dewi',         'Jl. Ahmad Yani No. 7, Semarang',  '081234567892', 'citra.dewi@example.com',     'Sistem Informasi',  2021, 'aktif'),
('24060121130004', 'Dian Permata',       'Jl. Pandanaran No. 15, Semarang', '081234567893', 'dian.permata@example.com',   'Informatika',       2022, 'aktif'),
('24060121130005', 'Eko Prasetyo',       'Jl. Gajah Mada No. 8, Semarang',  '081234567894', 'eko.prasetyo@example.com',   'Sistem Informasi',  2022, 'aktif'),
('24060121130006', 'Fitri Handayani',    'Jl. Pahlawan No. 30, Semarang',   '081234567895', 'fitri.handayani@example.com','Informatika',       2022, 'cuti'),
('24060121130007', 'Gilang Ramadhan',    'Jl. Veteran No. 12, Semarang',    '081234567896', 'gilang.ramadhan@example.com','Informatika',       2023, 'aktif'),
('24060121130008', 'Hesti Wijaya',       'Jl. Soekarno No. 5, Semarang',    '081234567897', 'hesti.wijaya@example.com',   'Sistem Informasi',  2023, 'aktif'),
('24060121130009', 'Irfan Hakim',        'Jl. Hatta No. 20, Semarang',      '081234567898', 'irfan.hakim@example.com',    'Informatika',       2023, 'aktif'),
('24060121130010', 'Joko Susilo',        'Jl. Sudirman No. 3, Semarang',    '081234567899', 'joko.susilo@example.com',    'Teknik Komputer',   2021, 'aktif');

-- --- DOSEN ---
INSERT INTO dosen (nip, nama, alamat, no_telp, email, jurusan) VALUES
('198001012010011001', 'Dr. Supriyadi, M.Kom.',   'Jl. Kelud Raya No. 5, Semarang',  '082100001001', 'supriyadi@example.com',  'Informatika'),
('198502152011021002', 'Dr. Rina Wijayanti, M.T.','Jl. Siliwangi No. 18, Semarang', '082100001002', 'rina.wijayanti@example.com','Sistem Informasi'),
('199003102012031003', 'Agung Prasetyo, S.T., M.Kom.', 'Jl. Imam Bonjol No. 22, Semarang', '082100001003', 'agung.prasetyo@example.com','Informatika'),
('199105202013041004', 'Tri Lestari, S.Kom., M.Cs.','Jl. Ki Hajar Dewantara No. 7, Semarang', '082100001004', 'tri.lestari@example.com','Sistem Informasi'),
('198712302014051005', 'Bambang Suprapto, S.T., M.Eng.','Jl. WR Supratman No. 11, Semarang', '082100001005', 'bambang.suprapto@example.com','Teknik Komputer');

-- --- MATA KULIAH ---
INSERT INTO mata_kuliah (kode_mk, nama_mk, sks, semester, jurusan) VALUES
('IF221101', 'Pemrograman Berorientasi Objek', 3, 3, 'Informatika'),
('IF221102', 'Basis Data',                    3, 3, 'Informatika'),
('IF221103', 'Struktur Data',                 3, 3, 'Informatika'),
('IF221104', 'Rekayasa Perangkat Lunak',     3, 4, 'Informatika'),
('IF221105', 'Jaringan Komputer',             3, 4, 'Informatika'),
('SI221101', 'Analisis Proses Bisnis',        3, 3, 'Sistem Informasi'),
('SI221102', 'Manajemen Basis Data',         3, 3, 'Sistem Informasi'),
('SI221103', 'E-Commerce',                    3, 4, 'Sistem Informasi'),
('TK221101', 'Arsitektur Komputer',           3, 3, 'Teknik Komputer'),
('TK221102', 'Embedded System',               3, 4, 'Teknik Komputer'),
('IF221106', 'Kecerdasan Buatan',             3, 5, 'Informatika'),
('IF221107', 'Pemrograman Web',               3, 5, 'Informatika'),
('SI221104', 'Audit SI/TI',                   3, 5, 'Sistem Informasi'),
('UN001001', 'Pendidikan Agama',              2, 1, 'Umum'),
('UN001002', 'Pendidikan Pancasila',          2, 1, 'Umum'),
('UN001003', 'Bahasa Indonesia',              2, 1, 'Umum'),
('UN001004', 'Bahasa Inggris',                2, 2, 'Umum');

-- --- KELAS / JADWAL ---
INSERT INTO kelas (kode_kelas, id_mata_kuliah, id_dosen, semester, tahun_ajaran, hari, jam_mulai, jam_selesai, ruang, kuota) VALUES
('IF221101-A', 1, 1, 3, '2024/2025', 'Senin',    '08:00:00', '10:30:00', 'LAB-KOM-1', 40),
('IF221101-B', 1, 3, 3, '2024/2025', 'Selasa',   '08:00:00', '10:30:00', 'LAB-KOM-2', 40),
('IF221102-A', 2, 1, 3, '2024/2025', 'Senin',    '10:30:00', '13:00:00', 'LAB-KOM-1', 40),
('IF221102-B', 2, 3, 3, '2024/2025', 'Rabu',     '08:00:00', '10:30:00', 'LAB-KOM-2', 40),
('IF221103-A', 3, 3, 3, '2024/2025', 'Kamis',    '08:00:00', '10:30:00', 'LAB-KOM-1', 40),
('SI221101-A', 6, 2, 3, '2024/2025', 'Senin',    '13:00:00', '15:30:00', 'RUANG-201', 40),
('SI221102-A', 7, 2, 3, '2024/2025', 'Selasa',   '13:00:00', '15:30:00', 'LAB-KOM-2', 40),
('TK221101-A', 9, 5, 3, '2024/2025', 'Rabu',     '13:00:00', '15:30:00', 'LAB-ELEK',  30),
('IF221104-A', 4, 4, 4, '2024/2025', 'Jumat',    '08:00:00', '10:30:00', 'RUANG-301', 40),
('IF221105-A', 5, 1, 4, '2024/2025', 'Kamis',    '13:00:00', '15:30:00', 'LAB-KOM-1', 40),
('UN001001-A', 14, 4, 1, '2024/2025', 'Selasa',   '07:00:00', '08:40:00', 'AULA-1',    50),
('UN001002-A', 15, 5, 1, '2024/2025', 'Rabu',     '07:00:00', '08:40:00', 'AULA-2',    50);

-- --- KELAS_MAHASISWA (Enrollment) ---
-- Kelas IF221101-A diampu Pak Supriyadi, diikuti 5 mahasiswa
INSERT INTO kelas_mahasiswa (id_kelas, id_mahasiswa) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5),
-- Kelas IF221102-A
(3, 1), (3, 2), (3, 3), (3, 6),
-- Kelas IF221103-A
(5, 1), (5, 2), (5, 4), (5, 7),
-- Kelas SI221101-A
(6, 3), (6, 5), (6, 8),
-- Kelas TK221101-A
(8, 10),
-- Kelas UN001001-A
(11, 1), (11, 2), (11, 3), (11, 4), (11, 5), (11, 6), (11, 7), (11, 8), (11, 9), (11, 10);

-- --- NILAI ---
INSERT INTO nilai (id_kelas, id_mahasiswa, tugas, uts, uas, akhir, huruf) VALUES
(1, 1, 85.00, 80.00, 90.00, 85.00, 'A'),
(1, 2, 75.00, 70.00, 80.00, 75.00, 'B'),
(1, 3, 60.00, 65.00, 70.00, 65.00, 'C'),
(1, 4, 90.00, 85.00, 95.00, 90.00, 'A'),
(1, 5, 70.00, 75.00, 65.00, 70.00, 'B'),
(3, 1, 88.00, 82.00, 92.00, 87.33, 'A'),
(3, 2, 78.00, 72.00, 80.00, 76.67, 'B'),
(3, 3, 65.00, 68.00, 70.00, 67.67, 'C'),
(5, 1, 80.00, 85.00, 88.00, 84.33, 'A'),
(5, 2, 72.00, 75.00, 78.00, 75.00, 'B'),
(11, 1, 90.00, 88.00, 92.00, 90.00, 'A'),
(11, 2, 80.00, 85.00, 82.00, 82.33, 'A'),
(11, 3, 75.00, 78.00, 80.00, 77.67, 'B'),
(11, 4, 70.00, 72.00, 75.00, 72.33, 'B'),
(11, 5, 60.00, 65.00, 68.00, 64.33, 'C'),
(11, 6, 85.00, 80.00, 78.00, 81.00, 'A'),
(11, 7, 88.00, 85.00, 90.00, 87.67, 'A'),
(11, 8, 76.00, 74.00, 80.00, 76.67, 'B'),
(11, 9, 82.00, 80.00, 85.00, 82.33, 'A'),
(11, 10, 70.00, 72.00, 68.00, 70.00, 'B');

-- --- USERS (password di-hash pakai SHA-256 untuk contoh) ---
-- Catatan: di aplikasi, login diverifikasi dengan hash yang sama
-- Password default:
--   admin    → admin123
--   dosen    → dosen123
--   mahasiswa → mahasiswa123

INSERT INTO users (username, password, role, id_referensi) VALUES
-- Admin
('admin',    '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'admin', NULL),

-- Dosen (NIP sebagai username)
('198001012010011001', '6a43336baf50915c0042ba1ccecc7c75072763569bf8ad735bd7f6b4419ceb67', 'dosen', 1),
('198502152011021002', '6a43336baf50915c0042ba1ccecc7c75072763569bf8ad735bd7f6b4419ceb67', 'dosen', 2),
('199003102012031003', '6a43336baf50915c0042ba1ccecc7c75072763569bf8ad735bd7f6b4419ceb67', 'dosen', 3),
('199105202013041004', '6a43336baf50915c0042ba1ccecc7c75072763569bf8ad735bd7f6b4419ceb67', 'dosen', 4),
('198712302014051005', '6a43336baf50915c0042ba1ccecc7c75072763569bf8ad735bd7f6b4419ceb67', 'dosen', 5),

-- Mahasiswa (NIM sebagai username)
('24060121130001', '9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47', 'mahasiswa', 1),
('24060121130002', '9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47', 'mahasiswa', 2),
('24060121130003', '9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47', 'mahasiswa', 3),
('24060121130004', '9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47', 'mahasiswa', 4),
('24060121130005', '9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47', 'mahasiswa', 5),
('24060121130006', '9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47', 'mahasiswa', 6),
('24060121130007', '9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47', 'mahasiswa', 7),
('24060121130008', '9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47', 'mahasiswa', 8),
('24060121130009', '9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47', 'mahasiswa', 9),
('24060121130010', '9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47', 'mahasiswa', 10);
