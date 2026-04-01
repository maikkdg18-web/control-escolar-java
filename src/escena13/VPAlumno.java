package escena13;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

/**
 * Ventana de perfil del alumno. Muestra la información personal del alumno que ha iniciado sesión.
 */
public class VPAlumno extends javax.swing.JFrame {

    // ID del alumno que inició sesión
    private final int idAlumno;

    /**
     * Constructor de la ventana de perfil del alumno.
     * @param idAlumno ID del alumno que inició sesión
     */
    public VPAlumno(int idAlumno) {
        this.setTitle("Escena13 | Alumno | Datos Alumno");
        setIconImage(new ImageIcon(getClass().getResource("/imagenes/icono.png")).getImage());
        initComponents();
        this.idAlumno = idAlumno;
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        cargarDatosAlumno();
    }

    /**
     * Carga los datos del alumno desde la base de datos y los muestra en la interfaz.
     */
    private void cargarDatosAlumno() {
        try (Connection con = ConexionBD.conectar()) {
            String sql = """
            SELECT a.nombre, a.correo, a.edad, a.sexo, a.direccion,
                   a.nombre_tutor, a.numero_celular, a.numero_de_emergencia,
                   d.nombre AS disciplina, d.nivel
            FROM alumno a
            LEFT JOIN disciplina d ON a.id_Disciplina = d.id_Disciplina
            WHERE id_Alumno = ?
        """;
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idAlumno);
            ResultSet rs = ps.executeQuery();

            // Si se encuentra al alumno, se muestran sus datos
            if (rs.next()) {
                lblBienvenida.setText("Bienvenido " + rs.getString("nombre"));
                lblNombre.setText(rs.getString("nombre"));
                lblCorreo.setText(rs.getString("correo"));
                lblEdad.setText(rs.getString("edad"));
                lblSexo.setText(rs.getString("sexo"));
                lblDireccion.setText(rs.getString("direccion"));
                lblTutor.setText(rs.getString("nombre_tutor"));
                lblCelular.setText(rs.getString("numero_celular"));
                lblEmergencia.setText(rs.getString("numero_de_emergencia"));
                lblDisciplina.setText(rs.getString("disciplina"));
                lblNivel.setText(rs.getString("nivel"));
            } else {
                lblBienvenida.setText("Alumno no encontrado");
            }
        } catch (SQLException e) {
            lblBienvenida.setText("Error al cargar datos");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblBienvenida = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        lblNombre = new javax.swing.JLabel();
        lblCorreo = new javax.swing.JLabel();
        lblEdad = new javax.swing.JLabel();
        lblSexo = new javax.swing.JLabel();
        lblDireccion = new javax.swing.JLabel();
        lblDisciplina = new javax.swing.JLabel();
        lblNivel = new javax.swing.JLabel();
        lblTutor = new javax.swing.JLabel();
        lblCelular = new javax.swing.JLabel();
        lblEmergencia = new javax.swing.JLabel();
        correo = new javax.swing.JLabel();
        nombre = new javax.swing.JLabel();
        sexo = new javax.swing.JLabel();
        edad = new javax.swing.JLabel();
        disciplina = new javax.swing.JLabel();
        direccion = new javax.swing.JLabel();
        nivel = new javax.swing.JLabel();
        numero = new javax.swing.JLabel();
        numeroemergencia = new javax.swing.JLabel();
        tutor = new javax.swing.JLabel();
        FONDO = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        lblBienvenida.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        lblBienvenida.setForeground(new java.awt.Color(255, 255, 255));
        getContentPane().add(lblBienvenida);
        lblBienvenida.setBounds(320, 50, 900, 60);

        jButton1.setText("Cerrar Sesión...");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1);
        jButton1.setBounds(1200, 60, 140, 23);

        lblNombre.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setText("jLabel1");
        getContentPane().add(lblNombre);
        lblNombre.setBounds(740, 270, 300, 25);

        lblCorreo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCorreo.setForeground(new java.awt.Color(255, 255, 255));
        lblCorreo.setText("jLabel1");
        getContentPane().add(lblCorreo);
        lblCorreo.setBounds(740, 230, 300, 25);

        lblEdad.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblEdad.setForeground(new java.awt.Color(255, 255, 255));
        lblEdad.setText("jLabel1");
        getContentPane().add(lblEdad);
        lblEdad.setBounds(740, 350, 300, 25);

        lblSexo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblSexo.setForeground(new java.awt.Color(255, 255, 255));
        lblSexo.setText("jLabel1");
        getContentPane().add(lblSexo);
        lblSexo.setBounds(740, 310, 300, 25);

        lblDireccion.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblDireccion.setForeground(new java.awt.Color(255, 255, 255));
        lblDireccion.setText("jLabel1");
        getContentPane().add(lblDireccion);
        lblDireccion.setBounds(740, 430, 300, 20);

