/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.view;

import id.hanifu.model.Mahasiswa;

import javax.swing.*;
import java.awt.*;

public class MahasiswaFormDialog extends JDialog {
    private JTextField txtNim;
    private JTextField txtNama;
    private JTextArea txtAlamat;
    private JTextField txtNoTelp;
    private JTextField txtEmail;
    private JTextField txtJurusan;
    private JSpinner spnAngkatan;
    private JComboBox<String> cmbStatus;
    private JButton btnSimpan;
    private JButton btnBatal;
    private boolean saved = false;

    public MahasiswaFormDialog(JFrame parent, String title, Mahasiswa m) {
        super(parent, title, true);
        setSize(450, 400);
        setLocationRelativeTo(parent);
        initComponents();

        if (m != null) {
            txtNim.setText(m.getNim());
            txtNama.setText(m.getNama());
            txtAlamat.setText(m.getAlamat());
            txtNoTelp.setText(m.getNoTelp());
            txtEmail.setText(m.getEmail());
            txtJurusan.setText(m.getJurusan());
            spnAngkatan.setValue(m.getAngkatan());
            cmbStatus.setSelectedItem(m.getStatus());
        }

        btnSimpan.addActionListener(e -> {
            if (txtNim.getText().trim().isEmpty() || txtNama.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "NIM dan Nama wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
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
        panel.add(new JLabel("NIM:"), gbc);
        txtNim = new JTextField(20);
        gbc.gridx = 1;
        panel.add(txtNim, gbc);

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
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Angkatan:"), gbc);
        spnAngkatan = new JSpinner(new SpinnerNumberModel(2024, 2000, 2030, 1));
        gbc.gridx = 1;
        panel.add(spnAngkatan, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Status:"), gbc);
        cmbStatus = new JComboBox<>(new String[]{"aktif", "cuti", "lulus", "keluar"});
        gbc.gridx = 1;
        panel.add(cmbStatus, gbc);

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

    public Mahasiswa getMahasiswa() {
        if (!saved) return null;
        Mahasiswa m = new Mahasiswa();
        m.setNim(txtNim.getText().trim());
        m.setNama(txtNama.getText().trim());
        m.setAlamat(txtAlamat.getText().trim());
        m.setNoTelp(txtNoTelp.getText().trim());
        m.setEmail(txtEmail.getText().trim());
        m.setJurusan(txtJurusan.getText().trim());
        m.setAngkatan((Integer) spnAngkatan.getValue());
        m.setStatus((String) cmbStatus.getSelectedItem());
        return m;
    }

    public boolean isSaved() { return saved; }
}
