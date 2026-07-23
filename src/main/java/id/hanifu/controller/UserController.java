/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.controller;

import id.hanifu.dao.UserDAO;
import id.hanifu.model.User;

import javax.swing.*;
import java.util.List;

public class UserController {
    private UserDAO dao = new UserDAO();

    public List<User> getAll() {
        return dao.findAll();
    }

    public boolean save(User user, String plainPassword) {
        if (!validate(user, plainPassword)) return false;
        if (user.getId() > 0) {
            return dao.update(user);
        } else {
            return dao.insert(user, plainPassword);
        }
    }

    public boolean delete(int id) {
        if (id == LoginController.getCurrentUser().getId()) {
            JOptionPane.showMessageDialog(null, "Tidak bisa menghapus akun sendiri!", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return dao.delete(id);
    }

    public User findById(int id) {
        return dao.findById(id);
    }

    private boolean validate(User user, String password) {
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Username tidak boleh kosong!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (user.getId() <= 0 && (password == null || password.isEmpty())) {
            JOptionPane.showMessageDialog(null, "Password harus diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (user.getRole() == null || user.getRole().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Role harus dipilih!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
