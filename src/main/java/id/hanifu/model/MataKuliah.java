/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.model;

public class MataKuliah {
    private int id;
    private String kodeMk;
    private String namaMk;
    private int sks;
    private int semester;
    private String jurusan;

    public MataKuliah() {}

    public MataKuliah(int id, String kodeMk, String namaMk, int sks, int semester, String jurusan) {
        this.id = id;
        this.kodeMk = kodeMk;
        this.namaMk = namaMk;
        this.sks = sks;
        this.semester = semester;
        this.jurusan = jurusan;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getKodeMk() { return kodeMk; }
    public void setKodeMk(String kodeMk) { this.kodeMk = kodeMk; }
    public String getNamaMk() { return namaMk; }
    public void setNamaMk(String namaMk) { this.namaMk = namaMk; }
    public int getSks() { return sks; }
    public void setSks(int sks) { this.sks = sks; }
    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }
    public String getJurusan() { return jurusan; }
    public void setJurusan(String jurusan) { this.jurusan = jurusan; }

    @Override
    public String toString() {
        return kodeMk + " - " + namaMk;
    }
}
