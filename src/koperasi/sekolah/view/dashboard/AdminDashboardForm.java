package koperasi.sekolah.view.dashboard;

import koperasi.sekolah.model.User;
import koperasi.sekolah.view.LoginForm;
import koperasi.sekolah.view.panel.*;
import javax.swing.JPanel;

public class AdminDashboardForm extends javax.swing.JFrame {

    private User currentUser;

    public AdminDashboardForm(User user) {
        this.currentUser = user;
        initComponents();
        lblRoleName.setText("Admin - " + currentUser.getUsername());
        switchPanel(new DashboardHomePanel(user.getUsername()));
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlSidebar = new javax.swing.JPanel();
        lblAppName = new javax.swing.JLabel();
        lblRoleName = new javax.swing.JLabel();
        btnDashboard = new javax.swing.JButton();
        lblMaster = new javax.swing.JLabel();
        btnBarang = new javax.swing.JButton();
        btnAnggota = new javax.swing.JButton();
        btnSupplier = new javax.swing.JButton();
        btnUser = new javax.swing.JButton();
        lblTransaksi = new javax.swing.JLabel();
        btnPenjualan = new javax.swing.JButton();
        btnPembelian = new javax.swing.JButton();
        lblSipam = new javax.swing.JLabel();
        btnApprovalSimpanan = new javax.swing.JButton();
        btnApprovalPinjaman = new javax.swing.JButton();
        btnRiwayatSimpanan = new javax.swing.JButton();
        btnRiwayatPinjaman = new javax.swing.JButton();
        lblLaporan = new javax.swing.JLabel();
        btnLapPenjualan = new javax.swing.JButton();
        btnLapPembelian = new javax.swing.JButton();
        btnLapAnggota = new javax.swing.JButton();
        btnLapSupplier = new javax.swing.JButton();
        btnLapStok = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        pnlContent = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Koperasi Sekolah - Dashboard Admin");
        setMinimumSize(new java.awt.Dimension(950, 600));

        pnlSidebar.setBackground(new java.awt.Color(41, 60, 98));

        lblAppName.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblAppName.setForeground(new java.awt.Color(255, 255, 255));
        lblAppName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAppName.setText("Koperasi Sekolah");

        lblRoleName.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblRoleName.setForeground(new java.awt.Color(180, 190, 210));
        lblRoleName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRoleName.setText("Admin");

        btnDashboard.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnDashboard.setText("Dashboard");
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });

        lblMaster.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        lblMaster.setForeground(new java.awt.Color(140, 155, 180));
        lblMaster.setText("Master Data");

        btnBarang.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnBarang.setText("Data Barang");
        btnBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBarangActionPerformed(evt);
            }
        });

        btnAnggota.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnAnggota.setText("Data Anggota");
        btnAnggota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnggotaActionPerformed(evt);
            }
        });

        btnSupplier.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnSupplier.setText("Data Supplier");
        btnSupplier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSupplierActionPerformed(evt);
            }
        });

        btnUser.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnUser.setText("Data User");
        btnUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUserActionPerformed(evt);
            }
        });

        lblTransaksi.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        lblTransaksi.setForeground(new java.awt.Color(140, 155, 180));
        lblTransaksi.setText("Transaksi");

        btnPenjualan.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnPenjualan.setText("Penjualan");
        btnPenjualan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPenjualanActionPerformed(evt);
            }
        });

        btnPembelian.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnPembelian.setText("Pembelian");
        btnPembelian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPembelianActionPerformed(evt);
            }
        });

        lblSipam.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        lblSipam.setForeground(new java.awt.Color(140, 155, 180));
        lblSipam.setText("Simpan Pinjam");

        btnApprovalSimpanan.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnApprovalSimpanan.setText("Approval Simpanan");
        btnApprovalSimpanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnApprovalSimpananActionPerformed(evt);
            }
        });

        btnApprovalPinjaman.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnApprovalPinjaman.setText("Approval Pinjaman");
        btnApprovalPinjaman.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnApprovalPinjamanActionPerformed(evt);
            }
        });

        btnRiwayatSimpanan.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnRiwayatSimpanan.setText("Riwayat Simpanan");
        btnRiwayatSimpanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRiwayatSimpananActionPerformed(evt);
            }
        });

        btnRiwayatPinjaman.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnRiwayatPinjaman.setText("Riwayat Pinjaman");
        btnRiwayatPinjaman.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRiwayatPinjamanActionPerformed(evt);
            }
        });

        lblLaporan.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        lblLaporan.setForeground(new java.awt.Color(140, 155, 180));
        lblLaporan.setText("Laporan");

        btnLapPenjualan.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnLapPenjualan.setText("Laporan Penjualan");
        btnLapPenjualan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLapPenjualanActionPerformed(evt);
            }
        });

        btnLapPembelian.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnLapPembelian.setText("Laporan Pembelian");
        btnLapPembelian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLapPembelianActionPerformed(evt);
            }
        });

        btnLapAnggota.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnLapAnggota.setText("Laporan Anggota");
        btnLapAnggota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLapAnggotaActionPerformed(evt);
            }
        });

        btnLapSupplier.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnLapSupplier.setText("Laporan Supplier");
        btnLapSupplier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLapSupplierActionPerformed(evt);
            }
        });

        btnLapStok.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnLapStok.setText("Laporan Stok");
        btnLapStok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLapStokActionPerformed(evt);
            }
        });

        btnLogout.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlSidebarLayout = new javax.swing.GroupLayout(pnlSidebar);
        pnlSidebar.setLayout(pnlSidebarLayout);
        pnlSidebarLayout.setHorizontalGroup(
            pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSidebarLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAppName, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(lblRoleName, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(lblMaster, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnBarang, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnAnggota, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnSupplier, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnUser, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(lblTransaksi, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnPenjualan, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnPembelian, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(lblSipam, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnApprovalSimpanan, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnApprovalPinjaman, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnRiwayatSimpanan, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnRiwayatPinjaman, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(lblLaporan, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnLapPenjualan, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnLapPembelian, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnLapAnggota, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnLapSupplier, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnLapStok, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE))
                .addGap(15, 15, 15))
        );
        pnlSidebarLayout.setVerticalGroup(
            pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSidebarLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblAppName)
                .addGap(6, 6, 6)
                .addComponent(lblRoleName)
                .addGap(16, 16, 16)
                .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblMaster)
                .addGap(2, 2, 2)
                .addComponent(btnBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnUser, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblTransaksi)
                .addGap(2, 2, 2)
                .addComponent(btnPenjualan, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnPembelian, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblSipam)
                .addGap(2, 2, 2)
                .addComponent(btnApprovalSimpanan, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnApprovalPinjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnRiwayatSimpanan, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnRiwayatPinjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblLaporan)
                .addGap(2, 2, 2)
                .addComponent(btnLapPenjualan, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnLapPembelian, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnLapAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnLapSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnLapStok, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pnlContent.setBackground(new java.awt.Color(255, 255, 255));
        pnlContent.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(pnlContent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlSidebar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlContent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        switchPanel(new DashboardHomePanel(currentUser.getUsername()));
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBarangActionPerformed
        switchPanel(new BarangPanel(currentUser));
    }//GEN-LAST:event_btnBarangActionPerformed

    private void btnAnggotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnggotaActionPerformed
        switchPanel(new AnggotaPanel(currentUser, true));
    }//GEN-LAST:event_btnAnggotaActionPerformed

    private void btnSupplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSupplierActionPerformed
        switchPanel(new SupplierPanel(currentUser));
    }//GEN-LAST:event_btnSupplierActionPerformed

    private void btnUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUserActionPerformed
        switchPanel(new UserPanel(currentUser));
    }//GEN-LAST:event_btnUserActionPerformed

    private void btnPenjualanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPenjualanActionPerformed
        switchPanel(new PenjualanPanel(currentUser, null));
    }//GEN-LAST:event_btnPenjualanActionPerformed

    private void btnPembelianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPembelianActionPerformed
        switchPanel(new PembelianPanel(currentUser, null));
    }//GEN-LAST:event_btnPembelianActionPerformed

    private void btnApprovalSimpananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnApprovalSimpananActionPerformed
        switchPanel(new ApprovalSimpananPanel(currentUser));
    }//GEN-LAST:event_btnApprovalSimpananActionPerformed

    private void btnApprovalPinjamanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnApprovalPinjamanActionPerformed
        switchPanel(new ApprovalPinjamanPanel(currentUser));
    }//GEN-LAST:event_btnApprovalPinjamanActionPerformed

    private void btnRiwayatSimpananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRiwayatSimpananActionPerformed
        switchPanel(new RiwayatSimpananPanel(currentUser, 0));
    }//GEN-LAST:event_btnRiwayatSimpananActionPerformed

    private void btnRiwayatPinjamanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRiwayatPinjamanActionPerformed
        switchPanel(new RiwayatPinjamanPanel(currentUser, 0));
    }//GEN-LAST:event_btnRiwayatPinjamanActionPerformed

    private void btnLapPenjualanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLapPenjualanActionPerformed
        switchPanel(new LaporanPenjualanPanel());
    }//GEN-LAST:event_btnLapPenjualanActionPerformed

    private void btnLapPembelianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLapPembelianActionPerformed
        switchPanel(new LaporanPembelianPanel());
    }//GEN-LAST:event_btnLapPembelianActionPerformed

    private void btnLapAnggotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLapAnggotaActionPerformed
        switchPanel(new LaporanAnggotaPanel());
    }//GEN-LAST:event_btnLapAnggotaActionPerformed

    private void btnLapSupplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLapSupplierActionPerformed
        switchPanel(new LaporanSupplierPanel());
    }//GEN-LAST:event_btnLapSupplierActionPerformed

    private void btnLapStokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLapStokActionPerformed
        switchPanel(new LaporanStokPanel());
    }//GEN-LAST:event_btnLapStokActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        new LoginForm().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void switchPanel(JPanel panel) {
        pnlContent.removeAll();
        pnlContent.add(panel, java.awt.BorderLayout.CENTER);
        pnlContent.revalidate();
        pnlContent.repaint();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnggota;
    private javax.swing.JButton btnApprovalPinjaman;
    private javax.swing.JButton btnApprovalSimpanan;
    private javax.swing.JButton btnBarang;
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnLapAnggota;
    private javax.swing.JButton btnLapPembelian;
    private javax.swing.JButton btnLapPenjualan;
    private javax.swing.JButton btnLapStok;
    private javax.swing.JButton btnLapSupplier;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnPembelian;
    private javax.swing.JButton btnPenjualan;
    private javax.swing.JButton btnRiwayatPinjaman;
    private javax.swing.JButton btnRiwayatSimpanan;
    private javax.swing.JButton btnSupplier;
    private javax.swing.JButton btnUser;
    private javax.swing.JLabel lblAppName;
    private javax.swing.JLabel lblLaporan;
    private javax.swing.JLabel lblMaster;
    private javax.swing.JLabel lblRoleName;
    private javax.swing.JLabel lblSipam;
    private javax.swing.JLabel lblTransaksi;
    private javax.swing.JPanel pnlContent;
    private javax.swing.JPanel pnlSidebar;
    // End of variables declaration//GEN-END:variables
}
