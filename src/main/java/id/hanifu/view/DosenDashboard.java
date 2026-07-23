/*
 * Copyright (c) 2026 Hanif Dwy Putra S (10125905)
 * Universitas Komputer Indonesia
 *
 * SIAKAD - Sistem Informasi Akademik
 * Pemrograman Berorientasi Objek (PBO)
 * Dosen Pengampu: Donny Reza
 */


package id.hanifu.view;

import id.hanifu.controller.*;
import id.hanifu.dao.NilaiDAO;
import id.hanifu.model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DosenDashboard extends JFrame {
    private Dosen dosen;
    private KelasController kelasController;
    private NilaiController nilaiController;
    private MahasiswaController mahasiswaController;
    private JTabbedPane tabbedPane;

    public DosenDashboard(Dosen dosen) {
        this.dosen = dosen;
        kelasController = new KelasController();
        nilaiController = new NilaiController();
        mahasiswaController = new MahasiswaController();

        initComponents();
        setTitle("SIAKAD - Dosen Dashboard (" + dosen.getNama() + ")");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setJMenuBar(createMenuBar());
    }

    private void initComponents() {
        JLabel lblInfo = new JLabel("Selamat datang, " + dosen.getNama() + " (" + dosen.getNip() + ")");
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> logout());

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        topPanel.add(lblInfo, BorderLayout.WEST);
        topPanel.add(btnLogout, BorderLayout.EAST);

        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Jadwal Mengajar", createJadwalPanel());
        tabbedPane.addTab("Input Nilai", createInputNilaiPanel());

        add(topPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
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

    private void logout() {
        new LoginController().logout();
        new LoginFrame().setVisible(true);
        dispose();
    }

    private JPanel createJadwalPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Kode Kelas", "Mata Kuliah", "SKS", "Semester", "Hari", "Jam", "Ruang", "Jml Mhs"}, 0);
        JTable table = new JTable(model);
        JButton btnRefresh = new JButton("Refresh");

        panel.add(btnRefresh, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        loadJadwal(model);

        btnRefresh.addActionListener(e -> loadJadwal(model));

        return panel;
    }

    private void loadJadwal(DefaultTableModel model) {
        model.setRowCount(0);
        List<KelasInfo> list = kelasController.getKelasByDosen(dosen.getId());
        for (KelasInfo ki : list) {
            int jml = kelasController.getJumlahMahasiswaDiKelas(ki.getId());
            String jam = ki.getJamMulai() + " - " + ki.getJamSelesai();
            model.addRow(new Object[]{
                    ki.getKodeKelas(), ki.getNamaMk(), ki.getSks(),
                    ki.getSemester(), ki.getHari(), jam, ki.getRuang(), jml
            });
        }
    }

    private JPanel createInputNilaiPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Pilih Kelas:"));
        JComboBox<String> cmbKelas = new JComboBox<>();
        topPanel.add(cmbKelas);
        JButton btnLoad = new JButton("Tampilkan");
        topPanel.add(btnLoad);

        String[] colNames = {"ID Mhs", "NIM", "Nama Mahasiswa", "Tugas", "UTS", "UAS", "Akhir", "Huruf"};
        DefaultTableModel model = new DefaultTableModel(colNames, 0);
        JTable table = new JTable(model);
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        table.getColumnModel().getColumn(0).setWidth(0);

        JButton btnSimpan = new JButton("Simpan Semua");
        JButton btnHitungOtomatis = new JButton("Hitung Otomatis");

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.add(btnHitungOtomatis);
        bottomPanel.add(btnSimpan);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        loadKelasCombo(cmbKelas);

        btnLoad.addActionListener(e -> {
            int idx = cmbKelas.getSelectedIndex();
            if (idx < 0) return;
            String selected = (String) cmbKelas.getSelectedItem();
            int idKelas = Integer.parseInt(selected.split(" - ")[0]);
            loadNilai(model, idKelas);
        });

        btnHitungOtomatis.addActionListener(e -> {
            for (int i = 0; i < model.getRowCount(); i++) {
                try {
                    double tugas = Double.parseDouble(model.getValueAt(i, 3).toString());
                    double uts = Double.parseDouble(model.getValueAt(i, 4).toString());
                    double uas = Double.parseDouble(model.getValueAt(i, 5).toString());
                    double akhir = (tugas * 0.2) + (uts * 0.35) + (uas * 0.45);
                    akhir = Math.round(akhir * 100.0) / 100.0;
                    model.setValueAt(akhir, i, 6);
                    model.setValueAt(NilaiDAO.hitungHuruf(akhir), i, 7);
                } catch (Exception ex) {
                    // skip
                }
            }
        });

        btnSimpan.addActionListener(e -> {
            int idx = cmbKelas.getSelectedIndex();
            if (idx < 0) return;
            String selected = (String) cmbKelas.getSelectedItem();
            int idKelas = Integer.parseInt(selected.split(" - ")[0]);
            java.util.List<Nilai> nilaiList = new java.util.ArrayList<>();
            for (int i = 0; i < model.getRowCount(); i++) {
                Nilai n = new Nilai();
                n.setIdKelas(idKelas);
                try {
                    n.setIdMahasiswa(Integer.parseInt(model.getValueAt(i, 0).toString()));
                    n.setTugas(Double.parseDouble(model.getValueAt(i, 3).toString()));
                    n.setUts(Double.parseDouble(model.getValueAt(i, 4).toString()));
                    n.setUas(Double.parseDouble(model.getValueAt(i, 5).toString()));
                    double akhir = (n.getTugas() * 0.2) + (n.getUts() * 0.35) + (n.getUas() * 0.45);
                    n.setAkhir(Math.round(akhir * 100.0) / 100.0);
                    n.setHuruf(NilaiDAO.hitungHuruf(n.getAkhir()));
                    nilaiList.add(n);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Data nilai baris " + (i+1) + " tidak valid!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            nilaiController.saveBulk(nilaiList);
            loadNilai(model, idKelas);
        });

        return panel;
    }

    private void loadKelasCombo(JComboBox<String> cmb) {
        cmb.removeAllItems();
        List<KelasInfo> list = kelasController.getKelasByDosen(dosen.getId());
        for (KelasInfo ki : list) {
            cmb.addItem(ki.getId() + " - " + ki.getKodeKelas() + " (" + ki.getNamaMk() + ")");
        }
    }

    private void loadNilai(DefaultTableModel model, int idKelas) {
        model.setRowCount(0);
        NilaiDAO dao = new NilaiDAO();
        List<Object[]> rows = dao.findNilaiByKelasWithMahasiswa(idKelas);
        for (Object[] row : rows) {
            model.addRow(new Object[]{
                    row[0], row[1], row[2], row[4], row[5], row[6], row[7], row[8]
            });
        }
    }
}