        lblDisciplina.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblDisciplina.setForeground(new java.awt.Color(255, 255, 255));
        lblDisciplina.setText("jLabel1");
        getContentPane().add(lblDisciplina);
        lblDisciplina.setBounds(740, 390, 300, 20);

        lblNivel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblNivel.setForeground(new java.awt.Color(255, 255, 255));
        lblNivel.setText("jLabel1");
        getContentPane().add(lblNivel);
        lblNivel.setBounds(740, 470, 300, 20);

        lblTutor.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTutor.setForeground(new java.awt.Color(255, 255, 255));
        lblTutor.setText("jLabel1");
        getContentPane().add(lblTutor);
        lblTutor.setBounds(740, 580, 300, 20);

        lblCelular.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCelular.setForeground(new java.awt.Color(255, 255, 255));
        lblCelular.setText("jLabel1");
        getContentPane().add(lblCelular);
        lblCelular.setBounds(740, 510, 300, 20);

        lblEmergencia.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblEmergencia.setForeground(new java.awt.Color(255, 255, 255));
        lblEmergencia.setText("jLabel1");
        getContentPane().add(lblEmergencia);
        lblEmergencia.setBounds(740, 540, 300, 25);

        correo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        correo.setForeground(new java.awt.Color(255, 255, 255));
        correo.setText("TUTOR:");
        getContentPane().add(correo);
        correo.setBounds(310, 580, 380, 25);

        nombre.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        nombre.setForeground(new java.awt.Color(255, 255, 255));
        nombre.setText("CORREO:");
        getContentPane().add(nombre);
        nombre.setBounds(310, 230, 380, 25);

        sexo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        sexo.setForeground(new java.awt.Color(255, 255, 255));
        sexo.setText("NOMBRE:");
        getContentPane().add(sexo);
        sexo.setBounds(310, 270, 380, 25);

        edad.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        edad.setForeground(new java.awt.Color(255, 255, 255));
        edad.setText("SEXO:");
        getContentPane().add(edad);
        edad.setBounds(310, 310, 380, 25);

        disciplina.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        disciplina.setForeground(new java.awt.Color(255, 255, 255));
        disciplina.setText("EDAD:");
        getContentPane().add(disciplina);
        disciplina.setBounds(310, 350, 380, 25);

        direccion.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        direccion.setForeground(new java.awt.Color(255, 255, 255));
        direccion.setText("DISCIPLINA:");
        getContentPane().add(direccion);
        direccion.setBounds(310, 390, 380, 25);

        nivel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        nivel.setForeground(new java.awt.Color(255, 255, 255));
        nivel.setText("DIRECCIÓN:");
        getContentPane().add(nivel);
        nivel.setBounds(310, 430, 380, 25);

        numero.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        numero.setForeground(new java.awt.Color(255, 255, 255));
        numero.setText("NIVEL:");
        getContentPane().add(numero);
        numero.setBounds(310, 470, 380, 25);

        numeroemergencia.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        numeroemergencia.setForeground(new java.awt.Color(255, 255, 255));
        numeroemergencia.setText("NÚMERO DE TELÉFONO:");
        getContentPane().add(numeroemergencia);
        numeroemergencia.setBounds(310, 510, 380, 25);

        tutor.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        tutor.setForeground(new java.awt.Color(255, 255, 255));
        tutor.setText("NÚMERO DE EMERGENCIA:");
        getContentPane().add(tutor);
        tutor.setBounds(310, 540, 380, 25);

        FONDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/PANTALLANEGRA REDIMENSIONADA.png"))); // NOI18N
        FONDO.setText("jLabel1");
        getContentPane().add(FONDO);
        FONDO.setBounds(0, 0, 1390, 770);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Acción del botón "Cerrar Sesión". Regresa a la ventana de inicio de sesión.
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
            java.util.logging.Logger.getLogger(VPAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VPAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VPAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VPAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    private javax.swing.JLabel correo;
    private javax.swing.JLabel direccion;
    private javax.swing.JLabel disciplina;
    private javax.swing.JLabel edad;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel lblBienvenida;
    private javax.swing.JLabel lblCelular;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblDisciplina;
    private javax.swing.JLabel lblEdad;
    private javax.swing.JLabel lblEmergencia;
    private javax.swing.JLabel lblNivel;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblSexo;
    private javax.swing.JLabel lblTutor;
    private javax.swing.JLabel nivel;
    private javax.swing.JLabel nombre;
    private javax.swing.JLabel numero;
    private javax.swing.JLabel numeroemergencia;
    private javax.swing.JLabel sexo;
    private javax.swing.JLabel tutor;
    // End of variables declaration//GEN-END:variables
}
