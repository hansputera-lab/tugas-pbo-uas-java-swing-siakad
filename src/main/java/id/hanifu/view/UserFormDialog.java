/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.view;

import id.hanifu.model.User;

import javax.swing.*;
import java.awt.*;

public class UserFormDialog extends JDialog {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole;
    private JSpinner spnIdReferensi;
    private JButton btnSimpan;
    private JButton btnBatal;
    private boolean saved = false;
    private boolean isEdit;

    public UserFormDialog(JFrame parent, String title, User user) {
        super(parent, title, true);
        setSize(400, 280);
        setLocationRelativeTo(parent);
        isEdit = (user != null && user.getId() > 0);
        initComponents();

        if (user != null) {
            txtUsername.setText(user.getUsername());
            cmbRole.setSelectedItem(user.getRole());
            if (user.getIdReferensi() > 0) {
                spnIdReferensi.setValue(user.getIdReferensi());
            }
            if (isEdit) {
                txtPassword.setEnabled(false);
            }
        }

        btnSimpan.addActionListener(e -> {
            if (txtUsername.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!isEdit && txtPassword.getPassword().length == 0) {
                JOptionPane.showMessageDialog(this, "Password wajib diisi untuk user baru!", "Validasi", JOptionPane.WARNING_MESSAGE);
                return;
            }
            saved = true;
            dispose();
        });

        btnBatal.addActionListener(e -> {
            saved = false;
            dispose();
        });
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 5, 3, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Username:"), gbc);
        txtUsername = new JTextField(15);
        gbc.gridx = 1;
        panel.add(txtUsername, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Password:"), gbc);
        txtPassword = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(txtPassword, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Role:"), gbc);
        cmbRole = new JComboBox<>(new String[]{"admin", "dosen", "mahasiswa"});
        gbc.gridx = 1;
        panel.add(cmbRole, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("ID Referensi:"), gbc);
        spnIdReferensi = new JSpinner(new SpinnerNumberModel(0, 0, 9999, 1));
        gbc.gridx = 1;
        panel.add(spnIdReferensi, gbc);

        row++;
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnSimpan = new JButton("Simpan");
        btnBatal = new JButton("Batal");
        btnPanel.add(btnSimpan);
        btnPanel.add(btnBatal);

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        panel.add(btnPanel, gbc);

        add(panel);
    }

    public User getUser() {
        if (!saved) return null;
        User u = new User();
        u.setUsername(txtUsername.getText().trim());
        u.setRole((String) cmbRole.getSelectedItem());
        u.setIdReferensi((Integer) spnIdReferensi.getValue());
        return u;
    }

    public String getPassword() {
        return new String(txtPassword.getPassword());
    }

    public boolean isSaved() { return saved; }
}
