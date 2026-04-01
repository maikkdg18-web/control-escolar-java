package escena13;

import javax.swing.JFrame;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

/**
 * Ventana de perfil del docente.
 * Muestra la información personal del docente que ha iniciado sesión.
 */
public class VPDocente extends javax.swing.JFrame {

     // ID del docente logueado
    private final int idDocente;

    /**
     * Constructor que inicializa los componentes y carga los datos del docente.
     * @param idDocente ID del docente que ha iniciado sesión.
     */
    public VPDocente(int idDocente) {
        this.setTitle("Escena13 | Docente | Datos Docente ");
        setIconImage(new ImageIcon(getClass().getResource("/imagenes/icono.png")).getImage());
        initComponents();
        this.idDocente = idDocente;
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        cargarDatosDocente();
    }

    /**
     * Carga los datos del docente desde la base de datos y los muestra en pantalla.
     */
    private void cargarDatosDocente() {
        try (Connection con = ConexionBD.conectar()) {
            String sql = """
            SELECT nombre, correo, edad, sexo, direccion,
                   numero_celular, numero_emergencia
            FROM docente
            WHERE id_Docente = ?
        """;
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idDocente);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                lblBienvenida.setText("Bienvenido " + rs.getString("nombre"));
                lblNombre.setText(rs.getString("nombre"));
                lblCorreo.setText(rs.getString("correo"));
                lblEdad.setText(rs.getString("edad"));
                lblSexo.setText(rs.getString("sexo"));
                lblDireccion.setText(rs.getString("direccion"));
                lblCelular.setText(rs.getString("numero_celular"));
                lblEmergencia.setText(rs.getString("numero_emergencia"));
            } else {
                lblBienvenida.setText("Docente no encontrado");
            }
        } catch (SQLException e) {
            lblBienvenida.setText("Error al cargar datos");
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblBienvenida = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        numeroemergencia = new javax.swing.JLabel();
        lblEmergencia = new javax.swing.JLabel();
        nivel = new javax.swing.JLabel();
        lblDireccion = new javax.swing.JLabel();
        disciplina = new javax.swing.JLabel();
        lblEdad = new javax.swing.JLabel();
        lblSexo = new javax.swing.JLabel();
        edad = new javax.swing.JLabel();
        nombre = new javax.swing.JLabel();
        sexo = new javax.swing.JLabel();
        lblCorreo = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        numeroemergencia1 = new javax.swing.JLabel();
        lblCelular = new javax.swing.JLabel();
        FONDO = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        lblBienvenida.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        lblBienvenida.setForeground(new java.awt.Color(255, 255, 255));
        getContentPane().add(lblBienvenida);
        lblBienvenida.setBounds(410, 60, 900, 60);

        jButton1.setText("Cerrar Sesión...");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1);
        jButton1.setBounds(1200, 60, 140, 23);

        numeroemergencia.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        numeroemergencia.setForeground(new java.awt.Color(255, 255, 255));
        numeroemergencia.setText("NÚMERO DE EMERGENCIA:");
        getContentPane().add(numeroemergencia);
        numeroemergencia.setBounds(400, 570, 380, 25);

        lblEmergencia.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblEmergencia.setForeground(new java.awt.Color(255, 255, 255));
        lblEmergencia.setText("jLabel1");
        getContentPane().add(lblEmergencia);
        lblEmergencia.setBounds(830, 570, 300, 20);

        nivel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        nivel.setForeground(new java.awt.Color(255, 255, 255));
        nivel.setText("DIRECCIÓN:");
        getContentPane().add(nivel);
        nivel.setBounds(400, 470, 380, 25);

        lblDireccion.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblDireccion.setForeground(new java.awt.Color(255, 255, 255));
        lblDireccion.setText("jLabel1");
        getContentPane().add(lblDireccion);
        lblDireccion.setBounds(830, 470, 300, 20);

        disciplina.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        disciplina.setForeground(new java.awt.Color(255, 255, 255));
        disciplina.setText("EDAD:");
        getContentPane().add(disciplina);
        disciplina.setBounds(400, 420, 380, 25);

        lblEdad.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblEdad.setForeground(new java.awt.Color(255, 255, 255));
        lblEdad.setText("jLabel1");
        getContentPane().add(lblEdad);
        lblEdad.setBounds(830, 420, 300, 25);

        lblSexo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblSexo.setForeground(new java.awt.Color(255, 255, 255));
        lblSexo.setText("jLabel1");
        getContentPane().add(lblSexo);
        lblSexo.setBounds(830, 370, 300, 25);

        edad.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        edad.setForeground(new java.awt.Color(255, 255, 255));
        edad.setText("SEXO:");
        getContentPane().add(edad);
        edad.setBounds(400, 370, 380, 25);

        nombre.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        nombre.setForeground(new java.awt.Color(255, 255, 255));
        nombre.setText("CORREO:");
        getContentPane().add(nombre);
        nombre.setBounds(400, 270, 380, 25);

        sexo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        sexo.setForeground(new java.awt.Color(255, 255, 255));
        sexo.setText("NOMBRE:");
        getContentPane().add(sexo);
        sexo.setBounds(400, 320, 380, 25);

        lblCorreo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCorreo.setForeground(new java.awt.Color(255, 255, 255));
        lblCorreo.setText("jLabel1");
        getContentPane().add(lblCorreo);
        lblCorreo.setBounds(830, 270, 300, 25);

        lblNombre.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setText("jLabel1");
        getContentPane().add(lblNombre);
        lblNombre.setBounds(830, 320, 300, 25);

        numeroemergencia1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        numeroemergencia1.setForeground(new java.awt.Color(255, 255, 255));
        numeroemergencia1.setText("NÚMERO DE TELÉFONO:");
        getContentPane().add(numeroemergencia1);
        numeroemergencia1.setBounds(400, 520, 380, 25);

        lblCelular.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCelular.setForeground(new java.awt.Color(255, 255, 255));
        lblCelular.setText("jLabel1");
        getContentPane().add(lblCelular);
        lblCelular.setBounds(830, 520, 300, 20);

        FONDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/PANTALLANEGRA REDIMENSIONADA.png"))); // NOI18N
        FONDO.setText("jLabel1");
        getContentPane().add(FONDO);
        FONDO.setBounds(0, 0, 1390, 770);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Acción del botón "Cerrar Sesión".
     * Cierra la ventana actual y abre la ventana de login.
     */
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        new LOGIN().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(VPDocente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VPDocente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VPDocente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VPDocente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {

            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel FONDO;
    private javax.swing.JLabel disciplina;
    private javax.swing.JLabel edad;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel lblBienvenida;
    private javax.swing.JLabel lblCelular;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblEdad;
    private javax.swing.JLabel lblEmergencia;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblSexo;
    private javax.swing.JLabel nivel;
    private javax.swing.JLabel nombre;
    private javax.swing.JLabel numeroemergencia;
    private javax.swing.JLabel numeroemergencia1;
    private javax.swing.JLabel sexo;
    // End of variables declaration//GEN-END:variables
}
