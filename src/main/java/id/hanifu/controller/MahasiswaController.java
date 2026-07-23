/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.controller;

import id.hanifu.dao.MahasiswaDAO;
import id.hanifu.model.Mahasiswa;

import javax.swing.*;
import java.util.List;

public class MahasiswaController {
    private MahasiswaDAO dao = new MahasiswaDAO();

    public List<Mahasiswa> getAll() {
        return dao.findAll();
    }

    public List<Mahasiswa> search(String keyword) {
        return dao.search(keyword);
    }

    public boolean save(Mahasiswa m) {
        if (!validate(m)) return false;
        if (m.getId() > 0) {
            return dao.update(m);
        } else {
            return dao.insert(m);
        }
    }

    public boolean delete(int id) {
        return dao.delete(id);
    }

    public Mahasiswa findById(int id) {
        return dao.findById(id);
    }

    private boolean validate(Mahasiswa m) {
        if (m.getNim() == null || m.getNim().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "NIM tidak boleh kosong!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (m.getNama() == null || m.getNama().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nama tidak boleh kosong!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (m.getJurusan() == null || m.getJurusan().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Jurusan tidak boleh kosong!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (m.getAngkatan() <= 0) {
            JOptionPane.showMessageDialog(null, "Angkatan tidak valid!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
