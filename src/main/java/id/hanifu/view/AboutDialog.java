/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */

package id.hanifu.view;

import javax.swing.*;
import java.awt.*;

public class AboutDialog extends JDialog {

    public AboutDialog(JFrame parent) {
        super(parent, "Tentang Aplikasi", true);
        setSize(520, 340);
        setLocationRelativeTo(parent);
        setResizable(true);
        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(24, 28, 20, 28));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 2, 0);
        JLabel lblTitle = new JLabel("SIAKAD - Sistem Informasi Akademik", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 17));
        panel.add(lblTitle, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 16, 0);
        JLabel lblVersion = new JLabel("Version 1.0.0", SwingConstants.CENTER);
        lblVersion.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblVersion.setForeground(Color.GRAY);
        panel.add(lblVersion, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(0, 0, 8, 0);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 8, 0);
        JLabel lblDesc = new JLabel("<html><div style='width: 440px; text-align: center; line-height: 1.5;'>" +
            "Tugas Mata Kuliah Pemrograman Berorientasi Objek (PBO) untuk pemenuhan UAS " +
            "oleh <b>Hanif Dwy Putra S (NIM: 10125905)</b> dari " +
            "<b>Universitas Komputer Indonesia</b>. " +
            "Pengampu <b>Donny Reza, M.Kom</b>." +
            "</div></html>");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        panel.add(lblDesc, gbc);

        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 4, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        JButton btnTutup = new JButton("Tutup");
        btnTutup.addActionListener(e -> dispose());
        panel.add(btnTutup, gbc);

        gbc.gridy = 5;
        gbc.insets = new Insets(4, 0, 0, 0);
        JLabel lblCopyright = new JLabel("\u00A9 2026 Hanif Dwy Putra S", SwingConstants.CENTER);
        lblCopyright.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lblCopyright.setForeground(Color.GRAY);
        panel.add(lblCopyright, gbc);

        add(panel);
    }
}
