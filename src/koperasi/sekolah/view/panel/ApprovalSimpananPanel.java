package koperasi.sekolah.view.panel;

import koperasi.sekolah.model.Simpanan;
import koperasi.sekolah.model.User;
import koperasi.sekolah.service.SimpanPinjamService;
import koperasi.sekolah.util.TableUtil;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ApprovalSimpananPanel extends javax.swing.JPanel {

    private User currentUser;
    private SimpanPinjamService service = new SimpanPinjamService();
    private DefaultTableModel tableModel;

    public ApprovalSimpananPanel(User user) {
        this.currentUser = user;
        initComponents();
        tableModel = TableUtil.readOnlyModel(
                "ID", "NIS", "Nama", "Nominal", "Tanggal", "Keterangan"
        );
        tbl.setModel(tableModel);
        load();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        spTabel = new javax.swing.JScrollPane();
        tbl = new javax.swing.JTable();
        btnSetujui = new javax.swing.JButton();
        btnTolak = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(41, 60, 98));
        lblTitle.setText("Approval Simpanan");

        spTabel.setViewportView(tbl);

        btnSetujui.setText("Setujui");
        btnSetujui.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSetujuiActionPerformed(evt);
            }
        });

        btnTolak.setText("Tolak");
        btnTolak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTolakActionPerformed(evt);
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
                    .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSetujui)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTolak)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitle)
                .addGap(10, 10, 10)
                .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, 350, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSetujui)
                    .addComponent(btnTolak))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnSetujuiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSetujuiActionPerformed
        approve();
    }//GEN-LAST:event_btnSetujuiActionPerformed

    private void btnTolakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTolakActionPerformed
        reject();
    }//GEN-LAST:event_btnTolakActionPerformed

    public void load() {
        tableModel.setRowCount(0);
        try {
            for (Simpanan s : service.getSimpananPending()) {
                tableModel.addRow(new Object[]{s.getIdSimpanan(), s.getNisNisn(), s.getNamaAnggota(), s.getNominal(),
                    s.getTanggalPengajuan(), s.getKeterangan()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
        }
    }

    private void approve() {
        int r = tbl.getSelectedRow();
        if (r < 0) {
            JOptionPane.showMessageDialog(this, "Pilih simpanan.");
            return;
        }
        try {
            service.setujuiSimpanan((int) tableModel.getValueAt(r, 0), currentUser.getIdUser());
            JOptionPane.showMessageDialog(this, "Disetujui.");
            load();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void reject() {
        int r = tbl.getSelectedRow();
        if (r < 0) {
            JOptionPane.showMessageDialog(this, "Pilih simpanan.");
            return;
        }
        try {
            service.tolakSimpanan((int) tableModel.getValueAt(r, 0), currentUser.getIdUser(), "");
            JOptionPane.showMessageDialog(this, "Ditolak.");
            load();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSetujui;
    private javax.swing.JButton btnTolak;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JTable tbl;
    // End of variables declaration//GEN-END:variables
}
