/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.model;

public class Mahasiswa {
    private int id;
    private String nim;
    private String nama;
    private String alamat;
    private String noTelp;
    private String email;
    private String jurusan;
    private int angkatan;
    private String status;

    public Mahasiswa() {}

    public Mahasiswa(int id, String nim, String nama, String alamat, String noTelp,
                     String email, String jurusan, int angkatan, String status) {
        this.id = id;
        this.nim = nim;
        this.nama = nama;
        this.alamat = alamat;
        this.noTelp = noTelp;
        this.email = email;
        this.jurusan = jurusan;
        this.angkatan = angkatan;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public String getNoTelp() { return noTelp; }
    public void setNoTelp(String noTelp) { this.noTelp = noTelp; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getJurusan() { return jurusan; }
    public void setJurusan(String jurusan) { this.jurusan = jurusan; }
    public int getAngkatan() { return angkatan; }
    public void setAngkatan(int angkatan) { this.angkatan = angkatan; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
