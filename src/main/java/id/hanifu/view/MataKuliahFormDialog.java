/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.view;

import id.hanifu.model.MataKuliah;

import javax.swing.*;
import java.awt.*;

public class MataKuliahFormDialog extends JDialog {
    private JTextField txtKodeMk;
    private JTextField txtNamaMk;
    private JSpinner spnSks;
    private JSpinner spnSemester;
    private JTextField txtJurusan;
    private JButton btnSimpan;
    private JButton btnBatal;
    private boolean saved = false;

    public MataKuliahFormDialog(JFrame parent, String title, MataKuliah mk) {
        super(parent, title, true);
        setSize(400, 300);
        setLocationRelativeTo(parent);
        initComponents();

        if (mk != null) {
            txtKodeMk.setText(mk.getKodeMk());
            txtNamaMk.setText(mk.getNamaMk());
            spnSks.setValue(mk.getSks());
            spnSemester.setValue(mk.getSemester());
            txtJurusan.setText(mk.getJurusan());
        }

        btnSimpan.addActionListener(e -> {
            if (txtKodeMk.getText().trim().isEmpty() || txtNamaMk.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Kode MK dan Nama MK wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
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
        panel.add(new JLabel("Kode MK:"), gbc);
        txtKodeMk = new JTextField(15);
        gbc.gridx = 1;
        panel.add(txtKodeMk, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Nama MK:"), gbc);
        txtNamaMk = new JTextField(15);
        gbc.gridx = 1;
        panel.add(txtNamaMk, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("SKS:"), gbc);
        spnSks = new JSpinner(new SpinnerNumberModel(3, 1, 6, 1));
        gbc.gridx = 1;
        panel.add(spnSks, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Semester:"), gbc);
        spnSemester = new JSpinner(new SpinnerNumberModel(1, 1, 14, 1));
        gbc.gridx = 1;
        panel.add(spnSemester, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Jurusan:"), gbc);
        txtJurusan = new JTextField(15);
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

    public MataKuliah getMataKuliah() {
        if (!saved) return null;
        MataKuliah mk = new MataKuliah();
        mk.setKodeMk(txtKodeMk.getText().trim());
        mk.setNamaMk(txtNamaMk.getText().trim());
        mk.setSks((Integer) spnSks.getValue());
        mk.setSemester((Integer) spnSemester.getValue());
        mk.setJurusan(txtJurusan.getText().trim());
        return mk;
    }

    public boolean isSaved() { return saved; }
}
