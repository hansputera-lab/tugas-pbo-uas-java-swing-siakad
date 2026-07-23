/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.model;

public class User {
    private int id;
    private String username;
    private String password;
    private String role;
    private int idReferensi;

    public User() {}

    public User(int id, String username, String password, String role, int idReferensi) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
        this.idReferensi = idReferensi;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public int getIdReferensi() { return idReferensi; }
    public void setIdReferensi(int idReferensi) { this.idReferensi = idReferensi; }
}
