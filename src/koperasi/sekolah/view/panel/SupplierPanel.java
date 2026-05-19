package koperasi.sekolah.view.panel;

import koperasi.sekolah.dao.SupplierDAO;
import koperasi.sekolah.model.SupplierModel;
import koperasi.sekolah.model.User;
import koperasi.sekolah.util.TableUtil;
import koperasi.sekolah.view.dialog.SupplierDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class SupplierPanel extends javax.swing.JPanel {

    private User currentUser;
    private SupplierDAO dao = new SupplierDAO();
    private DefaultTableModel tableModel;

    public SupplierPanel(User user) {
        this.currentUser = user;
        initComponents();
        tableModel = TableUtil.readOnlyModel(
                "ID", "Nama", "No HP", "Alamat", "Username", "Status"
        );
        tblSupplier.setModel(tableModel);
        loadData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        spTabel = new javax.swing.JScrollPane();
        tblSupplier = new javax.swing.JTable();
        btnTambah = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnNonaktifkan = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(41, 60, 98));
        lblTitle.setText("Data Supplier");

        lblCari.setText("Cari:");

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        spTabel.setViewportView(tblSupplier);

        btnTambah.setText("Tambah");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnEdit.setText("Edit");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnNonaktifkan.setText("Nonaktifkan");
        btnNonaktifkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNonaktifkanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCari)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCari)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnTambah)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEdit)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnNonaktifkan)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitle)
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCari)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari))
                .addGap(10, 10, 10)
                .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, 350, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah)
                    .addComponent(btnEdit)
                    .addComponent(btnNonaktifkan))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        search();
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        showDialog(null);
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        editData();
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnNonaktifkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNonaktifkanActionPerformed
        toggle();
    }//GEN-LAST:event_btnNonaktifkanActionPerformed

    public void loadData() {
        tableModel.setRowCount(0);
        try {
            for (SupplierModel s : dao.getAll()) {
                tableModel.addRow(new Object[]{s.getIdSupplier(), s.getNamaSupplier(), s.getNoHp(),
                    s.getAlamat(), s.getUsername(), s.getStatusSupplier()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
        }
    }

    private void search() {
        String kw = txtCari.getText().trim();
        tableModel.setRowCount(0);
        try {
            for (SupplierModel s : kw.isEmpty() ? dao.getAll() : dao.search(kw)) {
                tableModel.addRow(new Object[]{s.getIdSupplier(), s.getNamaSupplier(), s.getNoHp(),
                    s.getAlamat(), s.getUsername(), s.getStatusSupplier()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
        }
    }

    private void showDialog(SupplierModel s) {
        SupplierDialog d = new SupplierDialog((java.awt.Frame) SwingUtilities.getWindowAncestor(this), s);
        d.setVisible(true);
        if (d.isConfirmed()) loadData();
    }

    private void editData() {
        int row = tblSupplier.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih supplier.");
            return;
        }
        try {
            showDialog(dao.getById((int) tableModel.getValueAt(row, 0)));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void toggle() {
        int row = tblSupplier.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih supplier.");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        String st = (String) tableModel.getValueAt(row, 5);
        try {
            dao.updateStatus(id, "Aktif".equals(st) ? "Nonaktif" : "Aktif");
            JOptionPane.showMessageDialog(this, "Status diubah.");
            loadData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnNonaktifkan;
    private javax.swing.JButton btnTambah;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JTable tblSupplier;
    private javax.swing.JTextField txtCari;
    // End of variables declaration//GEN-END:variables
}
