# SIAKAD - Sistem Informasi Akademik

Aplikasi desktop **SIAKAD** berbasis Java Swing + MariaDB/MySQL untuk mengelola data akademik (Admin, Dosen, Mahasiswa).

**Pengembang:** Hanif Dwy Putra S (10125905)  
**Universitas:** Universitas Komputer Indonesia  
**Mata Kuliah:** Pemrograman Berorientasi Objek (PBO)  
**Dosen Pengampu:** Donny Reza, M.Kom

---

## Persyaratan

- **Java JDK 17** atau lebih baru ([download](https://adoptium.net/))
- **Apache Maven** ([download](https://maven.apache.org/download.cgi))
- **Database:** MariaDB 10.x / MySQL 8.x
- **IDE (opsional):** IntelliJ IDEA, Eclipse, atau NetBeans

---

## Setup Database

Pilih salah satu metode di bawah ini:

### Opsi A — Docker (Mudah)

```bash
# 1. Jalankan container MariaDB
docker compose up -d

# 2. Database otomatis terisi dari database.sql
# Tunggu beberapa detik, lalu verifikasi
docker exec siakad-db mariadb -u siakad_user -psiakad_pass siakad -e "SELECT COUNT(*) FROM users;"
```

Hasil: **16 users** (1 admin + 5 dosen + 10 mahasiswa).

### Opsi B — XAMPP (Manual)

1. Buka **XAMPP Control Panel** → Start **Apache** dan **MySQL**.
2. Buka **phpMyAdmin** (`http://localhost/phpmyadmin`) atau terminal.
3. Import database:

**Via phpMyAdmin:**
- Klik **New** → buat database `siakad` (charset: `utf8mb4_general_ci`)
- Klik tab **Import** → pilih file `src/main/resources/database.sql` → **Go**

**Via terminal:**
```bash
mysql -u root -p < src/main/resources/database.sql
```

4. Data default sudah termasuk:
   - 10 mahasiswa, 5 dosen, 17 mata kuliah
   - 12 kelas, 27 enrollment, 20 nilai
   - 16 akun user (admin + dosen + mahasiswa)

---

## Cara Menjalankan Aplikasi

### Via IntelliJ IDEA

1. **File → Open** → pilih folder `siakad-swing`
2. IntelliJ otomatis mendeteksi Maven project
3. Tunggu download dependency (`mariadb-java-client`)
4. Buka `src/main/java/id/hanifu/Main.java`
5. Klik **Run** (▶) di samping method `main`

### Via Terminal / Command Line

```bash
# 1. Compile project
mvn clean package

# 2. Jalankan JAR (pastikan database sudah running)
mvn exec:java -Dexec.mainClass="id.hanifu.Main"

# Atau langsung jalankan JAR
java -jar target/siakad-swing-1.0.0.jar
```

---

## Akun Default untuk Testing

| Role | Username | Password | Keterangan |
|------|----------|----------|-----------|
| **Admin** | `admin` | `admin123` | Akses penuh ke semua CRUD |
| **Dosen 1** | `198001012010011001` | `dosen123` | Dr. Supriyadi, M.Kom. (Informatika) |
| **Dosen 2** | `198502152011021002` | `dosen123` | Dr. Rina Wijayanti, M.T. (SI) |
| **Mahasiswa 1** | `24060121130001` | `mahasiswa123` | Ahmad Fauzi (Informatika, 2021) |
| **Mahasiswa 2** | `24060121130002` | `mahasiswa123` | Budi Santoso (Informatika, 2021) |

---

## Struktur Project

```
siakad-swing/
├── pom.xml                          # Maven config
├── docker-compose.yml               # MariaDB via Docker
├── README.md
├── src/main/java/id/hanifu/
│   ├── Main.java                    # Entry point
│   ├── config/
│   │   └── DatabaseConnection.java
│   ├── model/                       # POJO classes
│   │   ├── User.java, Mahasiswa.java, Dosen.java
│   │   ├── MataKuliah.java, Nilai.java, KelasInfo.java
│   ├── dao/                         # Data Access Objects
│   │   ├── UserDAO.java, MahasiswaDAO.java, DosenDAO.java
│   │   ├── MataKuliahDAO.java, NilaiDAO.java
│   ├── controller/                  # Business logic
│   │   ├── LoginController.java, MahasiswaController.java
│   │   ├── DosenController.java, MataKuliahController.java
│   │   ├── KelasController.java, UserController.java
│   │   └── NilaiController.java
│   └── view/                        # GUI Forms
│       ├── LoginFrame.java, AboutDialog.java
│       ├── AdminDashboard.java, DosenDashboard.java
│       ├── MahasiswaDashboard.java
│       └── *FormDialog.java (5 files)
└── src/main/resources/
    └── database.sql                 # Schema + sample data
```

---

## Fitur

| Modul | Fitur |
|-------|-------|
| **Login** | Role-based (Admin/Dosen/Mahasiswa), session management |
| **Admin** | CRUD Mahasiswa, Dosen, Mata Kuliah, Kelas, User |
| **Dosen** | Jadwal mengajar, input/edit nilai, hitung otomatis |
| **Mahasiswa** | Profil, KRS/Jadwal, KHS + IP, Status Akademik |

---

## Troubleshooting

**"Gagal terhubung ke database"**
- Docker: pastikan container running → `docker compose ps`
- XAMPP: pastikan MySQL sudah Start di XAMPP Control Panel
- Cek kredensial di `DatabaseConnection.java` (sesuaikan user/pass jika berbeda)

**Port 3306 sudah dipakai**
- Docker: ganti port di `docker-compose.yml` (misal `3307:3306`)
- Update `DatabaseConnection.java` dengan port baru
