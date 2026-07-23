/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.controller;

import id.hanifu.config.DatabaseConnection;
import id.hanifu.model.KelasInfo;

import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KelasController {

    public List<KelasInfo> getAll() {
        List<KelasInfo> list = new ArrayList<>();
        String sql = "SELECT k.*, mk.kode_mk, mk.nama_mk, mk.sks, d.nip, d.nama as nama_dosen " +
                     "FROM kelas k " +
                     "JOIN mata_kuliah mk ON k.id_mata_kuliah = mk.id " +
                     "JOIN dosen d ON k.id_dosen = d.id " +
                     "ORDER BY k.tahun_ajaran DESC, k.semester, k.kode_kelas";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<KelasInfo> search(String keyword) {
        List<KelasInfo> list = new ArrayList<>();
        String sql = "SELECT k.*, mk.kode_mk, mk.nama_mk, mk.sks, d.nip, d.nama as nama_dosen " +
                     "FROM kelas k " +
                     "JOIN mata_kuliah mk ON k.id_mata_kuliah = mk.id " +
                     "JOIN dosen d ON k.id_dosen = d.id " +
                     "WHERE k.kode_kelas LIKE ? OR mk.nama_mk LIKE ? OR d.nama LIKE ? " +
                     "ORDER BY k.tahun_ajaran DESC, k.semester, k.kode_kelas";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pattern = "%" + keyword + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setString(3, pattern);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean save(KelasInfo ki) {
        if (!validate(ki)) return false;
        String sql;
        boolean isUpdate = ki.getId() > 0;

        if (isUpdate) {
            sql = "UPDATE kelas SET kode_kelas=?, id_mata_kuliah=?, id_dosen=?, semester=?, tahun_ajaran=?, " +
                  "hari=?, jam_mulai=?, jam_selesai=?, ruang=?, kuota=? WHERE id=?";
        } else {
            sql = "INSERT INTO kelas (kode_kelas, id_mata_kuliah, id_dosen, semester, tahun_ajaran, hari, " +
                  "jam_mulai, jam_selesai, ruang, kuota) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, isUpdate ? Statement.NO_GENERATED_KEYS : Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, ki.getKodeKelas());
            ps.setInt(2, ki.getIdMataKuliah());
            ps.setInt(3, ki.getIdDosen());
            ps.setInt(4, ki.getSemester());
            ps.setString(5, ki.getTahunAjaran());
            ps.setString(6, ki.getHari());
            ps.setTime(7, Time.valueOf(ki.getJamMulai()));
            ps.setTime(8, Time.valueOf(ki.getJamSelesai()));
            ps.setString(9, ki.getRuang());
            ps.setInt(10, ki.getKuota());

            if (isUpdate) {
                ps.setInt(11, ki.getId());
            }

            int affected = ps.executeUpdate();
            if (affected > 0 && !isUpdate) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) ki.setId(rs.getInt(1));
            }
            return affected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM kelas WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<KelasInfo> getKelasByDosen(int idDosen) {
        List<KelasInfo> list = new ArrayList<>();
        String sql = "SELECT k.*, mk.kode_mk, mk.nama_mk, mk.sks, d.nip, d.nama as nama_dosen " +
                     "FROM kelas k " +
                     "JOIN mata_kuliah mk ON k.id_mata_kuliah = mk.id " +
                     "JOIN dosen d ON k.id_dosen = d.id " +
                     "WHERE k.id_dosen = ? " +
                     "ORDER BY k.tahun_ajaran DESC, k.semester, k.hari, k.jam_mulai";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idDosen);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<KelasInfo> getKelasByMahasiswa(int idMahasiswa) {
        List<KelasInfo> list = new ArrayList<>();
        String sql = "SELECT k.*, mk.kode_mk, mk.nama_mk, mk.sks, d.nip, d.nama as nama_dosen " +
                     "FROM kelas k " +
                     "JOIN mata_kuliah mk ON k.id_mata_kuliah = mk.id " +
                     "JOIN dosen d ON k.id_dosen = d.id " +
                     "JOIN kelas_mahasiswa km ON k.id = km.id_kelas " +
                     "WHERE km.id_mahasiswa = ? " +
                     "ORDER BY k.tahun_ajaran DESC, k.semester, k.hari, k.jam_mulai";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idMahasiswa);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int getJumlahMahasiswaDiKelas(int idKelas) {
        String sql = "SELECT COUNT(*) FROM kelas_mahasiswa WHERE id_kelas = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKelas);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public boolean enrollMahasiswa(int idKelas, int idMahasiswa) {
        String sql = "INSERT INTO kelas_mahasiswa (id_kelas, id_mahasiswa) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKelas);
            ps.setInt(2, idMahasiswa);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Mahasiswa sudah terdaftar di kelas ini!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
            return false;
        }
    }

    public boolean unenrollMahasiswa(int idKelas, int idMahasiswa) {
        String sql = "DELETE FROM kelas_mahasiswa WHERE id_kelas = ? AND id_mahasiswa = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKelas);
            ps.setInt(2, idMahasiswa);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private boolean validate(KelasInfo ki) {
        if (ki.getKodeKelas() == null || ki.getKodeKelas().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Kode kelas tidak boleh kosong!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (ki.getIdMataKuliah() <= 0 || ki.getIdDosen() <= 0) {
            JOptionPane.showMessageDialog(null, "Mata kuliah dan dosen harus dipilih!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private KelasInfo mapRow(ResultSet rs) throws SQLException {
        KelasInfo ki = new KelasInfo();
        ki.setId(rs.getInt("id"));
        ki.setKodeKelas(rs.getString("kode_kelas"));
        ki.setIdMataKuliah(rs.getInt("id_mata_kuliah"));
        ki.setIdDosen(rs.getInt("id_dosen"));
        ki.setSemester(rs.getInt("semester"));
        ki.setTahunAjaran(rs.getString("tahun_ajaran"));
        ki.setHari(rs.getString("hari"));
        ki.setJamMulai(rs.getTime("jam_mulai").toLocalTime());
        ki.setJamSelesai(rs.getTime("jam_selesai").toLocalTime());
        ki.setRuang(rs.getString("ruang"));
        ki.setKuota(rs.getInt("kuota"));
        ki.setKodeMk(rs.getString("kode_mk"));
        ki.setNamaMk(rs.getString("nama_mk"));
        ki.setSks(rs.getInt("sks"));
        ki.setNamaDosen(rs.getString("nama_dosen"));
        return ki;
    }
}
