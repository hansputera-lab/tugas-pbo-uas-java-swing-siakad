/*M!999999\- enable the sandbox mode */ 
-- MariaDB dump 10.19  Distrib 10.11.18-MariaDB, for debian-linux-gnu (aarch64)
--
-- Host: localhost    Database: siakad
-- ------------------------------------------------------
-- Server version	10.11.18-MariaDB-ubu2204

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `siakad`
--

/*!40000 DROP DATABASE IF EXISTS `siakad`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `siakad` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `siakad`;

--
-- Table structure for table `dosen`
--

DROP TABLE IF EXISTS `dosen`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `dosen` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `nip` varchar(30) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `alamat` text DEFAULT NULL,
  `no_telp` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `jurusan` varchar(50) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `nip` (`nip`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dosen`
--

LOCK TABLES `dosen` WRITE;
/*!40000 ALTER TABLE `dosen` DISABLE KEYS */;
INSERT INTO `dosen` VALUES
(1,'198001012010011001','Dr. Supriyadi, M.Kom.','Jl. Kelud Raya No. 5, Semarang','082100001001','supriyadi@example.com','Informatika'),
(2,'198502152011021002','Dr. Rina Wijayanti, M.T.','Jl. Siliwangi No. 18, Semarang','082100001002','rina.wijayanti@example.com','Sistem Informasi'),
(3,'199003102012031003','Agung Prasetyo, S.T., M.Kom.','Jl. Imam Bonjol No. 22, Semarang','082100001003','agung.prasetyo@example.com','Informatika'),
(4,'199105202013041004','Tri Lestari, S.Kom., M.Cs.','Jl. Ki Hajar Dewantara No. 7, Semarang','082100001004','tri.lestari@example.com','Sistem Informasi'),
(5,'198712302014051005','Bambang Suprapto, S.T., M.Eng.','Jl. WR Supratman No. 11, Semarang','082100001005','bambang.suprapto@example.com','Teknik Komputer');
/*!40000 ALTER TABLE `dosen` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kelas`
--

DROP TABLE IF EXISTS `kelas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `kelas` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `kode_kelas` varchar(20) NOT NULL,
  `id_mata_kuliah` int(11) NOT NULL,
  `id_dosen` int(11) NOT NULL,
  `semester` int(11) NOT NULL CHECK (`semester` between 1 and 14),
  `tahun_ajaran` varchar(20) NOT NULL,
  `hari` varchar(10) NOT NULL,
  `jam_mulai` time NOT NULL,
  `jam_selesai` time NOT NULL,
  `ruang` varchar(20) NOT NULL,
  `kuota` int(11) NOT NULL DEFAULT 40,
  PRIMARY KEY (`id`),
  UNIQUE KEY `kode_kelas` (`kode_kelas`),
  KEY `fk_kelas_mk` (`id_mata_kuliah`),
  KEY `fk_kelas_dosen` (`id_dosen`),
  CONSTRAINT `fk_kelas_dosen` FOREIGN KEY (`id_dosen`) REFERENCES `dosen` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_kelas_mk` FOREIGN KEY (`id_mata_kuliah`) REFERENCES `mata_kuliah` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kelas`
--

LOCK TABLES `kelas` WRITE;
/*!40000 ALTER TABLE `kelas` DISABLE KEYS */;
INSERT INTO `kelas` VALUES
(1,'IF221101-A',1,1,3,'2024/2025','Senin','08:00:00','10:30:00','LAB-KOM-1',40),
(2,'IF221101-B',1,3,3,'2024/2025','Selasa','08:00:00','10:30:00','LAB-KOM-2',40),
(3,'IF221102-A',2,1,3,'2024/2025','Senin','10:30:00','13:00:00','LAB-KOM-1',40),
(4,'IF221102-B',2,3,3,'2024/2025','Rabu','08:00:00','10:30:00','LAB-KOM-2',40),
(5,'IF221103-A',3,3,3,'2024/2025','Kamis','08:00:00','10:30:00','LAB-KOM-1',40),
(6,'SI221101-A',6,2,3,'2024/2025','Senin','13:00:00','15:30:00','RUANG-201',40),
(7,'SI221102-A',7,2,3,'2024/2025','Selasa','13:00:00','15:30:00','LAB-KOM-2',40),
(8,'TK221101-A',9,5,3,'2024/2025','Rabu','13:00:00','15:30:00','LAB-ELEK',30),
(9,'IF221104-A',4,4,4,'2024/2025','Jumat','08:00:00','10:30:00','RUANG-301',40),
(10,'IF221105-A',5,1,4,'2024/2025','Kamis','13:00:00','15:30:00','LAB-KOM-1',40),
(11,'UN001001-A',14,4,1,'2024/2025','Selasa','07:00:00','08:40:00','AULA-1',50),
(12,'UN001002-A',15,5,1,'2024/2025','Rabu','07:00:00','08:40:00','AULA-2',50);
/*!40000 ALTER TABLE `kelas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kelas_mahasiswa`
--

DROP TABLE IF EXISTS `kelas_mahasiswa`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `kelas_mahasiswa` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `id_kelas` int(11) NOT NULL,
  `id_mahasiswa` int(11) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_kelas_mhs` (`id_kelas`,`id_mahasiswa`),
  KEY `fk_km_mahasiswa` (`id_mahasiswa`),
  CONSTRAINT `fk_km_kelas` FOREIGN KEY (`id_kelas`) REFERENCES `kelas` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_km_mahasiswa` FOREIGN KEY (`id_mahasiswa`) REFERENCES `mahasiswa` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kelas_mahasiswa`
--

LOCK TABLES `kelas_mahasiswa` WRITE;
/*!40000 ALTER TABLE `kelas_mahasiswa` DISABLE KEYS */;
INSERT INTO `kelas_mahasiswa` VALUES
(1,1,1),
(2,1,2),
(3,1,3),
(4,1,4),
(5,1,5),
(6,3,1),
(7,3,2),
(8,3,3),
(9,3,6),
(10,5,1),
(11,5,2),
(12,5,4),
(13,5,7),
(14,6,3),
(15,6,5),
(16,6,8),
(17,8,10),
(18,11,1),
(19,11,2),
(20,11,3),
(21,11,4),
(22,11,5),
(23,11,6),
(24,11,7),
(25,11,8),
(26,11,9),
(27,11,10);
/*!40000 ALTER TABLE `kelas_mahasiswa` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `mahasiswa`
--

DROP TABLE IF EXISTS `mahasiswa`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `mahasiswa` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `nim` varchar(20) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `alamat` text DEFAULT NULL,
  `no_telp` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `jurusan` varchar(50) NOT NULL,
  `angkatan` int(11) NOT NULL,
  `status` enum('aktif','cuti','lulus','keluar') NOT NULL DEFAULT 'aktif',
  PRIMARY KEY (`id`),
  UNIQUE KEY `nim` (`nim`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `mahasiswa`
--

LOCK TABLES `mahasiswa` WRITE;
/*!40000 ALTER TABLE `mahasiswa` DISABLE KEYS */;
INSERT INTO `mahasiswa` VALUES
(1,'24060121130001','Ahmad Fauzi','Jl. Merdeka No. 10, Semarang','081234567890','ahmad.fauzi@example.com','Informatika',2021,'aktif'),
(2,'24060121130002','Budi Santoso','Jl. Diponegoro No. 25, Semarang','081234567891','budi.santoso@example.com','Informatika',2021,'aktif'),
(3,'24060121130003','Citra Dewi','Jl. Ahmad Yani No. 7, Semarang','081234567892','citra.dewi@example.com','Sistem Informasi',2021,'aktif'),
(4,'24060121130004','Dian Permata','Jl. Pandanaran No. 15, Semarang','081234567893','dian.permata@example.com','Informatika',2022,'aktif'),
(5,'24060121130005','Eko Prasetyo','Jl. Gajah Mada No. 8, Semarang','081234567894','eko.prasetyo@example.com','Sistem Informasi',2022,'aktif'),
(6,'24060121130006','Fitri Handayani','Jl. Pahlawan No. 30, Semarang','081234567895','fitri.handayani@example.com','Informatika',2022,'cuti'),
(7,'24060121130007','Gilang Ramadhan','Jl. Veteran No. 12, Semarang','081234567896','gilang.ramadhan@example.com','Informatika',2023,'aktif'),
(8,'24060121130008','Hesti Wijaya','Jl. Soekarno No. 5, Semarang','081234567897','hesti.wijaya@example.com','Sistem Informasi',2023,'aktif'),
(9,'24060121130009','Irfan Hakim','Jl. Hatta No. 20, Semarang','081234567898','irfan.hakim@example.com','Informatika',2023,'aktif'),
(10,'24060121130010','Joko Susilo','Jl. Sudirman No. 3, Semarang','081234567899','joko.susilo@example.com','Teknik Komputer',2021,'aktif');
/*!40000 ALTER TABLE `mahasiswa` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `mata_kuliah`
--

DROP TABLE IF EXISTS `mata_kuliah`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `mata_kuliah` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `kode_mk` varchar(15) NOT NULL,
  `nama_mk` varchar(100) NOT NULL,
  `sks` int(11) NOT NULL CHECK (`sks` in (1,2,3,4,6)),
  `semester` int(11) NOT NULL CHECK (`semester` between 1 and 14),
  `jurusan` varchar(50) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `kode_mk` (`kode_mk`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `mata_kuliah`
--

LOCK TABLES `mata_kuliah` WRITE;
/*!40000 ALTER TABLE `mata_kuliah` DISABLE KEYS */;
INSERT INTO `mata_kuliah` VALUES
(1,'IF221101','Pemrograman Berorientasi Objek',3,3,'Informatika'),
(2,'IF221102','Basis Data',3,3,'Informatika'),
(3,'IF221103','Struktur Data',3,3,'Informatika'),
(4,'IF221104','Rekayasa Perangkat Lunak',3,4,'Informatika'),
(5,'IF221105','Jaringan Komputer',3,4,'Informatika'),
(6,'SI221101','Analisis Proses Bisnis',3,3,'Sistem Informasi'),
(7,'SI221102','Manajemen Basis Data',3,3,'Sistem Informasi'),
(8,'SI221103','E-Commerce',3,4,'Sistem Informasi'),
(9,'TK221101','Arsitektur Komputer',3,3,'Teknik Komputer'),
(10,'TK221102','Embedded System',3,4,'Teknik Komputer'),
(11,'IF221106','Kecerdasan Buatan',3,5,'Informatika'),
(12,'IF221107','Pemrograman Web',3,5,'Informatika'),
(13,'SI221104','Audit SI/TI',3,5,'Sistem Informasi'),
(14,'UN001001','Pendidikan Agama',2,1,'Umum'),
(15,'UN001002','Pendidikan Pancasila',2,1,'Umum'),
(16,'UN001003','Bahasa Indonesia',2,1,'Umum'),
(17,'UN001004','Bahasa Inggris',2,2,'Umum');
/*!40000 ALTER TABLE `mata_kuliah` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `nilai`
--

DROP TABLE IF EXISTS `nilai`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `nilai` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `id_kelas` int(11) NOT NULL,
  `id_mahasiswa` int(11) NOT NULL,
  `tugas` decimal(5,2) DEFAULT 0.00,
  `uts` decimal(5,2) DEFAULT 0.00,
  `uas` decimal(5,2) DEFAULT 0.00,
  `akhir` decimal(5,2) DEFAULT 0.00,
  `huruf` char(2) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_nilai_kelas_mhs` (`id_kelas`,`id_mahasiswa`),
  KEY `fk_nilai_mahasiswa` (`id_mahasiswa`),
  CONSTRAINT `fk_nilai_kelas` FOREIGN KEY (`id_kelas`) REFERENCES `kelas` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_nilai_mahasiswa` FOREIGN KEY (`id_mahasiswa`) REFERENCES `mahasiswa` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `nilai`
--

LOCK TABLES `nilai` WRITE;
/*!40000 ALTER TABLE `nilai` DISABLE KEYS */;
INSERT INTO `nilai` VALUES
(1,1,1,85.00,80.00,90.00,85.00,'A'),
(2,1,2,75.00,70.00,80.00,75.00,'B'),
(3,1,3,60.00,65.00,70.00,65.00,'C'),
(4,1,4,90.00,85.00,95.00,90.00,'A'),
(5,1,5,70.00,75.00,65.00,70.00,'B'),
(6,3,1,88.00,82.00,92.00,87.33,'A'),
(7,3,2,78.00,72.00,80.00,76.67,'B'),
(8,3,3,65.00,68.00,70.00,67.67,'C'),
(9,5,1,80.00,85.00,88.00,84.33,'A'),
(10,5,2,72.00,75.00,78.00,75.00,'B'),
(11,11,1,90.00,88.00,92.00,90.00,'A'),
(12,11,2,80.00,85.00,82.00,82.33,'A'),
(13,11,3,75.00,78.00,80.00,77.67,'B'),
(14,11,4,70.00,72.00,75.00,72.33,'B'),
(15,11,5,60.00,65.00,68.00,64.33,'C'),
(16,11,6,85.00,80.00,78.00,81.00,'A'),
(17,11,7,88.00,85.00,90.00,87.67,'A'),
(18,11,8,76.00,74.00,80.00,76.67,'B'),
(19,11,9,82.00,80.00,85.00,82.33,'A'),
(20,11,10,70.00,72.00,68.00,70.00,'B');
/*!40000 ALTER TABLE `nilai` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` enum('admin','dosen','mahasiswa') NOT NULL,
  `id_referensi` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`),
  KEY `fk_user_mahasiswa` (`id_referensi`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES
(1,'admin','240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9','admin',NULL),
(2,'198001012010011001','6a43336baf50915c0042ba1ccecc7c75072763569bf8ad735bd7f6b4419ceb67','dosen',1),
(3,'198502152011021002','6a43336baf50915c0042ba1ccecc7c75072763569bf8ad735bd7f6b4419ceb67','dosen',2),
(4,'199003102012031003','6a43336baf50915c0042ba1ccecc7c75072763569bf8ad735bd7f6b4419ceb67','dosen',3),
(5,'199105202013041004','6a43336baf50915c0042ba1ccecc7c75072763569bf8ad735bd7f6b4419ceb67','dosen',4),
(6,'198712302014051005','6a43336baf50915c0042ba1ccecc7c75072763569bf8ad735bd7f6b4419ceb67','dosen',5),
(7,'24060121130001','9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47','mahasiswa',1),
(8,'24060121130002','9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47','mahasiswa',2),
(9,'24060121130003','9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47','mahasiswa',3),
(10,'24060121130004','9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47','mahasiswa',4),
(11,'24060121130005','9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47','mahasiswa',5),
(12,'24060121130006','9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47','mahasiswa',6),
(13,'24060121130007','9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47','mahasiswa',7),
(14,'24060121130008','9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47','mahasiswa',8),
(15,'24060121130009','9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47','mahasiswa',9),
(16,'24060121130010','9464fb01de62761d5691f5eb89e80aa1e40a84bea6ee5d2ab5ca90efd9776b47','mahasiswa',10);
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-07-23 20:49:38
