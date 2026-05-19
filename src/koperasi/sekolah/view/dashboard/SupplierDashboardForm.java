package koperasi.sekolah.view.dashboard;

import koperasi.sekolah.dao.SupplierDAO;
import koperasi.sekolah.model.SupplierModel;
import koperasi.sekolah.model.User;
import koperasi.sekolah.view.LoginForm;
import koperasi.sekolah.view.panel.*;
import javax.swing.JPanel;

public class SupplierDashboardForm extends javax.swing.JFrame {

    private User currentUser;
    private SupplierModel supplier;

    public SupplierDashboardForm(User user) {
        this.currentUser = user;
        initComponents();
        loadSupplier();
        switchPanel(new DashboardHomePanel(user.getUsername()));
        setLocationRelativeTo(null);
    }

    private void loadSupplier() {
        try {
            supplier = new SupplierDAO().getByUserId(currentUser.getIdUser());
            if (supplier != null) {
                lblRoleName.setText("Supplier - " + supplier.getNamaSupplier());
            } else {
                lblRoleName.setText("Supplier - " + currentUser.getUsername());
            }
        } catch (Exception e) {
            lblRoleName.setText("Supplier - " + currentUser.getUsername());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlSidebar = new javax.swing.JPanel();
        lblAppName = new javax.swing.JLabel();
        lblRoleName = new javax.swing.JLabel();
        btnDashboard = new javax.swing.JButton();
        btnInputPembelian = new javax.swing.JButton();
        btnRiwayat = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        pnlContent = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Koperasi Sekolah - Dashboard Supplier");
        setMinimumSize(new java.awt.Dimension(750, 450));

        pnlSidebar.setBackground(new java.awt.Color(41, 60, 98));

        lblAppName.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblAppName.setForeground(new java.awt.Color(255, 255, 255));
        lblAppName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAppName.setText("Koperasi Sekolah");

        lblRoleName.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblRoleName.setForeground(new java.awt.Color(180, 190, 210));
        lblRoleName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRoleName.setText("Supplier");

        btnDashboard.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnDashboard.setText("Dashboard");
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });

        btnInputPembelian.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnInputPembelian.setText("Input Pembelian Barang");
        btnInputPembelian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInputPembelianActionPerformed(evt);
            }
        });

        btnRiwayat.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnRiwayat.setText("Riwayat Pembelian");
        btnRiwayat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRiwayatActionPerformed(evt);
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
                    .addComponent(btnInputPembelian, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(btnRiwayat, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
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
                .addGap(20, 20, 20)
                .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnInputPembelian, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(btnRiwayat, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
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
        switchPanel(new DashboardHomePanel(currentUser.getUsername()));
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnInputPembelianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInputPembelianActionPerformed
        switchPanel(new PembelianPanel(currentUser, supplier));
    }//GEN-LAST:event_btnInputPembelianActionPerformed

    private void btnRiwayatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRiwayatActionPerformed
        switchPanel(new RiwayatPembelianPanel(currentUser, supplier != null ? supplier.getIdSupplier() : 0));
    }//GEN-LAST:event_btnRiwayatActionPerformed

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
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnInputPembelian;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnRiwayat;
    private javax.swing.JLabel lblAppName;
    private javax.swing.JLabel lblRoleName;
    private javax.swing.JPanel pnlContent;
    private javax.swing.JPanel pnlSidebar;
    // End of variables declaration//GEN-END:variables
}
