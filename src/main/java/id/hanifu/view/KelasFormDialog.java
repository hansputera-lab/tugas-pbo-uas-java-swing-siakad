/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.view;

import id.hanifu.dao.DosenDAO;
import id.hanifu.dao.MataKuliahDAO;
import id.hanifu.model.Dosen;
import id.hanifu.model.KelasInfo;
import id.hanifu.model.MataKuliah;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class KelasFormDialog extends JDialog {
    private JTextField txtKodeKelas;
    private JComboBox<MataKuliahItem> cmbMataKuliah;
    private JComboBox<DosenItem> cmbDosen;
    private JSpinner spnSemester;
    private JTextField txtTahunAjaran;
    private JComboBox<String> cmbHari;
    private JSpinner spnJamMulai;
    private JSpinner spnJamSelesai;
    private JTextField txtRuang;
    private JSpinner spnKuota;
    private JButton btnSimpan;
    private JButton btnBatal;
    private boolean saved = false;

    public KelasFormDialog(JFrame parent, String title, KelasInfo ki) {
        super(parent, title, true);
        setSize(520, 460);
        setLocationRelativeTo(parent);
        initComponents();

        if (ki != null) {
            txtKodeKelas.setText(ki.getKodeKelas());
            selectComboItem(cmbMataKuliah, ki.getIdMataKuliah());
            selectComboItem(cmbDosen, ki.getIdDosen());
            spnSemester.setValue(ki.getSemester());
            txtTahunAjaran.setText(ki.getTahunAjaran());
            cmbHari.setSelectedItem(ki.getHari());
            spnJamMulai.setValue(toDate(ki.getJamMulai()));
            spnJamSelesai.setValue(toDate(ki.getJamSelesai()));
            txtRuang.setText(ki.getRuang());
            spnKuota.setValue(ki.getKuota());
        }

        btnSimpan.addActionListener(e -> {
            if (txtKodeKelas.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Kode kelas wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (toLocalTime(spnJamMulai.getValue()).isAfter(toLocalTime(spnJamSelesai.getValue()))) {
                JOptionPane.showMessageDialog(this, "Jam selesai harus setelah jam mulai!", "Validasi", JOptionPane.WARNING_MESSAGE);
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
        gbc.insets = new Insets(4, 5, 4, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Kode Kelas:"), gbc);
        txtKodeKelas = new JTextField(15);
        gbc.gridx = 1;
        panel.add(txtKodeKelas, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Mata Kuliah:"), gbc);
        cmbMataKuliah = new JComboBox<>();
        loadMataKuliah();
        gbc.gridx = 1;
        panel.add(cmbMataKuliah, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Dosen:"), gbc);
        cmbDosen = new JComboBox<>();
        loadDosen();
        gbc.gridx = 1;
        panel.add(cmbDosen, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Semester:"), gbc);
        spnSemester = new JSpinner(new SpinnerNumberModel(1, 1, 14, 1));
        gbc.gridx = 1;
        panel.add(spnSemester, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Tahun Ajaran:"), gbc);
        txtTahunAjaran = new JTextField(15);
        gbc.gridx = 1;
        panel.add(txtTahunAjaran, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Hari:"), gbc);
        cmbHari = new JComboBox<>(new String[]{"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"});
        gbc.gridx = 1;
        panel.add(cmbHari, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Jam Mulai:"), gbc);
        spnJamMulai = createTimeSpinner();
        gbc.gridx = 1;
        panel.add(spnJamMulai, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Jam Selesai:"), gbc);
        spnJamSelesai = createTimeSpinner();
        gbc.gridx = 1;
        panel.add(spnJamSelesai, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Ruang:"), gbc);
        txtRuang = new JTextField(15);
        gbc.gridx = 1;
        panel.add(txtRuang, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Kuota:"), gbc);
        spnKuota = new JSpinner(new SpinnerNumberModel(40, 1, 200, 1));
        gbc.gridx = 1;
        panel.add(spnKuota, gbc);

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

    private JSpinner createTimeSpinner() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 7);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);

        SpinnerDateModel model = new SpinnerDateModel(cal.getTime(), null, null, Calendar.MINUTE);
        JSpinner spinner = new JSpinner(model);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(spinner, "HH:mm");
        spinner.setEditor(editor);
        spinner.setPreferredSize(new Dimension(100, 26));
        return spinner;
    }

    private Date toDate(LocalTime lt) {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, lt.getHour());
        cal.set(Calendar.MINUTE, lt.getMinute());
        cal.set(Calendar.SECOND, 0);
        return cal.getTime();
    }

    private LocalTime toLocalTime(Object value) {
        if (value instanceof Date) {
            return ((Date) value).toInstant().atZone(ZoneId.systemDefault()).toLocalTime();
        }
        return LocalTime.of(7, 0);
    }

    private void loadMataKuliah() {
        MataKuliahDAO dao = new MataKuliahDAO();
        List<MataKuliah> list = dao.findAll();
        for (MataKuliah mk : list) {
            cmbMataKuliah.addItem(new MataKuliahItem(mk));
        }
    }

    private void loadDosen() {
        DosenDAO dao = new DosenDAO();
        List<Dosen> list = dao.findAll();
        for (Dosen d : list) {
            cmbDosen.addItem(new DosenItem(d));
        }
    }

    private void selectComboItem(JComboBox<? extends HasId> cmb, int id) {
        for (int i = 0; i < cmb.getItemCount(); i++) {
            if (cmb.getItemAt(i).getId() == id) {
                cmb.setSelectedIndex(i);
                break;
            }
        }
    }

    public KelasInfo getKelasInfo() {
        if (!saved) return null;
        KelasInfo ki = new KelasInfo();
        ki.setKodeKelas(txtKodeKelas.getText().trim());
        MataKuliahItem mkItem = (MataKuliahItem) cmbMataKuliah.getSelectedItem();
        if (mkItem != null) ki.setIdMataKuliah(mkItem.getId());
        DosenItem dItem = (DosenItem) cmbDosen.getSelectedItem();
        if (dItem != null) ki.setIdDosen(dItem.getId());
        ki.setSemester((Integer) spnSemester.getValue());
        ki.setTahunAjaran(txtTahunAjaran.getText().trim());
        ki.setHari((String) cmbHari.getSelectedItem());
        ki.setJamMulai(toLocalTime(spnJamMulai.getValue()));
        ki.setJamSelesai(toLocalTime(spnJamSelesai.getValue()));
        ki.setRuang(txtRuang.getText().trim());
        ki.setKuota((Integer) spnKuota.getValue());
        return ki;
    }

    public boolean isSaved() { return saved; }

    interface HasId { int getId(); }

    static class MataKuliahItem implements HasId {
        MataKuliah mk;
        MataKuliahItem(MataKuliah mk) { this.mk = mk; }
        public int getId() { return mk.getId(); }
        public String toString() { return mk.getKodeMk() + " - " + mk.getNamaMk(); }
    }

    static class DosenItem implements HasId {
        Dosen d;
        DosenItem(Dosen d) { this.d = d; }
        public int getId() { return d.getId(); }
        public String toString() { return d.getNip() + " - " + d.getNama(); }
    }
}
