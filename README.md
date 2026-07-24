# SIAKAD - Sistem Informasi Akademik

---

## Requirments

- **Java JDK 17** atau lebih baru ([download](https://adoptium.net/))
- **Apache Maven** ([download](https://maven.apache.org/download.cgi))
- **Database:** MariaDB 10.x / MySQL 8.x
- **IDE (opsional):** IntelliJ IDEA, Eclipse, atau NetBeans

---

## Setup Database

Pilih salah satu option di bawah ini:

### Docker

```bash
docker compose up -d
docker exec siakad-db mariadb -u siakad_user -psiakad_pass siakad -e "SELECT COUNT(*) FROM users;"
```

### XAMPP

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

---

## Run Applications

### Via IntelliJ IDEA

1. **File → Open** → pilih folder `siakad-swing`
2. IntelliJ otomatis mendeteksi Maven project
3. Tunggu download dependency (`mariadb-java-client`)
4. Buka `src/main/java/id/hanifu/Main.java`
5. Klik **Run** (▶) di samping method `main`

### Via Terminal / Command Line

```bash
mvn clean package -Dlaunch4j.skip=true
java -jar target/siakad-swing-1.0.0.jar
```

### Via File Manager

**Windows (portable, tanpa install Java):**
Buka folder `dist/`, double-click `SIAKAD.exe` — runtime Java 17 sudah dibundel di `runtime/`.

**macOS:** Double-click `dist/SIAKAD-1.0.dmg` → drag ke Applications.

**Linux / macOS (via terminal):**
```bash
java -jar dist/siakad-swing-1.0.0.jar
```

---

## Akun Default untuk Testing (Dummy)

| Role | Username | Password | Keterangan |
|------|----------|----------|-----------|
| **Admin** | `admin` | `admin123` | Akses penuh ke semua CRUD |
| **Dosen 1** | `198001012010011001` | `dosen123` | Dr. Supriyadi, M.Kom. (Informatika) |
| **Dosen 2** | `198502152011021002` | `dosen123` | Dr. Rina Wijayanti, M.T. (SI) |
| **Mahasiswa 1** | `24060121130001` | `mahasiswa123` | Ahmad Fauzi (Informatika, 2021) |
| **Mahasiswa 2** | `24060121130002` | `mahasiswa123` | Budi Santoso (Informatika, 2021) |

---

## Build from Source

### Build .jar

```bash
mvn clean package -Dlaunch4j.skip=true
# Hasil: target/siakad-swing-1.0.0.jar (5.1 MB)
```

### Build SIAKAD.exe (portable, bundled JRE, via Docker)

```bash
docker run --rm -v "$PWD:/workspace" -w /workspace \
  maven:3.9-eclipse-temurin-17 bash -c '
  set -ex
  apt-get update -qq && apt-get install -y -qq unzip mingw-w64

  # Build fat jar
  mvn clean package -DskipTests -Dlaunch4j.skip=true -q

  # Download Windows JDK jmods
  wget -q "https://github.com/adoptium/temurin17-binaries/releases/download/\
jdk-17.0.12%2B7/OpenJDK17U-jdk_x64_windows_hotspot_17.0.12_7.zip" -O /tmp/jdk.zip
  unzip -j -q /tmp/jdk.zip "*/jmods/*" -d /tmp/jmods

  # jlink minimal Windows JRE
  jlink --module-path /tmp/jmods \
    --add-modules java.base,java.desktop,java.sql,java.management,\
java.naming,jdk.crypto.ec,jdk.crypto.cryptoki,java.sql.rowset \
    --output /tmp/jre --compress=2 --no-header-files --no-man-pages

  # Compile launcher
  x86_64-w64-mingw32-gcc -Os -s -o /workspace/dist/SIAKAD.exe \
    /workspace/src/main/resources/launcher.c -lcomctl32

  # Build portable folder
  mkdir -p /workspace/dist/runtime
  cp /workspace/dist/SIAKAD.exe /workspace/dist/
  cp target/siakad-swing-1.0.0.jar /workspace/dist/
  cp -r /tmp/jre/* /workspace/dist/runtime/
  rm -f /workspace/dist/runtime/bin/keytool.exe /workspace/dist/runtime/bin/rmiregistry.exe
  '
# Hasil: dist/ (55 MB) — portable, tanpa perlu Java di sistem
```

### Build .dmg (macOS native)

```bash
mvn clean package -Dlaunch4j.skip=true && \
jpackage --input target --name SIAKAD --main-jar siakad-swing-1.0.0.jar \
  --main-class id.hanifu.Main --type dmg --java-options "-Dfile.encoding=UTF-8" \
  --mac-package-name SIAKAD --mac-package-identifier id.hanifu.siakad \
  --vendor "Hanif Dwy Putra S (10125905)" --copyright "2026 Hanif Dwy Putra S" \
  --dest dist
```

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
├── dist/                           # Siap pakai
│   ├── SIAKAD.exe                  # Launcher (40 KB)
│   ├── siakad-swing-1.0.0.jar      # Aplikasi (5 MB)
│   └── runtime/                    # Bundled JRE 17 (50 MB)
└── src/main/resources/
    ├── database.sql                 # Schema + sample data
    └── launcher.c                   # C wrapper untuk Windows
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
