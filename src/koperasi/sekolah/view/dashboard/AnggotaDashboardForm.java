package koperasi.sekolah.view.dashboard;

import koperasi.sekolah.dao.AnggotaDAO;
import koperasi.sekolah.model.Anggota;
import koperasi.sekolah.model.User;
import koperasi.sekolah.view.LoginForm;
import koperasi.sekolah.view.panel.*;
import javax.swing.JPanel;

public class AnggotaDashboardForm extends javax.swing.JFrame {

    private User currentUser;
    private Anggota anggota;

    public AnggotaDashboardForm(User user) {
        this.currentUser = user;
        initComponents();
        loadAnggota();
        switchPanel(new DashboardHomePanel(user.getUsername()));
        setLocationRelativeTo(null);
    }

    private void loadAnggota() {
        try {
            anggota = new AnggotaDAO().getByUserId(currentUser.getIdUser());
            if (anggota != null) {
                lblRoleName.setText("Anggota - " + anggota.getNisNisn());
                lblSaldoInfo.setText("Saldo: Rp " + String.format("%,.0f", anggota.getSaldoSimpanan()));
            } else {
                lblRoleName.setText("Anggota - " + currentUser.getUsername());
                lblSaldoInfo.setText(" ");
            }
        } catch (Exception e) {
            lblRoleName.setText("Anggota - " + currentUser.getUsername());
            lblSaldoInfo.setText(" ");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlSidebar = new javax.swing.JPanel();
        lblAppName = new javax.swing.JLabel();
        lblRoleName = new javax.swing.JLabel();
        lblSaldoInfo = new javax.swing.JLabel();
        btnDashboard = new javax.swing.JButton();
        btnPembelianBarang = new javax.swing.JButton();
        btnAjukanSimpanan = new javax.swing.JButton();
        btnAjukanPinjaman = new javax.swing.JButton();
        btnStatusSimpanan = new javax.swing.JButton();
        btnStatusPinjaman = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        pnlContent = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Koperasi Sekolah - Dashboard Anggota");
        setMinimumSize(new java.awt.Dimension(750, 450));

        pnlSidebar.setBackground(new java.awt.Color(41, 60, 98));

        lblAppName.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblAppName.setForeground(new java.awt.Color(255, 255, 255));
        lblAppName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAppName.setText("Koperasi Sekolah");

        lblRoleName.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblRoleName.setForeground(new java.awt.Color(180, 190, 210));
        lblRoleName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRoleName.setText("Anggota");

        lblSaldoInfo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblSaldoInfo.setForeground(new java.awt.Color(200, 210, 230));
        lblSaldoInfo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSaldoInfo.setText(" ");

        btnDashboard.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnDashboard.setText("Dashboard");
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });

        btnPembelianBarang.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnPembelianBarang.setText("Pembelian Barang");
        btnPembelianBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPembelianBarangActionPerformed(evt);
            }
        });

        btnAjukanSimpanan.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnAjukanSimpanan.setText("Ajukan Simpanan");
        btnAjukanSimpanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAjukanSimpananActionPerformed(evt);
            }
        });

        btnAjukanPinjaman.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnAjukanPinjaman.setText("Ajukan Pinjaman");
        btnAjukanPinjaman.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAjukanPinjamanActionPerformed(evt);
            }
        });

        btnStatusSimpanan.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnStatusSimpanan.setText("Status Simpanan");
        btnStatusSimpanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStatusSimpananActionPerformed(evt);
            }
        });

        btnStatusPinjaman.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnStatusPinjaman.setText("Status Pinjaman");
        btnStatusPinjaman.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStatusPinjamanActionPerformed(evt);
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
                    .addComponent(lblSaldoInfo, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnPembelianBarang, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnAjukanSimpanan, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnAjukanPinjaman, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnStatusSimpanan, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnStatusPinjaman, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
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
                .addGap(2, 2, 2)
                .addComponent(lblSaldoInfo)
                .addGap(16, 16, 16)
                .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnPembelianBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnAjukanSimpanan, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnAjukanPinjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnStatusSimpanan, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnStatusPinjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(60, Short.MAX_VALUE))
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
        loadAnggota();
        switchPanel(new DashboardHomePanel(currentUser.getUsername()));
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnPembelianBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPembelianBarangActionPerformed
        switchPanel(new PenjualanPanel(currentUser, anggota));
    }//GEN-LAST:event_btnPembelianBarangActionPerformed

    private void btnAjukanSimpananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjukanSimpananActionPerformed
        switchPanel(new AjukanSimpananPanel(currentUser, anggota));
    }//GEN-LAST:event_btnAjukanSimpananActionPerformed

    private void btnAjukanPinjamanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjukanPinjamanActionPerformed
        switchPanel(new AjukanPinjamanPanel(currentUser, anggota));
    }//GEN-LAST:event_btnAjukanPinjamanActionPerformed

    private void btnStatusSimpananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStatusSimpananActionPerformed
        switchPanel(new RiwayatSimpananPanel(currentUser, anggota != null ? anggota.getIdAnggota() : 0));
    }//GEN-LAST:event_btnStatusSimpananActionPerformed

    private void btnStatusPinjamanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStatusPinjamanActionPerformed
        switchPanel(new RiwayatPinjamanPanel(currentUser, anggota != null ? anggota.getIdAnggota() : 0));
    }//GEN-LAST:event_btnStatusPinjamanActionPerformed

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
    private javax.swing.JButton btnAjukanPinjaman;
    private javax.swing.JButton btnAjukanSimpanan;
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnPembelianBarang;
    private javax.swing.JButton btnStatusPinjaman;
    private javax.swing.JButton btnStatusSimpanan;
    private javax.swing.JLabel lblAppName;
    private javax.swing.JLabel lblRoleName;
    private javax.swing.JLabel lblSaldoInfo;
    private javax.swing.JPanel pnlContent;
    private javax.swing.JPanel pnlSidebar;
    // End of variables declaration//GEN-END:variables
}
