package koperasi.sekolah.view.panel;

import koperasi.sekolah.dao.AnggotaDAO;
import koperasi.sekolah.model.Anggota;
import koperasi.sekolah.util.TableUtil;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class LaporanAnggotaPanel extends javax.swing.JPanel {

    private AnggotaDAO dao = new AnggotaDAO();
    private DefaultTableModel tableModel;

    public LaporanAnggotaPanel() {
        initComponents();
        tableModel = TableUtil.readOnlyModel(
                "NIS", "Nama", "Kelas", "No HP", "Alamat", "Saldo", "Status"
        );
        tbl.setModel(tableModel);
        load();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        spTabel = new javax.swing.JScrollPane();
        tbl = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(41, 60, 98));
        lblTitle.setText("Laporan Anggota");

        lblCari.setText("Cari:");

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        spTabel.setViewportView(tbl);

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
                    .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE))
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
                .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        search();
    }//GEN-LAST:event_btnCariActionPerformed

    public void load() {
        tableModel.setRowCount(0);
        try {
            for (Anggota a : dao.getAll()) {
                tableModel.addRow(new Object[]{a.getNisNisn(), a.getNamaAnggota(), a.getKelas(), a.getNoHp(),
                    a.getAlamat(), a.getSaldoSimpanan(), a.getStatusAnggota()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
        }
    }

    private void search() {
        String kw = txtCari.getText().trim();
        tableModel.setRowCount(0);
        try {
            for (Anggota a : kw.isEmpty() ? dao.getAll() : dao.search(kw)) {
                tableModel.addRow(new Object[]{a.getNisNisn(), a.getNamaAnggota(), a.getKelas(), a.getNoHp(),
                    a.getAlamat(), a.getSaldoSimpanan(), a.getStatusAnggota()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCari;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JTable tbl;
    private javax.swing.JTextField txtCari;
    // End of variables declaration//GEN-END:variables
}
