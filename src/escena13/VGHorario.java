package escena13;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.CallableStatement;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Ventana para la vista general de horarios.
 * Permite mostrar y generar automáticamente los horarios registrados.
 */
public class VGHorario extends javax.swing.JFrame {

    /**
     * Constructor de la ventana. Inicializa componentes, posición y carga los horarios desde la base de datos.
     */
    public VGHorario() {
        this.setTitle("Escena13 | Control escolar | Horarios ");
        setIconImage(new ImageIcon(getClass().getResource("/imagenes/icono.png")).getImage());
        initComponents();
        setLocationRelativeTo(null);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Carga los horarios al iniciar
        try (Connection con = ConexionBD.conectar()) {
            String sql = """
            SELECT 
                h.dia_semana,
                h.hora_inicio,
                h.hora_fin,
                a.nombre AS aula,
                d.nombre AS disciplina,
                doc.nombre AS docente
            FROM horario h
            JOIN aula a ON h.id_Aula = a.id_Aula
            JOIN disciplina d ON h.id_Disciplina = d.id_Disciplina
            JOIN docente doc ON d.id_Docente = doc.id_Docente
        """;

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("Día");
            modelo.addColumn("Hora Inicio");
            modelo.addColumn("Hora Fin");
            modelo.addColumn("Aula");
            modelo.addColumn("Disciplina");
            modelo.addColumn("Docente");

            while (rs.next()) {
                Object[] fila = new Object[6];
                fila[0] = rs.getString("dia_semana");
                fila[1] = rs.getString("hora_inicio");
                fila[2] = rs.getString("hora_fin");
                fila[3] = rs.getString("aula");
                fila[4] = rs.getString("disciplina");
                fila[5] = rs.getString("docente");
                modelo.addRow(fila);
            }

            tablaHorarios.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar horarios: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaHorarios = new javax.swing.JTable();
        btnRegresar = new javax.swing.JButton();
        btnGenerar = new javax.swing.JButton();
        FONDO = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 48)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("HORARIO");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(560, 30, 260, 80);

        tablaHorarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tablaHorarios);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(270, 230, 820, 440);

        btnRegresar.setText("Regresar");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });
        getContentPane().add(btnRegresar);
        btnRegresar.setBounds(810, 160, 160, 40);

        btnGenerar.setText("Generar Horario");
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });
        getContentPane().add(btnGenerar);
        btnGenerar.setBounds(390, 160, 160, 40);

        FONDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/PANTALLANEGRA REDIMENSIONADA.png"))); // NOI18N
        getContentPane().add(FONDO);
        FONDO.setBounds(0, 0, 1440, 720);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Acción del botón Generar Horario. Ejecuta el procedimiento almacenado y recarga los horarios.
     */
    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        try (Connection con = ConexionBD.conectar()) {
            System.out.println("Llamando al procedimiento...");
            CallableStatement cs = con.prepareCall("{ CALL generar_horarios() }");
            cs.execute();

            JOptionPane.showMessageDialog(this, "Horarios generados correctamente.");
            cargarHorarios();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al generar horarios: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnGenerarActionPerformed

    /**
     * Acción del botón Regresar. Cierra la ventana actual y vuelve al menú principal.
     */
    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        new VPrincipal("Control_escolar").setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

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
            java.util.logging.Logger.getLogger(VGHorario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VGHorario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VGHorario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VGHorario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new VGHorario().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel FONDO;
    private javax.swing.JButton btnGenerar;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaHorarios;
    // End of variables declaration//GEN-END:variables

    /**
     * Método que recarga y muestra los horarios actuales desde la base de datos.
     */
    private void cargarHorarios() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Día");
        modelo.addColumn("Hora Inicio");
        modelo.addColumn("Hora Fin");
        modelo.addColumn("Aula");
        modelo.addColumn("Disciplina");
        modelo.addColumn("Docente");

        try (Connection con = ConexionBD.conectar()) {
            String sql = """
            SELECT h.id_Horario, h.dia_semana, h.hora_inicio, h.hora_fin,
                   a.nombre AS aula,
                   d.nombre AS disciplina,
                   doc.nombre AS docente
              FROM horario h
              JOIN aula a ON h.id_Aula = a.id_Aula
              JOIN disciplina d ON h.id_Disciplina = d.id_Disciplina
              JOIN docente doc ON d.id_Docente = doc.id_Docente
        """;

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Object[] fila = new Object[7];
                fila[0] = rs.getInt("id_Horario");
                fila[1] = rs.getString("dia_semana");
                fila[2] = rs.getString("hora_inicio");
                fila[3] = rs.getString("hora_fin");
                fila[4] = rs.getString("aula");
                fila[5] = rs.getString("disciplina");
                fila[6] = rs.getString("docente");
                modelo.addRow(fila);

            }

            tablaHorarios.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar horarios: " + e.getMessage());
        }
    }
}
