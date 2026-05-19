package koperasi.sekolah.view.panel;

import koperasi.sekolah.dao.AnggotaDAO;
import koperasi.sekolah.dao.BarangDAO;
import koperasi.sekolah.model.Anggota;
import koperasi.sekolah.model.Barang;
import koperasi.sekolah.model.DetailPenjualan;
import koperasi.sekolah.model.Penjualan;
import koperasi.sekolah.model.User;
import koperasi.sekolah.service.PenjualanService;
import koperasi.sekolah.util.TableUtil;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;

public class PenjualanPanel extends javax.swing.JPanel {

    private User currentUser;
    private Anggota currentAnggota;
    private PenjualanService service = new PenjualanService();
    private BarangDAO barangDAO = new BarangDAO();
    private AnggotaDAO anggotaDAO = new AnggotaDAO();
    private DefaultTableModel detailModel;
    private List<DetailPenjualan> cart = new ArrayList<>();

    public PenjualanPanel(User user, Anggota anggota) {
        this.currentUser = user;
        this.currentAnggota = anggota;
        initComponents();
        detailModel = TableUtil.readOnlyModel(
                "#", "Kode", "Nama", "Harga", "Qty", "Subtotal"
        );
        tblDetail.setModel(detailModel);
        loadBarang();
        loadAnggota();
        if (anggota != null) {
            cmbAnggota.setEnabled(false);
            txtNamaPembeli.setEnabled(false);
        }
        if ("Anggota".equals(user.getRole())) {
            cmbAnggota.setVisible(false);
            lblAnggota.setVisible(false);
            txtNamaPembeli.setVisible(false);
            lblNamaPembeli.setVisible(false);
            lblTitle.setText("Pembelian Barang");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblBarang = new javax.swing.JLabel();
        cmbBarang = new javax.swing.JComboBox<>();
        lblAnggota = new javax.swing.JLabel();
        cmbAnggota = new javax.swing.JComboBox<>();
        lblNamaPembeli = new javax.swing.JLabel();
        txtNamaPembeli = new javax.swing.JTextField();
        lblQty = new javax.swing.JLabel();
        txtQty = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        spTabel = new javax.swing.JScrollPane();
        tblDetail = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();
        btnHapus = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(41, 60, 98));
        lblTitle.setText("Penjualan");

        lblBarang.setText("Barang:");

        lblAnggota.setText("Anggota:");

        lblNamaPembeli.setText("Nama Pembeli:");

        lblQty.setText("Qty:");

        btnTambah.setText("Tambah");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        spTabel.setViewportView(tblDetail);

        lblTotal.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblTotal.setText("Total: Rp 0");

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnSimpan.setText("Simpan Transaksi");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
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
                        .addComponent(lblBarang)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbBarang, 0, 220, Short.MAX_VALUE)
                        .addGap(20, 20, 20)
                        .addComponent(lblAnggota)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbAnggota, 0, 200, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblNamaPembeli)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNamaPembeli, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblQty)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtQty, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTambah)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
                    .addComponent(lblTotal)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnHapus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSimpan)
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
                    .addComponent(lblBarang)
                    .addComponent(cmbBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAnggota)
                    .addComponent(cmbAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNamaPembeli)
                    .addComponent(txtNamaPembeli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblQty)
                    .addComponent(txtQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTambah))
                .addGap(10, 10, 10)
                .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                .addGap(5, 5, 5)
                .addComponent(lblTotal)
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHapus)
                    .addComponent(btnSimpan))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        tambahItem();
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        hapusItem();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        simpan();
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void loadBarang() {
        try {
            for (Barang b : barangDAO.getAllActive()) cmbBarang.addItem(b);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
        }
    }

    private void loadAnggota() {
        if (!"Anggota".equals(currentUser.getRole())) {
            cmbAnggota.addItem(null);
            try {
                for (Anggota a : anggotaDAO.getAllActive()) cmbAnggota.addItem(a);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
            }
        }
    }

    private void tambahItem() {
        Barang b = (Barang) cmbBarang.getSelectedItem();
        if (b == null) {
            JOptionPane.showMessageDialog(this, "Pilih barang.");
            return;
        }
        try {
            int qty = Integer.parseInt(txtQty.getText().trim());
            if (qty <= 0) {
                JOptionPane.showMessageDialog(this, "Qty harus lebih besar dari 0.");
                return;
            }
            if (qty > b.getStok()) {
                JOptionPane.showMessageDialog(this, "Stok tidak cukup.");
                return;
            }
            double sub = b.getHargaJual() * qty;
            DetailPenjualan d = new DetailPenjualan();
            d.setIdBarang(b.getIdBarang());
            d.setQty(qty);
            d.setHargaJual(b.getHargaJual());
            d.setSubtotal(sub);
            d.setKodeBarang(b.getKodeBarang());
            d.setNamaBarang(b.getNamaBarang());
            cart.add(d);
            refreshCart();
            txtQty.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Qty harus berupa angka.");
        }
    }

    private void hapusItem() {
        int r = tblDetail.getSelectedRow();
        if (r >= 0) {
            cart.remove(r);
            refreshCart();
        } else {
            JOptionPane.showMessageDialog(this, "Pilih item.");
        }
    }

    private void refreshCart() {
        detailModel.setRowCount(0);
        double t = 0;
        for (int i = 0; i < cart.size(); i++) {
            DetailPenjualan d = cart.get(i);
            detailModel.addRow(new Object[]{i + 1, d.getKodeBarang(), d.getNamaBarang(), d.getHargaJual(), d.getQty(), d.getSubtotal()});
            t += d.getSubtotal();
        }
        lblTotal.setText("Total: Rp " + String.format("%,.0f", t));
    }

    private void simpan() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keranjang kosong.");
            return;
        }
        try {
            Penjualan p = new Penjualan();
            p.setIdUser(currentUser.getIdUser());
            if ("Anggota".equals(currentUser.getRole()) && currentAnggota != null) {
                p.setIdAnggota(currentAnggota.getIdAnggota());
                p.setNamaPembeli(currentAnggota.getNamaAnggota());
            } else {
                Anggota a = (Anggota) cmbAnggota.getSelectedItem();
                if (a != null) {
                    p.setIdAnggota(a.getIdAnggota());
                    p.setNamaPembeli(a.getNamaAnggota());
                } else {
                    String nm = txtNamaPembeli.getText().trim();
                    p.setNamaPembeli(nm.isEmpty() ? "Umum" : nm);
                }
            }
            service.simpanPenjualan(p, cart);
            JOptionPane.showMessageDialog(this, "Transaksi berhasil!");
            cart.clear();
            refreshCart();
            cmbBarang.removeAllItems();
            loadBarang();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnTambah;
    private javax.swing.JComboBox<Anggota> cmbAnggota;
    private javax.swing.JComboBox<Barang> cmbBarang;
    private javax.swing.JLabel lblAnggota;
    private javax.swing.JLabel lblBarang;
    private javax.swing.JLabel lblNamaPembeli;
    private javax.swing.JLabel lblQty;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JTable tblDetail;
    private javax.swing.JTextField txtNamaPembeli;
    private javax.swing.JTextField txtQty;
    // End of variables declaration//GEN-END:variables
}
