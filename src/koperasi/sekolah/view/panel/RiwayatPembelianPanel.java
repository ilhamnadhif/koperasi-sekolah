package koperasi.sekolah.view.panel;

import koperasi.sekolah.dao.PembelianDAO;
import koperasi.sekolah.model.Pembelian;
import koperasi.sekolah.model.User;
import koperasi.sekolah.util.TableUtil;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class RiwayatPembelianPanel extends javax.swing.JPanel {

    private User currentUser;
    private int idSupplier;
    private PembelianDAO dao = new PembelianDAO();
    private DefaultTableModel tableModel;

    public RiwayatPembelianPanel(User user, int idSupplier) {
        this.currentUser = user;
        this.idSupplier = idSupplier;
        initComponents();
        tableModel = TableUtil.readOnlyModel(
                "ID", "Tanggal", "Supplier", "User", "Total"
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
        lblTitle.setText("Riwayat Pembelian");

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
            List<Pembelian> list = dao.getBySupplierId(idSupplier);
            for (Pembelian p : list) {
                tableModel.addRow(new Object[]{p.getIdPembelian(), p.getTanggal(), p.getNamaSupplier(), p.getUsername(), p.getTotal()});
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
