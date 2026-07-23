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
import id.hanifu.model.Dosen;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DosenDAO {

    public List<Dosen> findAll() {
        List<Dosen> list = new ArrayList<>();
        String sql = "SELECT * FROM dosen ORDER BY nip";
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

    public Dosen findById(int id) {
        String sql = "SELECT * FROM dosen WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Dosen findByNip(String nip) {
        String sql = "SELECT * FROM dosen WHERE nip = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nip);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Dosen> search(String keyword) {
        List<Dosen> list = new ArrayList<>();
        String sql = "SELECT * FROM dosen WHERE nama LIKE ? OR nip LIKE ? OR jurusan LIKE ? ORDER BY nip";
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

    public boolean insert(Dosen d) {
        String sql = "INSERT INTO dosen (nip, nama, alamat, no_telp, email, jurusan) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, d.getNip());
            ps.setString(2, d.getNama());
            ps.setString(3, d.getAlamat());
            ps.setString(4, d.getNoTelp());
            ps.setString(5, d.getEmail());
            ps.setString(6, d.getJurusan());

            int affected = ps.executeUpdate();
            if (affected > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) d.setId(rs.getInt(1));
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Dosen d) {
        String sql = "UPDATE dosen SET nip = ?, nama = ?, alamat = ?, no_telp = ?, email = ?, jurusan = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, d.getNip());
            ps.setString(2, d.getNama());
            ps.setString(3, d.getAlamat());
            ps.setString(4, d.getNoTelp());
            ps.setString(5, d.getEmail());
            ps.setString(6, d.getJurusan());
            ps.setInt(7, d.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM dosen WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Dosen mapRow(ResultSet rs) throws SQLException {
        Dosen d = new Dosen();
        d.setId(rs.getInt("id"));
        d.setNip(rs.getString("nip"));
        d.setNama(rs.getString("nama"));
        d.setAlamat(rs.getString("alamat"));
        d.setNoTelp(rs.getString("no_telp"));
        d.setEmail(rs.getString("email"));
        d.setJurusan(rs.getString("jurusan"));
        return d;
    }
}
