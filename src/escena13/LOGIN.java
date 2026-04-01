package escena13;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class LOGIN extends javax.swing.JFrame {

    /**
     * Constructor de la clase LOGIN.
     * Inicializa los componentes y carga el comboBox con los tipos de usuario.
     */
    public LOGIN() {
        this.setTitle("Escena13 | Iniciar Sesion ");
        setIconImage(new ImageIcon(getClass().getResource("/imagenes/icono.png")).getImage());
        initComponents();
        cargarComboUsuarios();
        setLocationRelativeTo(null);
    }

    /**
     * Carga las opciones de usuario en el comboBox.
     */
    private void cargarComboUsuarios() {
        combotipousuario.removeAllItems();
        combotipousuario.addItem("Docente");
        combotipousuario.addItem("Alumno");
        combotipousuario.addItem("Control_escolar");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        combotipousuario = new javax.swing.JComboBox<>();
        lblUSER = new javax.swing.JLabel();
        LBLPASS = new javax.swing.JLabel();
        txtemail = new javax.swing.JTextField();
        txtcontrasena = new javax.swing.JPasswordField();
        btningresar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setText("Sesion:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, -1, -1));

        combotipousuario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Docente", "Alumno", "Control_escolar" }));
        combotipousuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combotipousuarioActionPerformed(evt);
            }
        });
        getContentPane().add(combotipousuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 280, -1, -1));

        lblUSER.setText("Correo:");
        getContentPane().add(lblUSER, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 200, -1, -1));

        LBLPASS.setText("Password:");
        getContentPane().add(LBLPASS, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 240, -1, -1));

        txtemail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtemailActionPerformed(evt);
            }
        });
        getContentPane().add(txtemail, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 200, 110, 20));
        getContentPane().add(txtcontrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 240, 110, 20));

        btningresar.setText("Entrar");
        btningresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btningresarActionPerformed(evt);
            }
        });
        getContentPane().add(btningresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 310, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/sedtgsdfds.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 330, 430));

        pack();
    }// </editor-fold>//GEN-END:initComponents


     // Evento al presionar el botón de ingreso
    private void btningresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btningresarActionPerformed
        String tipoUsuario = combotipousuario.getSelectedItem().toString();
        String usuarioMySQL = txtemail.getText().trim();
        String contrasena = new String(txtcontrasena.getPassword()).trim();

        UsuarioDAO dao = new UsuarioDAO();
        boolean acceso = dao.validarLogin(tipoUsuario, usuarioMySQL, contrasena);

        // Verifica si el usuario es Control_escolar con las credenciales específicas
        if (tipoUsuario.equals("Control_escolar") && usuarioMySQL.equalsIgnoreCase("Control_escolar@localhost") && contrasena.equals("123")) {
            JOptionPane.showMessageDialog(this, "Bienvenido Control Escolar (Administrador)");
            new VPrincipal(tipoUsuario).setVisible(true);
            this.dispose();
            return;
        }

        // Si las credenciales son válidas
        if (acceso) {
            JOptionPane.showMessageDialog(this, "Bienvenido " + tipoUsuario);

            switch (tipoUsuario) {
                case "Alumno" -> {
                    int idAlumno = dao.obtenerIDUsuario(tipoUsuario, usuarioMySQL, contrasena);
                    new VPAlumno(idAlumno).setVisible(true); // Muestra la ventana de perfil del alumno
                }
                case "Docente" -> {
                    int idDocente = dao.obtenerIDUsuario(tipoUsuario, usuarioMySQL, contrasena);
                    new VPDocente(idDocente).setVisible(true); // Muestra la ventana de perfil del docente
                }
                default -> new VPrincipal(tipoUsuario).setVisible(true); // Muestra la ventana principal
            }

            this.dispose(); // Cierra la ventana de login
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña inválidos.");
        }
    }//GEN-LAST:event_btningresarActionPerformed

    private void txtemailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtemailActionPerformed
        
    }//GEN-LAST:event_txtemailActionPerformed

    private void combotipousuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combotipousuarioActionPerformed
        
    }//GEN-LAST:event_combotipousuarioActionPerformed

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
            java.util.logging.Logger.getLogger(LOGIN.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LOGIN.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LOGIN.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LOGIN.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new LOGIN().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LBLPASS;
    private javax.swing.JButton btningresar;
    private javax.swing.JComboBox<String> combotipousuario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel lblUSER;
    private javax.swing.JPasswordField txtcontrasena;
    private javax.swing.JTextField txtemail;
    // End of variables declaration//GEN-END:variables
}
