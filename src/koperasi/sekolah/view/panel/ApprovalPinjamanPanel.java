package koperasi.sekolah.view.panel;

import koperasi.sekolah.model.Pinjaman;
import koperasi.sekolah.model.User;
import koperasi.sekolah.service.SimpanPinjamService;
import koperasi.sekolah.util.TableUtil;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ApprovalPinjamanPanel extends javax.swing.JPanel {

    private User currentUser;
    private SimpanPinjamService service = new SimpanPinjamService();
    private DefaultTableModel tableModel;

    public ApprovalPinjamanPanel(User user) {
        this.currentUser = user;
        initComponents();
        tableModel = TableUtil.readOnlyModel(
                "ID", "NIS", "Nama", "Nominal", "Status", "Tanggal"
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
        btnLunas = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(41, 60, 98));
        lblTitle.setText("Approval Pinjaman");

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

        btnLunas.setText("Tandai Lunas");
        btnLunas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLunasActionPerformed(evt);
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
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLunas)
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
                    .addComponent(btnTolak)
                    .addComponent(btnLunas))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnSetujuiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSetujuiActionPerformed
        approve();
    }//GEN-LAST:event_btnSetujuiActionPerformed

    private void btnTolakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTolakActionPerformed
        reject();
    }//GEN-LAST:event_btnTolakActionPerformed

    private void btnLunasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLunasActionPerformed
        lunas();
    }//GEN-LAST:event_btnLunasActionPerformed

    public void load() {
        tableModel.setRowCount(0);
        try {
            for (Pinjaman p : service.getAllPinjaman()) {
                tableModel.addRow(new Object[]{p.getIdPinjaman(), p.getNisNisn(), p.getNamaAnggota(), p.getNominal(),
                    p.getStatus(), p.getTanggalPengajuan()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
        }
    }

    private void approve() {
        int r = tbl.getSelectedRow();
        if (r < 0) {
            JOptionPane.showMessageDialog(this, "Pilih pinjaman.");
            return;
        }
        try {
            service.setujuiPinjaman((int) tableModel.getValueAt(r, 0), currentUser.getIdUser());
            JOptionPane.showMessageDialog(this, "Disetujui.");
            load();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void reject() {
        int r = tbl.getSelectedRow();
        if (r < 0) {
            JOptionPane.showMessageDialog(this, "Pilih pinjaman.");
            return;
        }
        try {
            service.tolakPinjaman((int) tableModel.getValueAt(r, 0), currentUser.getIdUser(), "");
            JOptionPane.showMessageDialog(this, "Ditolak.");
            load();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void lunas() {
        int r = tbl.getSelectedRow();
        if (r < 0) {
            JOptionPane.showMessageDialog(this, "Pilih pinjaman.");
            return;
        }
        if (!"Disetujui".equals(tableModel.getValueAt(r, 4))) {
            JOptionPane.showMessageDialog(this, "Hanya status Disetujui yang dapat ditandai lunas.");
            return;
        }
        try {
            service.lunasiPinjaman((int) tableModel.getValueAt(r, 0), currentUser.getIdUser());
            JOptionPane.showMessageDialog(this, "Lunas.");
            load();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLunas;
    private javax.swing.JButton btnSetujui;
    private javax.swing.JButton btnTolak;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JTable tbl;
    // End of variables declaration//GEN-END:variables
}
