package koperasi.sekolah.view.dialog;

import koperasi.sekolah.dao.AnggotaDAO;
import koperasi.sekolah.dao.UserDAO;
import koperasi.sekolah.model.Anggota;
import koperasi.sekolah.model.User;
import koperasi.sekolah.util.PasswordUtil;
import javax.swing.JOptionPane;

public class AnggotaDialog extends javax.swing.JDialog {

    private AnggotaDAO anggotaDAO = new AnggotaDAO();
    private UserDAO userDAO = new UserDAO();
    private Anggota anggota;
    private boolean confirmed;

    public AnggotaDialog(java.awt.Frame parent, Anggota anggota) {
        super(parent, true);
        this.anggota = anggota;
        this.confirmed = false;
        initComponents();
        if (anggota != null) {
            setTitle("Edit Anggota");
            txtNis.setText(anggota.getNisNisn());
            txtNis.setEditable(false);
            txtNama.setText(anggota.getNamaAnggota());
            txtKelas.setText(anggota.getKelas());
            txtHp.setText(anggota.getNoHp());
            txtAlamat.setText(anggota.getAlamat());
            txtUser.setText(anggota.getUsername());
            txtUser.setEditable(false);
            lblPass.setVisible(false);
            txtPass.setVisible(false);
        } else {
            setTitle("Tambah Anggota");
        }
        setLocationRelativeTo(parent);
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblNis = new javax.swing.JLabel();
        txtNis = new javax.swing.JTextField();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        lblKelas = new javax.swing.JLabel();
        txtKelas = new javax.swing.JTextField();
        lblHp = new javax.swing.JLabel();
        txtHp = new javax.swing.JTextField();
        lblAlamat = new javax.swing.JLabel();
        txtAlamat = new javax.swing.JTextField();
        lblUser = new javax.swing.JLabel();
        txtUser = new javax.swing.JTextField();
        lblPass = new javax.swing.JLabel();
        txtPass = new javax.swing.JPasswordField();
        btnSimpan = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        lblNis.setText("NIS/NISN:");

        lblNama.setText("Nama:");

        lblKelas.setText("Kelas:");

        lblHp.setText("No HP:");

        lblAlamat.setText("Alamat:");

        lblUser.setText("Username:");

        lblPass.setText("Password:");

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnBatal.setText("Batal");
        btnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBatalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblNis)
                    .addComponent(lblNama)
                    .addComponent(lblKelas)
                    .addComponent(lblHp)
                    .addComponent(lblAlamat)
                    .addComponent(lblUser)
                    .addComponent(lblPass))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNis, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                    .addComponent(txtNama, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                    .addComponent(txtKelas, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                    .addComponent(txtHp, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                    .addComponent(txtAlamat, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                    .addComponent(txtUser, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                    .addComponent(txtPass, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE))
                .addGap(20, 20, 20))
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNis)
                    .addComponent(txtNis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNama)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKelas)
                    .addComponent(txtKelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHp)
                    .addComponent(txtHp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAlamat)
                    .addComponent(txtAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUser)
                    .addComponent(txtUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPass)
                    .addComponent(txtPass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan)
                    .addComponent(btnBatal))
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        simpan();
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        dispose();
    }//GEN-LAST:event_btnBatalActionPerformed

    private void simpan() {
        try {
            String nis = txtNis.getText().trim();
            String nama = txtNama.getText().trim();
            String kelas = txtKelas.getText().trim();
            if (nis.isEmpty() || nama.isEmpty() || kelas.isEmpty()) {
                JOptionPane.showMessageDialog(this, "NIS, Nama, dan Kelas wajib diisi.");
                return;
            }
            if (anggota == null) {
                String u = txtUser.getText().trim();
                String p = new String(txtPass.getPassword());
                if (u.isEmpty() || p.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Username dan Password wajib diisi.");
                    return;
                }
                if (userDAO.isUsernameExists(u)) {
                    JOptionPane.showMessageDialog(this, "Username sudah ada.");
                    return;
                }
                if (anggotaDAO.isNisExists(nis)) {
                    JOptionPane.showMessageDialog(this, "NIS/NISN sudah ada.");
                    return;
                }
                User user = new User();
                user.setUsername(u);
                user.setPassword(PasswordUtil.hash(p));
                user.setRole("Anggota");
                user.setStatusUser("Aktif");
                int idUserBaru = userDAO.insertAndGetId(user);
                if (idUserBaru <= 0) {
                    JOptionPane.showMessageDialog(this, "Gagal membuat user untuk anggota.");
                    return;
                }
                Anggota a = new Anggota();
                a.setIdUser(idUserBaru);
                a.setNisNisn(nis);
                a.setNamaAnggota(nama);
                a.setKelas(kelas);
                a.setNoHp(txtHp.getText().trim());
                a.setAlamat(txtAlamat.getText().trim());
                a.setStatusAnggota("Aktif");
                anggotaDAO.insert(a);
                JOptionPane.showMessageDialog(this, "Anggota berhasil ditambahkan.");
            } else {
                anggota.setNamaAnggota(nama);
                anggota.setKelas(kelas);
                anggota.setNoHp(txtHp.getText().trim());
                anggota.setAlamat(txtAlamat.getText().trim());
                anggotaDAO.update(anggota);
                JOptionPane.showMessageDialog(this, "Data anggota berhasil diupdate.");
            }
            confirmed = true;
            dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JLabel lblAlamat;
    private javax.swing.JLabel lblHp;
    private javax.swing.JLabel lblKelas;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblNis;
    private javax.swing.JLabel lblPass;
    private javax.swing.JLabel lblUser;
    private javax.swing.JTextField txtAlamat;
    private javax.swing.JTextField txtHp;
    private javax.swing.JTextField txtKelas;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtNis;
    private javax.swing.JPasswordField txtPass;
    private javax.swing.JTextField txtUser;
    // End of variables declaration//GEN-END:variables
}
