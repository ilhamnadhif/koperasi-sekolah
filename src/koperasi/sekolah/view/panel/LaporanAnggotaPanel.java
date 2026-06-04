package koperasi.sekolah.view.panel;

import koperasi.sekolah.dao.AnggotaDAO;
import koperasi.sekolah.model.Anggota;
import koperasi.sekolah.util.TableUtil;
import koperasi.sekolah.util.JasperReportManager;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LaporanAnggotaPanel extends javax.swing.JPanel {

    private AnggotaDAO dao = new AnggotaDAO();
    private DefaultTableModel tableModel;

    public LaporanAnggotaPanel() {
        initComponents();
        tableModel = TableUtil.readOnlyModel(
                "NIS", "Nama", "Kelas", "No HP", "Alamat", "Saldo", "Status"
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
        btnTampilkan = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        spTabel = new javax.swing.JScrollPane();
        tbl = new javax.swing.JTable();
        lblInfo = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(41, 60, 98));
        lblTitle.setText("Laporan Anggota");

        lblCari.setText("Cari:");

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
        lblInfo.setText("Klik Tampilkan untuk melihat data, lalu Cetak Laporan untuk membuka & export (PDF).");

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
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    /** Ambil data anggota sesuai kata kunci pencarian (kosong = semua). */
    private List<Anggota> ambilData() throws Exception {
        String kata = txtCari.getText().trim();
        return kata.isEmpty() ? dao.getAll() : dao.search(kata);
    }

    /** Tampilkan data ke tabel sebagai preview di panel. */
    private void tampilkan() {
        tableModel.setRowCount(0);
        try {
            for (Anggota a : ambilData()) {
                tableModel.addRow(new Object[]{a.getNisNisn(), a.getNamaAnggota(), a.getKelas(),
                    a.getNoHp(), a.getAlamat(), a.getSaldoSimpanan(), a.getStatusAnggota()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menampilkan data: " + e.getMessage());
        }
    }

    /** Cetak laporan Jasper memakai data yang sama dengan tabel. */
    private void cetak() {
        try {
            List<Anggota> data = ambilData();
            if (data.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Tidak ada data anggota untuk dicetak.");
                return;
            }
            String kata = txtCari.getText().trim();
            String keterangan = kata.isEmpty() ? "Semua Anggota" : "Hasil pencarian: " + kata;

            Map<String, Object> parameter = new HashMap<>();
            parameter.put("KETERANGAN", keterangan);

            JasperReportManager.showReportWithCollection("laporan_anggota", parameter, data);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak laporan: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnTampilkan;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JTable tbl;
    private javax.swing.JTextField txtCari;
    // End of variables declaration//GEN-END:variables
}
