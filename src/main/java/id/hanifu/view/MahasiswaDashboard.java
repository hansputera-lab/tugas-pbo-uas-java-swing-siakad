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

public class MahasiswaDashboard extends JFrame {
    private Mahasiswa mahasiswa;
    private KelasController kelasController;
    private NilaiController nilaiController;
    private JTabbedPane tabbedPane;

    public MahasiswaDashboard(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
        kelasController = new KelasController();
        nilaiController = new NilaiController();

        initComponents();
        setTitle("SIAKAD - Mahasiswa Dashboard (" + mahasiswa.getNama() + ")");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setJMenuBar(createMenuBar());
    }

    private void initComponents() {
        JLabel lblInfo = new JLabel("Selamat datang, " + mahasiswa.getNama() + " (" + mahasiswa.getNim() + ")");
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> logout());

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        topPanel.add(lblInfo, BorderLayout.WEST);
        topPanel.add(btnLogout, BorderLayout.EAST);

        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Profil", createProfilPanel());
        tabbedPane.addTab("KRS / Jadwal Kuliah", createKrsPanel());
        tabbedPane.addTab("KHS / Transkrip Nilai", createKhsPanel());
        tabbedPane.addTab("Status Akademik", createStatusPanel());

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

    private JPanel createProfilPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("PROFIL MAHASISWA", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitle, gbc);
        gbc.gridwidth = 1;

        int row = 1;
        addProfilRow(panel, gbc, row++, "NIM:", mahasiswa.getNim());
        addProfilRow(panel, gbc, row++, "Nama:", mahasiswa.getNama());
        addProfilRow(panel, gbc, row++, "Jurusan:", mahasiswa.getJurusan());
        addProfilRow(panel, gbc, row++, "Angkatan:", String.valueOf(mahasiswa.getAngkatan()));
        addProfilRow(panel, gbc, row++, "Status:", mahasiswa.getStatus());
        addProfilRow(panel, gbc, row++, "Alamat:", mahasiswa.getAlamat());
        addProfilRow(panel, gbc, row++, "No. Telp:", mahasiswa.getNoTelp());
        addProfilRow(panel, gbc, row++, "Email:", mahasiswa.getEmail());

        return panel;
    }

    private void addProfilRow(JPanel panel, GridBagConstraints gbc, int row, String label, String value) {
        gbc.gridx = 0; gbc.gridy = row;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        panel.add(lbl, gbc);
        gbc.gridx = 1;
        panel.add(new JLabel(value != null ? value : "-"), gbc);
    }

    private JPanel createKrsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Kode Kelas", "Mata Kuliah", "SKS", "Dosen", "Hari", "Jam", "Ruang"}, 0);
        JTable table = new JTable(model);
        JButton btnRefresh = new JButton("Refresh");
        JLabel lblSks = new JLabel("Total SKS: 0");

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(btnRefresh);
        topPanel.add(lblSks);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        loadKrs(model, lblSks);

        btnRefresh.addActionListener(e -> loadKrs(model, lblSks));

        return panel;
    }

    private void loadKrs(DefaultTableModel model, JLabel lblSks) {
        model.setRowCount(0);
        int totalSks = 0;
        java.util.List<KelasInfo> list = kelasController.getKelasByMahasiswa(mahasiswa.getId());
        for (KelasInfo ki : list) {
            String jam = ki.getJamMulai() + " - " + ki.getJamSelesai();
            model.addRow(new Object[]{
                    ki.getKodeKelas(), ki.getNamaMk(), ki.getSks(),
                    ki.getNamaDosen(), ki.getHari(), jam, ki.getRuang()
            });
            totalSks += ki.getSks();
        }
        lblSks.setText("Total SKS: " + totalSks);
    }

    private JPanel createKhsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Kode Kelas", "Mata Kuliah", "SKS", "Tugas", "UTS", "UAS", "Akhir", "Huruf"}, 0);
        JTable table = new JTable(model);
        JButton btnRefresh = new JButton("Refresh");
        JLabel lblIp = new JLabel("IP Semester: -");

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(btnRefresh);
        topPanel.add(lblIp);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        loadKhs(model, lblIp);

        btnRefresh.addActionListener(e -> loadKhs(model, lblIp));

        return panel;
    }

    private void loadKhs(DefaultTableModel model, JLabel lblIp) {
        model.setRowCount(0);
        java.util.List<Nilai> nilaiList = nilaiController.getNilaiByMahasiswa(mahasiswa.getId());
        double totalBobot = 0;
        int totalSks = 0;

        for (Nilai n : nilaiList) {
            java.util.List<KelasInfo> kelasList = kelasController.getKelasByMahasiswa(mahasiswa.getId());
            String kodeKelas = "", namaMk = "";
            int sks = 0;
            for (KelasInfo ki : kelasList) {
                if (ki.getId() == n.getIdKelas()) {
                    kodeKelas = ki.getKodeKelas();
                    namaMk = ki.getNamaMk();
                    sks = ki.getSks();
                    break;
                }
            }
            model.addRow(new Object[]{
                    kodeKelas, namaMk, sks, n.getTugas(), n.getUts(), n.getUas(), n.getAkhir(), n.getHuruf()
            });

            double bobot = konversiBobot(n.getHuruf());
            totalBobot += bobot * sks;
            totalSks += sks;
        }

        if (totalSks > 0) {
            double ip = Math.round((totalBobot / totalSks) * 100.0) / 100.0;
            lblIp.setText("IP Semester: " + ip + " | Total SKS: " + totalSks);
        } else {
            lblIp.setText("Belum ada nilai");
        }
    }

    private double konversiBobot(String huruf) {
        if (huruf == null) return 0;
        switch (huruf) {
            case "A": return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B": return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C": return 2.0;
            case "D": return 1.0;
            case "E": return 0.0;
            default: return 0;
        }
    }

    private JPanel createStatusPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("STATUS AKADEMIK", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitle, gbc);
        gbc.gridwidth = 1;

        int row = 1;
        addProfilRow(panel, gbc, row++, "Status:", mahasiswa.getStatus());

        // Hitung total SKS dan IPK
        java.util.List<Nilai> nilaiList = nilaiController.getNilaiByMahasiswa(mahasiswa.getId());
        double totalBobot = 0;
        int totalSks = 0;
        for (Nilai n : nilaiList) {
            java.util.List<KelasInfo> kelasList = kelasController.getKelasByMahasiswa(mahasiswa.getId());
            for (KelasInfo ki : kelasList) {
                if (ki.getId() == n.getIdKelas()) {
                    double bobot = konversiBobot(n.getHuruf());
                    totalBobot += bobot * ki.getSks();
                    totalSks += ki.getSks();
                    break;
                }
            }
        }

        addProfilRow(panel, gbc, row++, "Total SKS Ditempuh:", String.valueOf(totalSks));
        if (totalSks > 0) {
            double ipk = Math.round((totalBobot / totalSks) * 100.0) / 100.0;
            addProfilRow(panel, gbc, row++, "IPK:", String.valueOf(ipk));
        } else {
            addProfilRow(panel, gbc, row++, "IPK:", "-");
        }

        // Peringatan jika status tidak aktif
        if (!"aktif".equals(mahasiswa.getStatus())) {
            JLabel lblWarning = new JLabel("PERHATIAN: Status Anda tidak AKTIF. Hubungi bagian akademik.");
            lblWarning.setForeground(Color.RED);
            lblWarning.setFont(new Font("Segoe UI", Font.BOLD, 12));
            gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
            panel.add(lblWarning, gbc);
        }

        return panel;
    }
}
