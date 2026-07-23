/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.dao;

import id.hanifu.config.DatabaseConnection;
import id.hanifu.model.Nilai;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NilaiDAO {

    public List<Nilai> findByKelas(int idKelas) {
        List<Nilai> list = new ArrayList<>();
        String sql = "SELECT * FROM nilai WHERE id_kelas = ? ORDER BY id_mahasiswa";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKelas);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Nilai> findByMahasiswa(int idMahasiswa) {
        List<Nilai> list = new ArrayList<>();
        String sql = "SELECT * FROM nilai WHERE id_mahasiswa = ? ORDER BY id_kelas";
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

    public Nilai findByKelasAndMahasiswa(int idKelas, int idMahasiswa) {
        String sql = "SELECT * FROM nilai WHERE id_kelas = ? AND id_mahasiswa = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKelas);
            ps.setInt(2, idMahasiswa);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insertOrUpdate(Nilai n) {
        Nilai existing = findByKelasAndMahasiswa(n.getIdKelas(), n.getIdMahasiswa());
        if (existing != null) {
            n.setId(existing.getId());
            return update(n);
        }
        return insert(n);
    }

    public boolean insert(Nilai n) {
        String sql = "INSERT INTO nilai (id_kelas, id_mahasiswa, tugas, uts, uas, akhir, huruf) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, n.getIdKelas());
            ps.setInt(2, n.getIdMahasiswa());
            ps.setDouble(3, n.getTugas());
            ps.setDouble(4, n.getUts());
            ps.setDouble(5, n.getUas());
            ps.setDouble(6, n.getAkhir());
            ps.setString(7, n.getHuruf());

            int affected = ps.executeUpdate();
            if (affected > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) n.setId(rs.getInt(1));
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Nilai n) {
        String sql = "UPDATE nilai SET tugas = ?, uts = ?, uas = ?, akhir = ?, huruf = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, n.getTugas());
            ps.setDouble(2, n.getUts());
            ps.setDouble(3, n.getUas());
            ps.setDouble(4, n.getAkhir());
            ps.setString(5, n.getHuruf());
            ps.setInt(6, n.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM nilai WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static String hitungHuruf(double akhir) {
        if (akhir >= 85) return "A";
        else if (akhir >= 80) return "A-";
        else if (akhir >= 75) return "B+";
        else if (akhir >= 70) return "B";
        else if (akhir >= 65) return "B-";
        else if (akhir >= 60) return "C+";
        else if (akhir >= 55) return "C";
        else if (akhir >= 45) return "D";
        else return "E";
    }

    public static double hitungAkhir(double tugas, double uts, double uas) {
        return (tugas * 0.2) + (uts * 0.35) + (uas * 0.45);
    }

    public List<Object[]> findNilaiByKelasWithMahasiswa(int idKelas) {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT km.id_mahasiswa, m.nim, m.nama, n.id as id_nilai, " +
                     "COALESCE(n.tugas, 0), COALESCE(n.uts, 0), COALESCE(n.uas, 0), " +
                     "COALESCE(n.akhir, 0), COALESCE(n.huruf, '-') " +
                     "FROM kelas_mahasiswa km " +
                     "JOIN mahasiswa m ON km.id_mahasiswa = m.id " +
                     "LEFT JOIN nilai n ON km.id_kelas = n.id_kelas AND km.id_mahasiswa = n.id_mahasiswa " +
                     "WHERE km.id_kelas = ? ORDER BY m.nim";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKelas);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Object[]{
                        rs.getInt("id_mahasiswa"),
                        rs.getString("nim"),
                        rs.getString("nama"),
                        rs.getObject("id_nilai") != null ? rs.getInt("id_nilai") : 0,
                        rs.getDouble(5),
                        rs.getDouble(6),
                        rs.getDouble(7),
                        rs.getDouble(8),
                        rs.getString(9)
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private Nilai mapRow(ResultSet rs) throws SQLException {
        Nilai n = new Nilai();
        n.setId(rs.getInt("id"));
        n.setIdKelas(rs.getInt("id_kelas"));
        n.setIdMahasiswa(rs.getInt("id_mahasiswa"));
        n.setTugas(rs.getDouble("tugas"));
        n.setUts(rs.getDouble("uts"));
        n.setUas(rs.getDouble("uas"));
        n.setAkhir(rs.getDouble("akhir"));
        n.setHuruf(rs.getString("huruf"));
        return n;
    }
}
