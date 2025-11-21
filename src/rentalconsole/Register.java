package rentalconsole;

import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import java.sql.ResultSet;


public class Register extends javax.swing.JFrame {

    public Register() {
        initComponents();
        signupEvent();
    }
    
private void signupEvent() {
    sigupBtn.addActionListener((evt) -> {
        registerUser();
    });
}
    private void registerUser() {
    try {

        // Validasi input tidak boleh kosong
        if (txt_usn.getText().isEmpty() || txt_pass.getText().isEmpty()
            || txt_nama.getText().isEmpty() || txt_telp.getText().isEmpty()
            || txt_alamat.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, 
                "Semua kolom harus diisi!", 
                "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Connection conn = ConnectorDB.configDB();

        // CEK USERNAME SUDAH ADA BELUM
        String checkSql = "SELECT * FROM penyewa WHERE username = ?";
        PreparedStatement check = conn.prepareStatement(checkSql);
        check.setString(1, txt_usn.getText());
        ResultSet rs = check.executeQuery();

        if (rs.next()) {
            JOptionPane.showMessageDialog(this, 
                "Username sudah digunakan!", 
                "Gagal", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // SQL untuk INSERT DATA BARU
        String sql = "INSERT INTO penyewa (nama, username, password, alamat, no_telp) "
                   + "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, txt_nama.getText());
        pst.setString(2, txt_usn.getText());
        pst.setString(3, txt_pass.getText());
        pst.setString(4, txt_alamat.getText());
        pst.setString(5, txt_telp.getText());

        pst.executeUpdate();

        JOptionPane.showMessageDialog(this, 
                "Registrasi Berhasil!", 
                "Sukses", JOptionPane.INFORMATION_MESSAGE);

        this.dispose();
        new TesLogin().setVisible(true);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, 
            "Gagal register: " + e.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txt_pass = new javax.swing.JTextField();
        txt_usn = new javax.swing.JTextField();
        txt_telp = new javax.swing.JTextField();
        txt_nama = new javax.swing.JTextField();
        txt_alamat = new javax.swing.JTextField();
        sigupBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txt_pass.setBackground(new java.awt.Color(0,0,0,0));
        txt_pass.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        txt_pass.setBorder(null);
        txt_pass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_passActionPerformed(evt);
            }
        });
        getContentPane().add(txt_pass, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 440, 190, 20));

        txt_usn.setBackground(new java.awt.Color(0,0,0,0));
        txt_usn.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        txt_usn.setBorder(null);
        txt_usn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_usnActionPerformed(evt);
            }
        });
        getContentPane().add(txt_usn, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 220, 190, 20));

        txt_telp.setBackground(new java.awt.Color(0,0,0,0));
        txt_telp.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        txt_telp.setBorder(null);
        txt_telp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_telpActionPerformed(evt);
            }
        });
        getContentPane().add(txt_telp, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 270, 190, 30));

        txt_nama.setBackground(new java.awt.Color(0,0,0,0));
        txt_nama.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        txt_nama.setBorder(null);
        txt_nama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_namaActionPerformed(evt);
            }
        });
        getContentPane().add(txt_nama, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 330, 190, 20));

        txt_alamat.setBackground(new java.awt.Color(0,0,0,0));
        txt_alamat.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        txt_alamat.setBorder(null);
        txt_alamat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_alamatActionPerformed(evt);
            }
        });
        getContentPane().add(txt_alamat, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 380, 190, 30));

        sigupBtn.setBackground(new java.awt.Color(0,0,0,0));
        sigupBtn.setBorder(null);
        getContentPane().add(sigupBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 520, 290, 50));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/rentalconsole/BG/Register-User.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txt_passActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_passActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_passActionPerformed

    private void txt_usnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_usnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_usnActionPerformed

    private void txt_telpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_telpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_telpActionPerformed

    private void txt_namaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_namaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_namaActionPerformed

    private void txt_alamatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_alamatActionPerformed

    }//GEN-LAST:event_txt_alamatActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Register().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton sigupBtn;
    private javax.swing.JTextField txt_alamat;
    private javax.swing.JTextField txt_nama;
    private javax.swing.JTextField txt_pass;
    private javax.swing.JTextField txt_telp;
    private javax.swing.JTextField txt_usn;
    // End of variables declaration//GEN-END:variables
}
