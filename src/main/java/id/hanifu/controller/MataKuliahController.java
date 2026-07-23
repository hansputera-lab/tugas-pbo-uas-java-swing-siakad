/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.controller;

import id.hanifu.dao.MataKuliahDAO;
import id.hanifu.model.MataKuliah;

import javax.swing.*;
import java.util.List;

public class MataKuliahController {
    private MataKuliahDAO dao = new MataKuliahDAO();

    public List<MataKuliah> getAll() {
        return dao.findAll();
    }

    public List<MataKuliah> search(String keyword) {
        return dao.search(keyword);
    }

    public boolean save(MataKuliah mk) {
        if (!validate(mk)) return false;
        if (mk.getId() > 0) {
            return dao.update(mk);
        } else {
            return dao.insert(mk);
        }
    }

    public boolean delete(int id) {
        return dao.delete(id);
    }

    public MataKuliah findById(int id) {
        return dao.findById(id);
    }

    private boolean validate(MataKuliah mk) {
        if (mk.getKodeMk() == null || mk.getKodeMk().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Kode MK tidak boleh kosong!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (mk.getNamaMk() == null || mk.getNamaMk().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nama MK tidak boleh kosong!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (mk.getSks() <= 0) {
            JOptionPane.showMessageDialog(null, "SKS tidak valid!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (mk.getSemester() <= 0) {
            JOptionPane.showMessageDialog(null, "Semester tidak valid!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
