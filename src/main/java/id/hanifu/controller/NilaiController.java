/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.controller;

import id.hanifu.dao.NilaiDAO;
import id.hanifu.model.Nilai;

import javax.swing.*;
import java.util.List;

public class NilaiController {
    private NilaiDAO dao = new NilaiDAO();

    public List<Nilai> getNilaiByKelas(int idKelas) {
        return dao.findByKelas(idKelas);
    }

    public List<Nilai> getNilaiByMahasiswa(int idMahasiswa) {
        return dao.findByMahasiswa(idMahasiswa);
    }

    public boolean saveNilai(Nilai n) {
        double akhir = NilaiDAO.hitungAkhir(n.getTugas(), n.getUts(), n.getUas());
        n.setAkhir(Math.round(akhir * 100.0) / 100.0);
        n.setHuruf(NilaiDAO.hitungHuruf(n.getAkhir()));
        return dao.insertOrUpdate(n);
    }

    public void saveBulk(List<Nilai> nilaiList) {
        int success = 0;
        for (Nilai n : nilaiList) {
            double akhir = NilaiDAO.hitungAkhir(n.getTugas(), n.getUts(), n.getUas());
            n.setAkhir(Math.round(akhir * 100.0) / 100.0);
            n.setHuruf(NilaiDAO.hitungHuruf(n.getAkhir()));
            if (dao.insertOrUpdate(n)) {
                success++;
            }
        }
        JOptionPane.showMessageDialog(null,
                success + " dari " + nilaiList.size() + " nilai berhasil disimpan.",
                "Simpan Nilai", JOptionPane.INFORMATION_MESSAGE);
    }
}
