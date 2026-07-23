/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.view;

import id.hanifu.model.Dosen;

import javax.swing.*;
import java.awt.*;

public class DosenFormDialog extends JDialog {
    private JTextField txtNip;
    private JTextField txtNama;
    private JTextArea txtAlamat;
    private JTextField txtNoTelp;
    private JTextField txtEmail;
    private JTextField txtJurusan;
    private JButton btnSimpan;
    private JButton btnBatal;
    private boolean saved = false;

    public DosenFormDialog(JFrame parent, String title, Dosen d) {
        super(parent, title, true);
        setSize(450, 380);
        setLocationRelativeTo(parent);
        initComponents();

        if (d != null) {
            txtNip.setText(d.getNip());
            txtNama.setText(d.getNama());
            txtAlamat.setText(d.getAlamat());
            txtNoTelp.setText(d.getNoTelp());
            txtEmail.setText(d.getEmail());
            txtJurusan.setText(d.getJurusan());
        }

        btnSimpan.addActionListener(e -> {
            if (txtNip.getText().trim().isEmpty() || txtNama.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "NIP dan Nama wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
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
        panel.add(new JLabel("NIP:"), gbc);
        txtNip = new JTextField(20);
        gbc.gridx = 1;
        panel.add(txtNip, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Nama:"), gbc);
        txtNama = new JTextField(20);
        gbc.gridx = 1;
        panel.add(txtNama, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Alamat:"), gbc);
        txtAlamat = new JTextArea(3, 20);
        JScrollPane spAlamat = new JScrollPane(txtAlamat);
        gbc.gridx = 1;
        panel.add(spAlamat, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("No. Telp:"), gbc);
        txtNoTelp = new JTextField(20);
        gbc.gridx = 1;
        panel.add(txtNoTelp, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Email:"), gbc);
        txtEmail = new JTextField(20);
        gbc.gridx = 1;
        panel.add(txtEmail, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Jurusan:"), gbc);
        txtJurusan = new JTextField(20);
        gbc.gridx = 1;
        panel.add(txtJurusan, gbc);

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

    public Dosen getDosen() {
        if (!saved) return null;
        Dosen d = new Dosen();
        d.setNip(txtNip.getText().trim());
        d.setNama(txtNama.getText().trim());
        d.setAlamat(txtAlamat.getText().trim());
        d.setNoTelp(txtNoTelp.getText().trim());
        d.setEmail(txtEmail.getText().trim());
        d.setJurusan(txtJurusan.getText().trim());
        return d;
    }

    public boolean isSaved() { return saved; }
}
