package koperasi.sekolah.view.panel;

import koperasi.sekolah.model.Anggota;
import koperasi.sekolah.model.Simpanan;
import koperasi.sekolah.model.User;
import koperasi.sekolah.service.SimpanPinjamService;
import javax.swing.JOptionPane;

public class AjukanSimpananPanel extends javax.swing.JPanel {

    private User currentUser;
    private Anggota anggota;
    private SimpanPinjamService service = new SimpanPinjamService();

    public AjukanSimpananPanel(User user, Anggota anggota) {
        this.currentUser = user;
        this.anggota = anggota;
        initComponents();
        if (anggota != null) {
            lblInfo.setText("Anggota: " + anggota.getNamaAnggota() + " | Saldo: Rp " + String.format("%,.0f", anggota.getSaldoSimpanan()));
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblInfo = new javax.swing.JLabel();
        lblNominal = new javax.swing.JLabel();
        txtNominal = new javax.swing.JTextField();
        lblKeterangan = new javax.swing.JLabel();
        spKet = new javax.swing.JScrollPane();
        txtKeterangan = new javax.swing.JTextArea();
        btnAjukan = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(41, 60, 98));
        lblTitle.setText("Ajukan Simpanan");

        lblInfo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblInfo.setText(" ");

        lblNominal.setText("Nominal (Rp):");

        lblKeterangan.setText("Keterangan:");

        txtKeterangan.setColumns(20);
        txtKeterangan.setRows(3);
        spKet.setViewportView(txtKeterangan);

        btnAjukan.setText("Ajukan");
        btnAjukan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAjukanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle)
                    .addComponent(lblInfo)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblNominal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNominal, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblKeterangan)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spKet, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnAjukan, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lblTitle)
                .addGap(10, 10, 10)
                .addComponent(lblInfo)
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNominal)
                    .addComponent(txtNominal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKeterangan)
                    .addComponent(spKet, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addComponent(btnAjukan)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnAjukanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjukanActionPerformed
        ajukan();
    }//GEN-LAST:event_btnAjukanActionPerformed

    private void ajukan() {
        try {
            double n = Double.parseDouble(txtNominal.getText().trim());
            if (n <= 0) {
                JOptionPane.showMessageDialog(this, "Nominal harus lebih besar dari 0.");
                return;
            }
            if (anggota == null) {
                JOptionPane.showMessageDialog(this, "Data anggota tidak ditemukan.");
                return;
            }
            Simpanan s = new Simpanan();
            s.setIdAnggota(anggota.getIdAnggota());
            s.setNominal(n);
            s.setKeterangan(txtKeterangan.getText().trim());
            service.ajukanSimpanan(s);
            JOptionPane.showMessageDialog(this, "Pengajuan simpanan berhasil.");
            txtNominal.setText("");
            txtKeterangan.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nominal harus berupa angka.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAjukan;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblKeterangan;
    private javax.swing.JLabel lblNominal;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane spKet;
    private javax.swing.JTextArea txtKeterangan;
    private javax.swing.JTextField txtNominal;
    // End of variables declaration//GEN-END:variables
}
