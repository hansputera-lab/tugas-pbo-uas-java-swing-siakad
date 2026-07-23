/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.model;

public class Dosen {
    private int id;
    private String nip;
    private String nama;
    private String alamat;
    private String noTelp;
    private String email;
    private String jurusan;

    public Dosen() {}

    public Dosen(int id, String nip, String nama, String alamat, String noTelp,
                 String email, String jurusan) {
        this.id = id;
        this.nip = nip;
        this.nama = nama;
        this.alamat = alamat;
        this.noTelp = noTelp;
        this.email = email;
        this.jurusan = jurusan;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNip() { return nip; }
    public void setNip(String nip) { this.nip = nip; }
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
}
