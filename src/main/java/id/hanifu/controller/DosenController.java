/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.controller;

import id.hanifu.dao.DosenDAO;
import id.hanifu.model.Dosen;

import javax.swing.*;
import java.util.List;

public class DosenController {
    private DosenDAO dao = new DosenDAO();

    public List<Dosen> getAll() {
        return dao.findAll();
    }

    public List<Dosen> search(String keyword) {
        return dao.search(keyword);
    }

    public boolean save(Dosen d) {
        if (!validate(d)) return false;
        if (d.getId() > 0) {
            return dao.update(d);
        } else {
            return dao.insert(d);
        }
    }

    public boolean delete(int id) {
        return dao.delete(id);
    }

    public Dosen findById(int id) {
        return dao.findById(id);
    }

    private boolean validate(Dosen d) {
        if (d.getNip() == null || d.getNip().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "NIP tidak boleh kosong!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (d.getNama() == null || d.getNama().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nama tidak boleh kosong!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (d.getJurusan() == null || d.getJurusan().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Jurusan tidak boleh kosong!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
