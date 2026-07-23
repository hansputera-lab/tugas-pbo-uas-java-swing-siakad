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

import java.sql.SQLException;

public class LoginController {
    private static User currentUser;
    private static String lastError = "";

    public User login(String username, String password) {
        UserDAO dao = new UserDAO();
        try {
            User user = dao.authenticate(username, password);
            if (user != null) {
                currentUser = user;
                lastError = "";
            } else {
                lastError = "Username atau Password salah!";
            }
            return user;
        } catch (SQLException e) {
            lastError = "Gagal terhubung ke database: " + e.getMessage();
            return null;
        }
    }

    public void logout() {
        currentUser = null;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    public static String getLastError() {
        return lastError;
    }
}
