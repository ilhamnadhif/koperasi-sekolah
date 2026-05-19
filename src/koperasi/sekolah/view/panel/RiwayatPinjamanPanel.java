package koperasi.sekolah.view.panel;

import koperasi.sekolah.model.Pinjaman;
import koperasi.sekolah.model.User;
import koperasi.sekolah.service.SimpanPinjamService;
import koperasi.sekolah.util.TableUtil;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class RiwayatPinjamanPanel extends javax.swing.JPanel {

    private User currentUser;
    private int idAnggota;
    private SimpanPinjamService service = new SimpanPinjamService();
    private DefaultTableModel tableModel;

    public RiwayatPinjamanPanel(User user, int idAnggota) {
        this.currentUser = user;
        this.idAnggota = idAnggota;
        initComponents();
        tableModel = TableUtil.readOnlyModel(
                "ID", "NIS", "Nama", "Nominal", "Status", "Tanggal", "Keterangan", "Catatan Admin"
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

        setBackground(new java.awt.Color(255, 255, 255));

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(41, 60, 98));
        lblTitle.setText("Riwayat Pinjaman");

        spTabel.setViewportView(tbl);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle)
                    .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitle)
                .addGap(10, 10, 10)
                .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    public void load() {
        tableModel.setRowCount(0);
        try {
            List<Pinjaman> list = idAnggota > 0 ? service.getPinjamanByAnggota(idAnggota) : service.getAllPinjaman();
            for (Pinjaman p : list) {
                tableModel.addRow(new Object[]{p.getIdPinjaman(), p.getNisNisn(), p.getNamaAnggota(), p.getNominal(),
                    p.getStatus(), p.getTanggalPengajuan(), p.getKeterangan(), p.getCatatanAdmin()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JTable tbl;
    // End of variables declaration//GEN-END:variables
}
