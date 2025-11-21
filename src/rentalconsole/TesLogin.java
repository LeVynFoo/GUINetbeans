/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package rentalconsole;
import javax.swing.JOptionPane;

public class TesLogin extends javax.swing.JFrame {

    public TesLogin() {
        initComponents();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txt_usn = new javax.swing.JTextField();
        txt_pass = new javax.swing.JPasswordField();
        RegisterButton = new javax.swing.JButton();
        LoginBtn1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txt_usn.setBackground(new java.awt.Color(0,0,0,0));
        txt_usn.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        txt_usn.setBorder(null);
        txt_usn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_usnActionPerformed(evt);
            }
        });
        getContentPane().add(txt_usn, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 322, 180, 40));

        txt_pass.setBackground(new java.awt.Color(0,0,0,0));
        txt_pass.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        txt_pass.setBorder(null);
        getContentPane().add(txt_pass, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 382, 180, 40));

        RegisterButton.setBackground(new java.awt.Color(0,0,0,0));
        RegisterButton.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        RegisterButton.setBorder(null);
        RegisterButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RegisterButtonActionPerformed(evt);
            }
        });
        getContentPane().add(RegisterButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 530, 60, 20));

        LoginBtn1.setBackground(new java.awt.Color(0,0,0,0));
        LoginBtn1.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        LoginBtn1.setBorder(null);
        LoginBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LoginBtn1ActionPerformed(evt);
            }
        });
        getContentPane().add(LoginBtn1, new org.netbeans.lib.awtextra.AbsoluteConstraints(65, 473, 270, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/rentalconsole/BG/Login-User.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void LoginBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoginBtn1ActionPerformed
    try {
        String sql = "SELECT * FROM penyewa WHERE username = ? AND password = ?";
        java.sql.Connection conn = ConnectorDB.configDB();
        java.sql.PreparedStatement pst = conn.prepareStatement(sql);

        // ambil input user
        pst.setString(1, txt_usn.getText());
        pst.setString(2, txt_pass.getText());

        java.sql.ResultSet rs = pst.executeQuery();

        if(rs.next()) {

            JOptionPane.showMessageDialog(null, "Berhasil login!");

            // Ambil ID user dari tabel penyewa
            int idUser = rs.getInt("id_penyewa");

            // Tutup halaman login
            this.dispose();

            // Buka Dashboard dengan idUser
            Dashboard db = new Dashboard(idUser);
            db.setVisible(true);

        } else {
            JOptionPane.showMessageDialog(null, "USERNAME atau password salah!");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }

    }//GEN-LAST:event_LoginBtn1ActionPerformed

    private void RegisterButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegisterButtonActionPerformed
    this.setVisible(false);
    new Register().setVisible(true);
    }//GEN-LAST:event_RegisterButtonActionPerformed

    private void txt_usnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_usnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_usnActionPerformed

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
            java.util.logging.Logger.getLogger(TesLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TesLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TesLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TesLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TesLogin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton LoginBtn1;
    private javax.swing.JButton RegisterButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPasswordField txt_pass;
    private javax.swing.JTextField txt_usn;
    // End of variables declaration//GEN-END:variables
}
