/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.view;

import id.hanifu.controller.LoginController;
import id.hanifu.model.Dosen;
import id.hanifu.model.Mahasiswa;
import id.hanifu.model.User;
import id.hanifu.dao.DosenDAO;
import id.hanifu.dao.MahasiswaDAO;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnExit;
    private LoginController loginController;

    public LoginFrame() {
        loginController = new LoginController();
        initComponents();
        setTitle("SIAKAD - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);
        setJMenuBar(createMenuBar());
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("SISTEM INFORMASI AKADEMIK", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitle, gbc);

        gbc.gridwidth = 1;

        JLabel lblUsername = new JLabel("Username:");
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(lblUsername, gbc);

        txtUsername = new JTextField(20);
        gbc.gridx = 1; gbc.gridy = 1;
        panel.add(txtUsername, gbc);

        JLabel lblPassword = new JLabel("Password:");
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(lblPassword, gbc);

        txtPassword = new JPasswordField(20);
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(txtPassword, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnLogin = new JButton("Login");
        btnExit = new JButton("Exit");
        buttonPanel.add(btnLogin);
        buttonPanel.add(btnExit);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        btnLogin.addActionListener(e -> doLogin());
        btnExit.addActionListener(e -> System.exit(0));
        txtPassword.addActionListener(e -> doLogin());

        add(panel);
    }

    private JMenuBar createMenuBar() {
        JMenuBar mb = new JMenuBar();
        JMenu mnHelp = new JMenu("Help");
        JMenuItem miAbout = new JMenuItem("Tentang Aplikasi");
        miAbout.addActionListener(e -> new AboutDialog(this).setVisible(true));
        mnHelp.add(miAbout);
        mb.add(mnHelp);
        return mb;
    }

    private void doLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan Password harus diisi!", "Login Gagal", JOptionPane.WARNING_MESSAGE);
            return;
        }

        User user = loginController.login(username, password);
        if (user != null) {
            JOptionPane.showMessageDialog(this, "Login berhasil sebagai " + user.getRole(), "Sukses", JOptionPane.INFORMATION_MESSAGE);
            openDashboard(user);
        } else {
            String error = LoginController.getLastError();
            if (error != null && error.contains("database")) {
                JOptionPane.showMessageDialog(this,
                        "Gagal terhubung ke database!\n\n" +
                        "Pastikan MariaDB sudah berjalan.\n" +
                        "Jalankan: docker compose up -d\n\n" +
                        "Detail: " + error,
                        "Koneksi Database Gagal",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, error != null ? error : "Username atau Password salah!", "Login Gagal", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void openDashboard(User user) {
        switch (user.getRole()) {
            case "admin":
                new AdminDashboard().setVisible(true);
                break;
            case "dosen":
                DosenDAO dosenDao = new DosenDAO();
                Dosen dosen = dosenDao.findById(user.getIdReferensi());
                new DosenDashboard(dosen).setVisible(true);
                break;
            case "mahasiswa":
                MahasiswaDAO mhsDao = new MahasiswaDAO();
                Mahasiswa mahasiswa = mhsDao.findById(user.getIdReferensi());
                new MahasiswaDashboard(mahasiswa).setVisible(true);
                break;
        }
        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new LoginFrame().setVisible(true);
        });
    }
}
