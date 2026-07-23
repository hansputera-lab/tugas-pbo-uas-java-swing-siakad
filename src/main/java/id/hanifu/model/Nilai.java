/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.model;

public class Nilai {
    private int id;
    private int idKelas;
    private int idMahasiswa;
    private double tugas;
    private double uts;
    private double uas;
    private double akhir;
    private String huruf;

    public Nilai() {}

    public Nilai(int id, int idKelas, int idMahasiswa, double tugas, double uts,
                 double uas, double akhir, String huruf) {
        this.id = id;
        this.idKelas = idKelas;
        this.idMahasiswa = idMahasiswa;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
        this.akhir = akhir;
        this.huruf = huruf;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdKelas() { return idKelas; }
    public void setIdKelas(int idKelas) { this.idKelas = idKelas; }
    public int getIdMahasiswa() { return idMahasiswa; }
    public void setIdMahasiswa(int idMahasiswa) { this.idMahasiswa = idMahasiswa; }
    public double getTugas() { return tugas; }
    public void setTugas(double tugas) { this.tugas = tugas; }
    public double getUts() { return uts; }
    public void setUts(double uts) { this.uts = uts; }
    public double getUas() { return uas; }
    public void setUas(double uas) { this.uas = uas; }
    public double getAkhir() { return akhir; }
    public void setAkhir(double akhir) { this.akhir = akhir; }
    public String getHuruf() { return huruf; }
    public void setHuruf(String huruf) { this.huruf = huruf; }
}
