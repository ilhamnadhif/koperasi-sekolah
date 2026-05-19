package koperasi.sekolah.view.panel;

import koperasi.sekolah.dao.AnggotaDAO;
import koperasi.sekolah.model.Anggota;
import koperasi.sekolah.model.User;
import koperasi.sekolah.util.TableUtil;
import koperasi.sekolah.view.dialog.AnggotaDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class AnggotaPanel extends javax.swing.JPanel {

    private User currentUser;
    private AnggotaDAO anggotaDAO = new AnggotaDAO();
    private DefaultTableModel tableModel;
    private boolean isAdmin;

    public AnggotaPanel(User user, boolean isAdmin) {
        this.currentUser = user;
        this.isAdmin = isAdmin;
        initComponents();
        tableModel = TableUtil.readOnlyModel(
                "ID", "NIS", "Nama", "Kelas", "No HP", "Alamat", "Saldo", "Username", "Status"
        );
        tblAnggota.setModel(tableModel);
        if (!isAdmin) {
            btnEdit.setVisible(false);
            btnNonaktifkan.setVisible(false);
            lblTitle.setText("Tambah Anggota");
        }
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
        tblAnggota = new javax.swing.JTable();
        btnTambah = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnNonaktifkan = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(41, 60, 98));
        lblTitle.setText("Data Anggota");

        lblCari.setText("Cari:");

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        spTabel.setViewportView(tblAnggota);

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
        searchData();
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        showDialog(null);
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        editData();
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnNonaktifkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNonaktifkanActionPerformed
        nonaktifkan();
    }//GEN-LAST:event_btnNonaktifkanActionPerformed

    public void loadData() {
        tableModel.setRowCount(0);
        try {
            for (Anggota a : anggotaDAO.getAll()) {
                tableModel.addRow(new Object[]{a.getIdAnggota(), a.getNisNisn(), a.getNamaAnggota(), a.getKelas(),
                    a.getNoHp(), a.getAlamat(), a.getSaldoSimpanan(), a.getUsername(), a.getStatusAnggota()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
        }
    }

    private void searchData() {
        String kw = txtCari.getText().trim();
        tableModel.setRowCount(0);
        try {
            for (Anggota a : kw.isEmpty() ? anggotaDAO.getAll() : anggotaDAO.search(kw)) {
                tableModel.addRow(new Object[]{a.getIdAnggota(), a.getNisNisn(), a.getNamaAnggota(), a.getKelas(),
                    a.getNoHp(), a.getAlamat(), a.getSaldoSimpanan(), a.getUsername(), a.getStatusAnggota()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
        }
    }

    private void showDialog(Anggota a) {
        AnggotaDialog d = new AnggotaDialog((java.awt.Frame) SwingUtilities.getWindowAncestor(this), a);
        d.setVisible(true);
        if (d.isConfirmed()) loadData();
    }

    private void editData() {
        int row = tblAnggota.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih anggota.");
            return;
        }
        try {
            showDialog(anggotaDAO.getById((int) tableModel.getValueAt(row, 0)));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void nonaktifkan() {
        int row = tblAnggota.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih anggota.");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        String st = (String) tableModel.getValueAt(row, 8);
        try {
            anggotaDAO.updateStatus(id, "Aktif".equals(st) ? "Nonaktif" : "Aktif");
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
    private javax.swing.JTable tblAnggota;
    private javax.swing.JTextField txtCari;
    // End of variables declaration//GEN-END:variables
}
