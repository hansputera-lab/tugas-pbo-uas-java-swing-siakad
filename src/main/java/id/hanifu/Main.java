/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu;

import id.hanifu.config.DatabaseConnection;
import id.hanifu.view.LoginFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            if (!DatabaseConnection.testConnection()) {
                JOptionPane.showMessageDialog(null,
                        "Gagal terhubung ke database!\n\n" +
                        "Pastikan MariaDB sudah berjalan.\n" +
                        "Jalankan: docker compose up -d\n\n" +
                        "Detail error:\n" + DatabaseConnection.getLastError(),
                        "Koneksi Database Gagal",
                        JOptionPane.ERROR_MESSAGE);
                System.exit(1);
                return;
            }

            new LoginFrame().setVisible(true);
        });
    }
}
