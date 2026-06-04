package koperasi.sekolah.view.panel;

import koperasi.sekolah.dao.PembelianDAO;
import koperasi.sekolah.model.Pembelian;
import koperasi.sekolah.util.TableUtil;
import koperasi.sekolah.util.JasperReportManager;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LaporanPembelianPanel extends javax.swing.JPanel {

    private PembelianDAO dao = new PembelianDAO();
    private DefaultTableModel tableModel;

    public LaporanPembelianPanel() {
        initComponents();
        tableModel = TableUtil.readOnlyModel(
                "ID", "Tanggal", "Supplier", "User", "Total"
        );
        tbl.setModel(tableModel);
        tampilkan();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblStart = new javax.swing.JLabel();
        txtStart = new javax.swing.JTextField();
        lblEnd = new javax.swing.JLabel();
        txtEnd = new javax.swing.JTextField();
        btnTampilkan = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        spTabel = new javax.swing.JScrollPane();
        tbl = new javax.swing.JTable();
        lblInfo = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(41, 60, 98));
        lblTitle.setText("Laporan Pembelian");

        lblStart.setText("Dari (YYYY-MM-DD):");

        txtStart.setColumns(10);

        lblEnd.setText("Sampai:");

        txtEnd.setColumns(10);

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
        lblInfo.setText("Kosongkan tanggal untuk semua data. Tampilkan untuk preview, Cetak Laporan untuk export (PDF).");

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
                        .addComponent(lblStart)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtStart, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lblEnd)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtEnd, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(lblStart)
                    .addComponent(txtStart, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEnd)
                    .addComponent(txtEnd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    /**
     * Ambil data pembelian. Jika tanggal kosong = semua data,
     * jika diisi = difilter berdasarkan rentang tanggal.
     */
    private List<Pembelian> ambilData() throws Exception {
        String dari = txtStart.getText().trim();
        String sampai = txtEnd.getText().trim();
        if (dari.isEmpty() && sampai.isEmpty()) {
            return dao.getAll();
        }
        Date awal = Date.valueOf(dari);
        Date akhir = Date.valueOf(sampai);
        return dao.searchByDate(awal, akhir);
    }

    /** Tampilkan data ke tabel sebagai preview di panel. */
    private void tampilkan() {
        tableModel.setRowCount(0);
        try {
            for (Pembelian p : ambilData()) {
                tableModel.addRow(new Object[]{p.getIdPembelian(), p.getTanggal(),
                    p.getNamaSupplier(), p.getUsername(), p.getTotal()});
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Format tanggal harus YYYY-MM-DD.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menampilkan data: " + e.getMessage());
        }
    }

    /** Cetak laporan Jasper memakai data yang sama dengan tabel. */
    private void cetak() {
        try {
            List<Pembelian> data = ambilData();
            if (data.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Tidak ada data pembelian untuk dicetak.");
                return;
            }
            String dari = txtStart.getText().trim();
            String sampai = txtEnd.getText().trim();
            String keterangan = (dari.isEmpty() && sampai.isEmpty())
                    ? "Semua Data Pembelian"
                    : "Periode: " + dari + " s/d " + sampai;

            Map<String, Object> parameter = new HashMap<>();
            parameter.put("KETERANGAN", keterangan);

            JasperReportManager.showReportWithCollection("laporan_pembelian", parameter, data);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Format tanggal harus YYYY-MM-DD.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak laporan: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnTampilkan;
    private javax.swing.JLabel lblEnd;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblStart;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JTable tbl;
    private javax.swing.JTextField txtEnd;
    private javax.swing.JTextField txtStart;
    // End of variables declaration//GEN-END:variables
}
