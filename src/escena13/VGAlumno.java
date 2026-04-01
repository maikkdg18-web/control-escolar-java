package escena13;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Ventana que muestra la vista general de alumnos registrados.
 * Permite agregar, actualizar, eliminar alumnos y ver datos de emergencia.
 */
public class VGAlumno extends javax.swing.JFrame {

    /**
     * Constructor de la ventana. Inicializa componentes, ajusta la interfaz
     * y carga los alumnos desde la base de datos.
     */
    public VGAlumno() {
        this.setTitle("Escena13 | Control Escolar | Alumnos Registrados");
        setIconImage(new ImageIcon(getClass().getResource("/imagenes/icono.png")).getImage());
        initComponents();
        tablaAlumnos.setVisible(true);
        jScrollPane1.setVisible(true);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        cargarAlumnos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tablaAlumnos = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        BtnAgg = new javax.swing.JButton();
        BtnDel = new javax.swing.JButton();
        BtnAct = new javax.swing.JButton();
        BtnDemergencia = new javax.swing.JButton();
        btnatras = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        lblbacks = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tablaAlumnos.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablaAlumnos);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("     Vista General de Alumnos Registrados");

        BtnAgg.setText("Agregar");
        BtnAgg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAggActionPerformed(evt);
            }
        });

        BtnDel.setText("Eliminar");
        BtnDel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDelActionPerformed(evt);
            }
        });

        BtnAct.setText("Actualizar Datos");
        BtnAct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnActActionPerformed(evt);
            }
        });

        BtnDemergencia.setText("Datos de emergencia");
        BtnDemergencia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDemergenciaActionPerformed(evt);
            }
        });

        btnatras.setText("<--");
        btnatras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnatrasActionPerformed(evt);
            }
        });

        jButton1.setText("Recargar ");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        lblbacks.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/PANTALLANEGRA REDIMENSIONADA.png"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(65, 65, 65)
                        .addComponent(btnatras))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(153, 153, 153)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(49, 49, 49)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(BtnAgg, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(98, 98, 98)
                        .addComponent(BtnDel, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(BtnAct, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnDemergencia, javax.swing.GroupLayout.PREFERRED_SIZE, 779, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(314, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblbacks)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(85, 85, 85)
                        .addComponent(btnatras))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(74, 74, 74)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(BtnAgg, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(BtnAct, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(BtnDel, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(BtnDemergencia, javax.swing.GroupLayout.DEFAULT_SIZE, 47, Short.MAX_VALUE))
                        .addGap(39, 39, 39)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 395, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(94, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblbacks)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Evento del botón Agregar. Abre la ventana para registrar un nuevo alumno.
     */
    private void BtnAggActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAggActionPerformed
        AgregarAlumno agregarAlumno = new AgregarAlumno();
        agregarAlumno.setVisible(true);
        agregarAlumno.setLocationRelativeTo(null);

    }//GEN-LAST:event_BtnAggActionPerformed

    /**
     * Evento del botón Eliminar. Elimina el alumno seleccionado de la base de datos y su usuario en MySQL.
     */
    private void BtnDelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDelActionPerformed
        int fila = tablaAlumnos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un alumno para eliminar.");
            return;
        }

        int idAlumno = (int) tablaAlumnos.getValueAt(fila, 0);
        String nombre = tablaAlumnos.getValueAt(fila, 1).toString();
        String usuarioMySQL = "Alumno" + idAlumno;

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Estás seguro de que deseas eliminar al alumno: " + nombre + "?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            try (Connection con = ConexionBD.conectar()) {
                String sql = "DELETE FROM alumno WHERE id_Alumno = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, idAlumno);
                ps.executeUpdate();
                
                // También eliminamos el usuario de MySQL asociado al alumno
                String dropUserSQL = "DROP USER IF EXISTS '" + usuarioMySQL + "'@'localhost'";
                PreparedStatement psDrop = con.prepareStatement(dropUserSQL);
                psDrop.executeUpdate();

                JOptionPane.showMessageDialog(this, "Alumno eliminado correctamente.");
                cargarAlumnos();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_BtnDelActionPerformed

    /**
     * Evento del botón Actualizar. Abre la ventana de edición con los datos del alumno seleccionado.
     */
    private void BtnActActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnActActionPerformed
        int fila = tablaAlumnos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un alumno.");
            return;
        }
        int id = Integer.parseInt(tablaAlumnos.getValueAt(fila, 0).toString());
        ActualizaAlumno actualizar = new ActualizaAlumno(id);
        actualizar.setVisible(true);
        actualizar.setLocationRelativeTo(null);
    }//GEN-LAST:event_BtnActActionPerformed

    /**
     * Evento del botón Datos de emergencia. Muestra la información de emergencia del alumno seleccionado.
     */
    private void BtnDemergenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDemergenciaActionPerformed
        int fila = tablaAlumnos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un alumno para ver sus datos de emergencia.");
            return;
        }

        int idAlumno = (int) tablaAlumnos.getValueAt(fila, 0);
        mostrarEmergenciaAlumno(idAlumno);
    }//GEN-LAST:event_BtnDemergenciaActionPerformed

    /**
     * Evento del botón de regresar. Vuelve a la ventana principal.
     */
    private void btnatrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnatrasActionPerformed
        new VPrincipal("Control_escolar").setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnatrasActionPerformed

    /**
     * Evento del botón Recargar. Vuelve a cargar todos los alumnos en la tabla.
     */
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        cargarAlumnos();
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
            java.util.logging.Logger.getLogger(VGAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VGAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VGAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VGAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new VGAlumno().setVisible(true);
            }
        });
    }

    /**
     * Método para obtener todos los alumnos desde la base de datos y mostrarlos en la tabla.
     */
    private void cargarAlumnos() {
        try (Connection con = ConexionBD.conectar()) {
            String sql = "SELECT id_Alumno, nombre, correo, direccion, numero_celular, nombre_tutor, numero_de_emergencia, fecha_de_nacimiento, sexo FROM alumno";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("ID");
            modelo.addColumn("Nombre");
            modelo.addColumn("Correo");
            modelo.addColumn("Dirección");
            modelo.addColumn("Celular");
            modelo.addColumn("Tutor");
            modelo.addColumn("Emergencia");
            modelo.addColumn("Fecha Nac.");
            modelo.addColumn("Sexo");

            while (rs.next()) {
                Object[] fila = new Object[9];
                fila[0] = rs.getInt("id_Alumno");
                fila[1] = rs.getString("nombre");
                fila[2] = rs.getString("correo");
                fila[3] = rs.getString("direccion");
                fila[4] = rs.getString("numero_celular");
                fila[5] = rs.getString("nombre_tutor");
                fila[6] = rs.getString("numero_de_emergencia");
                fila[7] = rs.getString("fecha_de_nacimiento");
                fila[8] = rs.getString("sexo");
                modelo.addRow(fila);
            }

            tablaAlumnos.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar alumnos: " + e.getMessage());
        }
    }
    
    /**
     * Muestra los datos de emergencia de un alumno llamando a una función de MySQL.
     * @param idAlumno ID del alumno a consultar
     */
    public void mostrarEmergenciaAlumno(int idAlumno) {
        try (Connection con = ConexionBD.conectar()) {
            String sql = "SELECT emergencia(?) AS info";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idAlumno);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String info = rs.getString("info");
                JOptionPane.showMessageDialog(this, info, "Emergencia del Alumno", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró al alumno.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al consultar: " + e.getMessage());
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnAct;
    private javax.swing.JButton BtnAgg;
    private javax.swing.JButton BtnDel;
    private javax.swing.JButton BtnDemergencia;
    private javax.swing.JButton btnatras;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblbacks;
    private javax.swing.JTable tablaAlumnos;
    // End of variables declaration//GEN-END:variables
}
