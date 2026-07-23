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
import id.hanifu.model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalTime;
import java.util.List;

public class AdminDashboard extends JFrame {
    private JTabbedPane tabbedPane;
    private JLabel lblUserInfo;

    private MahasiswaController mahasiswaController;
    private DosenController dosenController;
    private MataKuliahController mkController;
    private KelasController kelasController;
    private UserController userController;

    public AdminDashboard() {
        mahasiswaController = new MahasiswaController();
        dosenController = new DosenController();
        mkController = new MataKuliahController();
        kelasController = new KelasController();
        userController = new UserController();

        initComponents();
        setTitle("SIAKAD - Admin Dashboard");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setJMenuBar(createMenuBar());
    }

    private void initComponents() {
        User user = LoginController.getCurrentUser();
        lblUserInfo = new JLabel("Selamat datang, Admin | ");
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> logout());

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        topPanel.add(lblUserInfo, BorderLayout.WEST);
        topPanel.add(btnLogout, BorderLayout.EAST);

        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Mahasiswa", createMahasiswaPanel());
        tabbedPane.addTab("Dosen", createDosenPanel());
        tabbedPane.addTab("Mata Kuliah", createMataKuliahPanel());
        tabbedPane.addTab("Kelas / Jadwal", createKelasPanel());
        tabbedPane.addTab("Kelola User", createUserPanel());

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

