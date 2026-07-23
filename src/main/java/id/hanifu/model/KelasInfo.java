/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.model;

import java.time.LocalTime;

public class KelasInfo {
    private int id;
    private String kodeKelas;
    private int idMataKuliah;
    private int idDosen;
    private int semester;
    private String tahunAjaran;
    private String hari;
    private LocalTime jamMulai;
    private LocalTime jamSelesai;
    private String ruang;
    private int kuota;

    private String kodeMk;
    private String namaMk;
    private int sks;
    private String namaDosen;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getKodeKelas() { return kodeKelas; }
    public void setKodeKelas(String kodeKelas) { this.kodeKelas = kodeKelas; }
    public int getIdMataKuliah() { return idMataKuliah; }
    public void setIdMataKuliah(int idMataKuliah) { this.idMataKuliah = idMataKuliah; }
    public int getIdDosen() { return idDosen; }
    public void setIdDosen(int idDosen) { this.idDosen = idDosen; }
    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }
    public String getTahunAjaran() { return tahunAjaran; }
    public void setTahunAjaran(String tahunAjaran) { this.tahunAjaran = tahunAjaran; }
    public String getHari() { return hari; }
    public void setHari(String hari) { this.hari = hari; }
    public LocalTime getJamMulai() { return jamMulai; }
    public void setJamMulai(LocalTime jamMulai) { this.jamMulai = jamMulai; }
    public LocalTime getJamSelesai() { return jamSelesai; }
    public void setJamSelesai(LocalTime jamSelesai) { this.jamSelesai = jamSelesai; }
    public String getRuang() { return ruang; }
    public void setRuang(String ruang) { this.ruang = ruang; }
    public int getKuota() { return kuota; }
    public void setKuota(int kuota) { this.kuota = kuota; }

    public String getKodeMk() { return kodeMk; }
    public void setKodeMk(String kodeMk) { this.kodeMk = kodeMk; }
    public String getNamaMk() { return namaMk; }
    public void setNamaMk(String namaMk) { this.namaMk = namaMk; }
    public int getSks() { return sks; }
    public void setSks(int sks) { this.sks = sks; }
    public String getNamaDosen() { return namaDosen; }
    public void setNamaDosen(String namaDosen) { this.namaDosen = namaDosen; }
}
