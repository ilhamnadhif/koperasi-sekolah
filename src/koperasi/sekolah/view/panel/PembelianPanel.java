package koperasi.sekolah.view.panel;

import koperasi.sekolah.dao.BarangDAO;
import koperasi.sekolah.dao.SupplierDAO;
import koperasi.sekolah.model.Barang;
import koperasi.sekolah.model.DetailPembelian;
import koperasi.sekolah.model.Pembelian;
import koperasi.sekolah.model.SupplierModel;
import koperasi.sekolah.model.User;
import koperasi.sekolah.service.PembelianService;
import koperasi.sekolah.util.TableUtil;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;

public class PembelianPanel extends javax.swing.JPanel {

    private User currentUser;
    private SupplierModel currentSupplier;
    private PembelianService service = new PembelianService();
    private BarangDAO barangDAO = new BarangDAO();
    private SupplierDAO supplierDAO = new SupplierDAO();
    private DefaultTableModel detailModel;
    private List<DetailPembelian> cart = new ArrayList<>();

    public PembelianPanel(User user, SupplierModel supplier) {
        this.currentUser = user;
        this.currentSupplier = supplier;
        initComponents();
        detailModel = TableUtil.readOnlyModel(
                "#", "Kode", "Nama", "Harga Beli", "Qty", "Subtotal"
        );
        tblDetail.setModel(detailModel);
        loadBarang();
        loadSupplier();
        if (supplier != null) {
            cmbSupplier.setEnabled(false);
            lblTitle.setText("Input Pembelian Barang");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblSupplier = new javax.swing.JLabel();
        cmbSupplier = new javax.swing.JComboBox<>();
        lblBarang = new javax.swing.JLabel();
        cmbBarang = new javax.swing.JComboBox<>();
        lblQty = new javax.swing.JLabel();
        txtQty = new javax.swing.JTextField();
        lblHargaBeli = new javax.swing.JLabel();
        txtHargaBeli = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        spTabel = new javax.swing.JScrollPane();
        tblDetail = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();
        btnHapus = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(41, 60, 98));
        lblTitle.setText("Pembelian");

        lblSupplier.setText("Supplier:");

        lblBarang.setText("Barang:");

        lblQty.setText("Qty:");

        lblHargaBeli.setText("Harga Beli:");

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

        btnSimpan.setText("Simpan");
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
                        .addComponent(lblSupplier)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbSupplier, 0, 220, Short.MAX_VALUE)
                        .addGap(20, 20, 20)
                        .addComponent(lblBarang)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbBarang, 0, 220, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblQty)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtQty, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(lblHargaBeli)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtHargaBeli, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(lblSupplier)
                    .addComponent(cmbSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBarang)
                    .addComponent(cmbBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblQty)
                    .addComponent(txtQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHargaBeli)
                    .addComponent(txtHargaBeli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTambah))
                .addGap(10, 10, 10)
                .addComponent(spTabel, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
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
        tambah();
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        hapus();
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

    private void loadSupplier() {
        try {
            for (SupplierModel s : supplierDAO.getAllActive()) cmbSupplier.addItem(s);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
        }
    }

    private void tambah() {
        Barang b = (Barang) cmbBarang.getSelectedItem();
        if (b == null) {
            JOptionPane.showMessageDialog(this, "Pilih barang.");
            return;
        }
        try {
            int qty = Integer.parseInt(txtQty.getText().trim());
            double hb = Double.parseDouble(txtHargaBeli.getText().trim());
            if (qty <= 0) {
                JOptionPane.showMessageDialog(this, "Qty harus lebih besar dari 0.");
                return;
            }
            if (hb < 0) {
                JOptionPane.showMessageDialog(this, "Harga beli tidak boleh minus.");
                return;
            }
            double sub = hb * qty;
            DetailPembelian d = new DetailPembelian();
            d.setIdBarang(b.getIdBarang());
            d.setQty(qty);
            d.setHargaBeli(hb);
            d.setSubtotal(sub);
            d.setKodeBarang(b.getKodeBarang());
            d.setNamaBarang(b.getNamaBarang());
            cart.add(d);
            refreshCart();
            txtQty.setText("");
            txtHargaBeli.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Input harus berupa angka.");
        }
    }

    private void hapus() {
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
            DetailPembelian d = cart.get(i);
            detailModel.addRow(new Object[]{i + 1, d.getKodeBarang(), d.getNamaBarang(), d.getHargaBeli(), d.getQty(), d.getSubtotal()});
            t += d.getSubtotal();
        }
        lblTotal.setText("Total: Rp " + String.format("%,.0f", t));
    }

    private void simpan() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keranjang kosong.");
            return;
        }
        SupplierModel s = (SupplierModel) cmbSupplier.getSelectedItem();
        if (s == null) {
            JOptionPane.showMessageDialog(this, "Pilih supplier.");
            return;
        }
        try {
            Pembelian p = new Pembelian();
            p.setIdUser(currentUser.getIdUser());
            p.setIdSupplier(s.getIdSupplier());
            service.simpanPembelian(p, cart);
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
    private javax.swing.JComboBox<Barang> cmbBarang;
    private javax.swing.JComboBox<SupplierModel> cmbSupplier;
    private javax.swing.JLabel lblBarang;
    private javax.swing.JLabel lblHargaBeli;
    private javax.swing.JLabel lblQty;
    private javax.swing.JLabel lblSupplier;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JTable tblDetail;
    private javax.swing.JTextField txtHargaBeli;
    private javax.swing.JTextField txtQty;
    // End of variables declaration//GEN-END:variables
}