    // ---- MAHASISWA TAB ----
    private JPanel createMahasiswaPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "NIM", "Nama", "Jurusan", "Angkatan", "Status"}, 0);
        JTable table = new JTable(model);
        JTextField txtSearch = new JTextField(20);
        JButton btnSearch = new JButton("Cari");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnTambah = new JButton("Tambah");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Cari:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnRefresh);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.add(btnTambah);
        btnPanel.add(btnEdit);
        btnPanel.add(btnHapus);

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        loadMahasiswa(model, "");

        btnSearch.addActionListener(e -> loadMahasiswa(model, txtSearch.getText().trim()));
        btnRefresh.addActionListener(e -> { txtSearch.setText(""); loadMahasiswa(model, ""); });
        txtSearch.addActionListener(e -> loadMahasiswa(model, txtSearch.getText().trim()));

        btnTambah.addActionListener(e -> {
            MahasiswaFormDialog dlg = new MahasiswaFormDialog(this, "Tambah Mahasiswa", null);
            dlg.setVisible(true);
            if (dlg.isSaved()) {
                Mahasiswa m = dlg.getMahasiswa();
                if (mahasiswaController.save(m)) {
                    JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
                    loadMahasiswa(model, "");
                }
            }
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang akan diedit!"); return; }
            int id = (int) model.getValueAt(row, 0);
            Mahasiswa m = mahasiswaController.findById(id);
            if (m != null) {
                MahasiswaFormDialog dlg = new MahasiswaFormDialog(this, "Edit Mahasiswa", m);
                dlg.setVisible(true);
                if (dlg.isSaved()) {
                    Mahasiswa updated = dlg.getMahasiswa();
                    updated.setId(id);
                    if (mahasiswaController.save(updated)) {
                        JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
                        loadMahasiswa(model, "");
                    }
                }
            }
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!"); return; }
            int id = (int) model.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Yakin akan menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (mahasiswaController.delete(id)) {
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                    loadMahasiswa(model, "");
                }
            }
        });

        return panel;
    }

    private void loadMahasiswa(DefaultTableModel model, String keyword) {
        model.setRowCount(0);
        List<Mahasiswa> list = keyword.isEmpty() ? mahasiswaController.getAll() : mahasiswaController.search(keyword);
        for (Mahasiswa m : list) {
            model.addRow(new Object[]{m.getId(), m.getNim(), m.getNama(), m.getJurusan(), m.getAngkatan(), m.getStatus()});
        }
    }

    // ---- DOSEN TAB ----
    private JPanel createDosenPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "NIP", "Nama", "Jurusan", "No. Telp", "Email"}, 0);
        JTable table = new JTable(model);
        JTextField txtSearch = new JTextField(20);
        JButton btnSearch = new JButton("Cari");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnTambah = new JButton("Tambah");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Cari:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnRefresh);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.add(btnTambah);
        btnPanel.add(btnEdit);
        btnPanel.add(btnHapus);

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        loadDosen(model, "");

        btnSearch.addActionListener(e -> loadDosen(model, txtSearch.getText().trim()));
        btnRefresh.addActionListener(e -> { txtSearch.setText(""); loadDosen(model, ""); });
        txtSearch.addActionListener(e -> loadDosen(model, txtSearch.getText().trim()));

        btnTambah.addActionListener(e -> {
            DosenFormDialog dlg = new DosenFormDialog(this, "Tambah Dosen", null);
            dlg.setVisible(true);
            if (dlg.isSaved()) {
                Dosen d = dlg.getDosen();
                if (dosenController.save(d)) {
                    JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
                    loadDosen(model, "");
                }
            }
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang akan diedit!"); return; }
            int id = (int) model.getValueAt(row, 0);
            Dosen d = dosenController.findById(id);
            if (d != null) {
                DosenFormDialog dlg = new DosenFormDialog(this, "Edit Dosen", d);
                dlg.setVisible(true);
                if (dlg.isSaved()) {
                    Dosen updated = dlg.getDosen();
                    updated.setId(id);
                    if (dosenController.save(updated)) {
                        JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
                        loadDosen(model, "");
                    }
                }
            }
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!"); return; }
            int id = (int) model.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Yakin akan menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (dosenController.delete(id)) {
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                    loadDosen(model, "");
                }
            }
        });

        return panel;
    }

    private void loadDosen(DefaultTableModel model, String keyword) {
        model.setRowCount(0);
        List<Dosen> list = keyword.isEmpty() ? dosenController.getAll() : dosenController.search(keyword);
        for (Dosen d : list) {
            model.addRow(new Object[]{d.getId(), d.getNip(), d.getNama(), d.getJurusan(), d.getNoTelp(), d.getEmail()});
        }
    }

    // ---- MATA KULIAH TAB ----
    private JPanel createMataKuliahPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Kode MK", "Nama MK", "SKS", "Semester", "Jurusan"}, 0);
        JTable table = new JTable(model);
        JTextField txtSearch = new JTextField(20);
        JButton btnSearch = new JButton("Cari");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnTambah = new JButton("Tambah");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Cari:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnRefresh);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.add(btnTambah);
        btnPanel.add(btnEdit);
        btnPanel.add(btnHapus);

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        loadMataKuliah(model, "");

        btnSearch.addActionListener(e -> loadMataKuliah(model, txtSearch.getText().trim()));
        btnRefresh.addActionListener(e -> { txtSearch.setText(""); loadMataKuliah(model, ""); });
        txtSearch.addActionListener(e -> loadMataKuliah(model, txtSearch.getText().trim()));

        btnTambah.addActionListener(e -> {
            MataKuliahFormDialog dlg = new MataKuliahFormDialog(this, "Tambah Mata Kuliah", null);
            dlg.setVisible(true);
            if (dlg.isSaved()) {
                MataKuliah mk = dlg.getMataKuliah();
                if (mkController.save(mk)) {
                    JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
                    loadMataKuliah(model, "");
                }
            }
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang akan diedit!"); return; }
            int id = (int) model.getValueAt(row, 0);
            MataKuliah mk = mkController.findById(id);
            if (mk != null) {
                MataKuliahFormDialog dlg = new MataKuliahFormDialog(this, "Edit Mata Kuliah", mk);
                dlg.setVisible(true);
                if (dlg.isSaved()) {
                    MataKuliah updated = dlg.getMataKuliah();
                    updated.setId(id);
                    if (mkController.save(updated)) {
                        JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
                        loadMataKuliah(model, "");
                    }
                }
            }
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!"); return; }
            int id = (int) model.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Yakin akan menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (mkController.delete(id)) {
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                    loadMataKuliah(model, "");
                }
            }
        });

        return panel;
    }

    private void loadMataKuliah(DefaultTableModel model, String keyword) {
        model.setRowCount(0);
        List<MataKuliah> list = keyword.isEmpty() ? mkController.getAll() : mkController.search(keyword);
        for (MataKuliah mk : list) {
            model.addRow(new Object[]{mk.getId(), mk.getKodeMk(), mk.getNamaMk(), mk.getSks(), mk.getSemester(), mk.getJurusan()});
        }
    }

    // ---- KELAS TAB ----
    private JPanel createKelasPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Kode Kelas", "Matakuliah", "Dosen", "Semester", "Tahun", "Hari", "Jam", "Ruang", "Kuota"}, 0);
        JTable table = new JTable(model);
        JTextField txtSearch = new JTextField(20);
        JButton btnSearch = new JButton("Cari");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnTambah = new JButton("Tambah");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");
        JButton btnEnroll = new JButton("Atur Mahasiswa");

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Cari:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnRefresh);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.add(btnTambah);
        btnPanel.add(btnEdit);
        btnPanel.add(btnHapus);
        btnPanel.add(btnEnroll);

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        loadKelas(model, "");

        btnSearch.addActionListener(e -> loadKelas(model, txtSearch.getText().trim()));
        btnRefresh.addActionListener(e -> { txtSearch.setText(""); loadKelas(model, ""); });
        txtSearch.addActionListener(e -> loadKelas(model, txtSearch.getText().trim()));

        btnTambah.addActionListener(e -> {
            KelasFormDialog dlg = new KelasFormDialog(this, "Tambah Kelas", null);
            dlg.setVisible(true);
            if (dlg.isSaved()) {
                KelasInfo ki = dlg.getKelasInfo();
                if (kelasController.save(ki)) {
                    JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
                    loadKelas(model, "");
                }
            }
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang akan diedit!"); return; }
            int id = (int) model.getValueAt(row, 0);
            KelasInfo ki = new KelasInfo();
            ki.setId(id);
            ki.setKodeKelas((String) model.getValueAt(row, 1));
            ki.setKodeMk((String) model.getValueAt(row, 2));
            String[] parts = ((String) model.getValueAt(row, 7)).split(" - ");
            try {
                ki.setJamMulai(LocalTime.parse(parts[0]));
                ki.setJamSelesai(LocalTime.parse(parts[1]));
            } catch (Exception ex) {
                ki.setJamMulai(LocalTime.of(0, 0));
                ki.setJamSelesai(LocalTime.of(0, 0));
            }
            ki.setHari((String) model.getValueAt(row, 6));
            ki.setRuang((String) model.getValueAt(row, 8));
            try {
                ki.setSemester(Integer.parseInt(model.getValueAt(row, 4).toString()));
            } catch (Exception ex) { ki.setSemester(0); }
            ki.setTahunAjaran((String) model.getValueAt(row, 5));
            try {
                ki.setKuota(Integer.parseInt(model.getValueAt(row, 9).toString()));
            } catch (Exception ex) { ki.setKuota(0); }
            String[] dosenParts = ((String) model.getValueAt(row, 3)).split(" - ");
            if (dosenParts.length > 1) {
                try { ki.setIdDosen(Integer.parseInt(dosenParts[0].trim())); } catch (Exception ex) {}
            }

            KelasFormDialog dlg = new KelasFormDialog(this, "Edit Kelas", ki);
            dlg.setVisible(true);
            if (dlg.isSaved()) {
                KelasInfo updated = dlg.getKelasInfo();
                updated.setId(id);
                if (kelasController.save(updated)) {
                    JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
                    loadKelas(model, "");
                }
            }
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!"); return; }
            int id = (int) model.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Yakin akan menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (kelasController.delete(id)) {
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                    loadKelas(model, "");
                }
            }
        });

        btnEnroll.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih kelas terlebih dahulu!"); return; }
            int idKelas = (int) model.getValueAt(row, 0);
            String kodeKelas = (String) model.getValueAt(row, 1);
            showEnrollDialog(idKelas, kodeKelas);
            loadKelas(model, "");
        });

        return panel;
    }

    private void loadKelas(DefaultTableModel model, String keyword) {
        model.setRowCount(0);
        List<KelasInfo> list = keyword.isEmpty() ? kelasController.getAll() : kelasController.search(keyword);
        for (KelasInfo ki : list) {
            String jam = ki.getJamMulai() + " - " + ki.getJamSelesai();
            model.addRow(new Object[]{
                    ki.getId(), ki.getKodeKelas(), ki.getNamaMk(),
                    ki.getNamaDosen(), ki.getSemester(), ki.getTahunAjaran(),
                    ki.getHari(), jam, ki.getRuang(), ki.getKuota()
            });
        }
    }

    private void showEnrollDialog(int idKelas, String kodeKelas) {
        JDialog dlg = new JDialog(this, "Atur Mahasiswa - " + kodeKelas, true);
        dlg.setSize(600, 400);
        dlg.setLocationRelativeTo(this);

        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "NIM", "Nama", "Jurusan", "Terdaftar"}, 0);
        JTable table = new JTable(model);
        JTextField txtSearch = new JTextField(15);
        JButton btnSearch = new JButton("Cari");
        JButton btnDaftarkan = new JButton("Daftarkan");
        JButton btnKeluarkan = new JButton("Keluarkan");
        JButton btnTutup = new JButton("Tutup");

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Cari Mahasiswa:"));
        topPanel.add(txtSearch);
        topPanel.add(btnSearch);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.add(btnDaftarkan);
        btnPanel.add(btnKeluarkan);
        btnPanel.add(btnTutup);

        dlg.add(topPanel, BorderLayout.NORTH);
        dlg.add(new JScrollPane(table), BorderLayout.CENTER);
        dlg.add(btnPanel, BorderLayout.SOUTH);

        loadEnrollData(model, idKelas, "");

        btnSearch.addActionListener(e -> loadEnrollData(model, idKelas, txtSearch.getText().trim()));
        txtSearch.addActionListener(e -> loadEnrollData(model, idKelas, txtSearch.getText().trim()));

        btnDaftarkan.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih mahasiswa!"); return; }
            int idMhs = (int) model.getValueAt(row, 0);
            boolean terdaftar = "Ya".equals(model.getValueAt(row, 4));
            if (terdaftar) {
                JOptionPane.showMessageDialog(dlg, "Mahasiswa sudah terdaftar!");
                return;
            }
            if (kelasController.enrollMahasiswa(idKelas, idMhs)) {
                JOptionPane.showMessageDialog(dlg, "Mahasiswa berhasil didaftarkan!");
                loadEnrollData(model, idKelas, "");
            }
        });

        btnKeluarkan.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih mahasiswa!"); return; }
            int idMhs = (int) model.getValueAt(row, 0);
            boolean terdaftar = "Ya".equals(model.getValueAt(row, 4));
            if (!terdaftar) {
                JOptionPane.showMessageDialog(dlg, "Mahasiswa belum terdaftar!");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(dlg, "Keluarkan mahasiswa ini dari kelas?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (kelasController.unenrollMahasiswa(idKelas, idMhs)) {
                    JOptionPane.showMessageDialog(dlg, "Mahasiswa berhasil dikeluarkan!");
                    loadEnrollData(model, idKelas, "");
                }
            }
        });

        btnTutup.addActionListener(e -> dlg.dispose());

        dlg.setVisible(true);
    }

    private void loadEnrollData(DefaultTableModel model, int idKelas, String keyword) {
        model.setRowCount(0);
        List<Mahasiswa> allMhs = keyword.isEmpty() ? mahasiswaController.getAll() : mahasiswaController.search(keyword);
        int jumlahDiKelas = kelasController.getJumlahMahasiswaDiKelas(idKelas);
        for (Mahasiswa m : allMhs) {
            boolean terdaftar = isEnrolled(idKelas, m.getId());
            model.addRow(new Object[]{m.getId(), m.getNim(), m.getNama(), m.getJurusan(), terdaftar ? "Ya" : "Tidak"});
        }
    }

    private boolean isEnrolled(int idKelas, int idMahasiswa) {
        List<KelasInfo> list = kelasController.getKelasByMahasiswa(idMahasiswa);
        for (KelasInfo ki : list) {
            if (ki.getId() == idKelas) return true;
        }
        return false;
    }

    // ---- USER TAB ----
    private JPanel createUserPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Username", "Role", "ID Referensi"}, 0);
        JTable table = new JTable(model);
        JButton btnRefresh = new JButton("Refresh");
        JButton btnTambah = new JButton("Tambah");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.add(btnRefresh);
        btnPanel.add(btnTambah);
        btnPanel.add(btnEdit);
        btnPanel.add(btnHapus);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        loadUser(model);

        btnRefresh.addActionListener(e -> loadUser(model));

        btnTambah.addActionListener(e -> {
            UserFormDialog dlg = new UserFormDialog(this, "Tambah User", null);
            dlg.setVisible(true);
            if (dlg.isSaved()) {
                User u = dlg.getUser();
                if (userController.save(u, dlg.getPassword())) {
                    JOptionPane.showMessageDialog(this, "User berhasil ditambahkan!");
                    loadUser(model);
                }
            }
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang akan diedit!"); return; }
            int id = (int) model.getValueAt(row, 0);
            User u = userController.findById(id);
            if (u != null) {
                UserFormDialog dlg = new UserFormDialog(this, "Edit User", u);
                dlg.setVisible(true);
                if (dlg.isSaved()) {
                    User updated = dlg.getUser();
                    updated.setId(id);
                    if (userController.save(updated, "")) {
                        JOptionPane.showMessageDialog(this, "User berhasil diupdate!");
                        loadUser(model);
                    }
                }
            }
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!"); return; }
            int id = (int) model.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Yakin akan menghapus user ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (userController.delete(id)) {
                    JOptionPane.showMessageDialog(this, "User berhasil dihapus!");
                    loadUser(model);
                }
            }
        });

        return panel;
    }

    private void loadUser(DefaultTableModel model) {
        model.setRowCount(0);
        List<User> list = userController.getAll();
        for (User u : list) {
            model.addRow(new Object[]{u.getId(), u.getUsername(), u.getRole(), u.getIdReferensi()});
        }
    }
}
