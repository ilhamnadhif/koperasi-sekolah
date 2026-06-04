package koperasi.sekolah.view.panel;

import koperasi.sekolah.dao.BarangDAO;
import koperasi.sekolah.model.Barang;
import koperasi.sekolah.util.TableUtil;
import koperasi.sekolah.util.JasperReportManager;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LaporanStokPanel extends javax.swing.JPanel {

    private BarangDAO dao = new BarangDAO();
    private DefaultTableModel tableModel;

    public LaporanStokPanel() {
        initComponents();
        tableModel = TableUtil.readOnlyModel(
                "Kode", "Nama", "H.Beli", "H.Jual", "Stok", "Min", "Satuan", "Status Stok", "Status"
        );
        tbl.setModel(tableModel);
        tampilkan();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        btnTampilkan = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        spTabel = new javax.swing.JScrollPane();
        tbl = new javax.swing.JTable();
        lblInfo = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(41, 60, 98));
        lblTitle.setText("Laporan Stok");

        lblCari.setText("Cari:");

        lblStatus.setText("Status Stok:");

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Semua", "Stok Menipis", "Stok Habis" }));

        btnTampilkan.setText("Tampilkan");
        btnTampilkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTampilkanActionPerformed(evt);
            }
        });

        btnCetak.setText("Cetak Laporan");
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });

        spTabel.setViewportView(tbl);

        lblInfo.setForeground(new java.awt.Color(102, 102, 102));
        lblInfo.setText("Atur filter lalu Tampilkan untuk preview. Klik Cetak Laporan untuk membuka & export (PDF).");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle)
                    .addComponent(lblInfo)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCari)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lblStatus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTampilkan)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCetak)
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
                    .addComponent(lblStatus)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTampilkan)
                    .addComponent(btnCetak))
                .addGap(10, 10, 10)
                .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, 360, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(lblInfo)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnTampilkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTampilkanActionPerformed
        tampilkan();
    }//GEN-LAST:event_btnTampilkanActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        cetak();
    }//GEN-LAST:event_btnCetakActionPerformed

    /** Tentukan keterangan stok dari jumlah stok dan stok minimum. */
    private String statusStok(Barang b) {
        if (b.getStok() == 0) return "Habis";
        if (b.getStok() <= b.getStokMinimum()) return "Menipis";
        return "Aman";
    }

    /** Ambil data barang sesuai filter status stok / pencarian. */
    private List<Barang> ambilData() throws Exception {
        String status = (String) cmbStatus.getSelectedItem();
        if ("Stok Menipis".equals(status)) {
            return dao.getStokMenipis();
        }
        if ("Stok Habis".equals(status)) {
            return dao.getStokHabis();
        }
        String kata = txtCari.getText().trim();
        return kata.isEmpty() ? dao.getAll() : dao.search(kata);
    }

    /** Keterangan yang ditampilkan di judul laporan. */
    private String keteranganFilter() {
        String status = (String) cmbStatus.getSelectedItem();
        if ("Stok Menipis".equals(status)) return "Filter: Stok Menipis";
        if ("Stok Habis".equals(status)) return "Filter: Stok Habis";
        String kata = txtCari.getText().trim();
        return kata.isEmpty() ? "Semua Barang" : "Hasil pencarian: " + kata;
    }

    /** Tampilkan data ke tabel sebagai preview di panel. */
    private void tampilkan() {
        tableModel.setRowCount(0);
        try {
            for (Barang b : ambilData()) {
                tableModel.addRow(new Object[]{b.getKodeBarang(), b.getNamaBarang(), b.getHargaBeli(),
                    b.getHargaJual(), b.getStok(), b.getStokMinimum(), b.getSatuan(),
                    statusStok(b), b.getStatusBarang()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menampilkan data: " + e.getMessage());
        }
    }

    /** Cetak laporan Jasper memakai data yang sama dengan tabel. */
    private void cetak() {
        try {
            List<Barang> data = ambilData();
            if (data.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Tidak ada data barang untuk dicetak.");
                return;
            }
            Map<String, Object> parameter = new HashMap<>();
            parameter.put("KETERANGAN", keteranganFilter());

            JasperReportManager.showReportWithCollection("laporan_stok", parameter, data);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak laporan: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnTampilkan;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JTable tbl;
    private javax.swing.JTextField txtCari;
    // End of variables declaration//GEN-END:variables
}
