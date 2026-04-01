package escena13;

import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

/**
 * Ventana para gestionar los grupos del sistema.
 * Permite visualizar, agregar, eliminar y actualizar los grupos.
 */
public class VGGrupo extends javax.swing.JFrame {

    /**
     * Constructor que inicializa la ventana, configura su apariencia y carga los grupos.
     */
    public VGGrupo() {
        this.setTitle("Escena13 | Control escolar | Grupos ");
        setIconImage(new ImageIcon(getClass().getResource("/imagenes/icono.png")).getImage());
        initComponents();
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        cargarGrupos();
    }
    
    /**
     * Carga todos los grupos desde la base de datos y los muestra en la tabla.
     */
    private void cargarGrupos() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nivel");

        try (Connection con = ConexionBD.conectar()) {
            String sql = "SELECT id_grupo, nivel_grupo FROM grupo";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Object[] fila = new Object[2];
                fila[0] = rs.getString("id_grupo");
                fila[1] = rs.getString("nivel_grupo");
                modelo.addRow(fila);
            }

            tablaGrupos.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar grupos: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaGrupos = new javax.swing.JTable();
        btnRegresar = new javax.swing.JButton();
        btnAct = new javax.swing.JButton();
        btnDel = new javax.swing.JButton();
        btnAgg = new javax.swing.JButton();
        FONDO = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("GRUPOS");
        jLabel2.setToolTipText("");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(580, 60, 200, 120);

        tablaGrupos.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablaGrupos);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(230, 270, 910, 402);

        btnRegresar.setText("Regresar");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });
        getContentPane().add(btnRegresar);
        btnRegresar.setBounds(990, 200, 150, 40);

        btnAct.setText("Actualizar");
        btnAct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActActionPerformed(evt);
            }
        });
        getContentPane().add(btnAct);
        btnAct.setBounds(740, 200, 150, 40);

        btnDel.setText("Eliminar");
        btnDel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDelActionPerformed(evt);
            }
        });
        getContentPane().add(btnDel);
        btnDel.setBounds(480, 200, 150, 40);

        btnAgg.setText("Agregar");
        btnAgg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAggActionPerformed(evt);
            }
        });
        getContentPane().add(btnAgg);
        btnAgg.setBounds(230, 200, 150, 40);

        FONDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/PANTALLANEGRA REDIMENSIONADA.png"))); // NOI18N
        getContentPane().add(FONDO);
        FONDO.setBounds(0, 0, 1391, 770);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Acción del botón Agregar. Abre la ventana para agregar un nuevo grupo.
     */
    private void btnAggActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAggActionPerformed
        new AgregarGrupo().setVisible(true);
    }//GEN-LAST:event_btnAggActionPerformed

    /**
     * Acción del botón Eliminar. Elimina el grupo seleccionado de la base de datos.
     */
    private void btnDelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDelActionPerformed
        int fila = tablaGrupos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un grupo para eliminar.");
            return;
        }

        String idGrupo = tablaGrupos.getValueAt(fila, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar el grupo: " + idGrupo + "?", "Confirmación", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection con = ConexionBD.conectar()) {
                String sql = "DELETE FROM grupo WHERE id_grupo = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, idGrupo);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Grupo eliminado correctamente.");
                cargarGrupos();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar grupo: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnDelActionPerformed

    /**
     * Acción del botón Actualizar. Abre la ventana para actualizar el grupo seleccionado.
     */
    private void btnActActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActActionPerformed
        int fila = tablaGrupos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un grupo para actualizar.");
            return;
        }

        String idGrupo = tablaGrupos.getValueAt(fila, 0).toString();
        new ActualizarGrupo(idGrupo).setVisible(true);
    }//GEN-LAST:event_btnActActionPerformed

    /**
     * Acción del botón Regresar. Vuelve a la ventana principal.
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
            java.util.logging.Logger.getLogger(VGGrupo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VGGrupo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VGGrupo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VGGrupo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new VGGrupo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel FONDO;
    private javax.swing.JButton btnAct;
    private javax.swing.JButton btnAgg;
    private javax.swing.JButton btnDel;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaGrupos;
    // End of variables declaration//GEN-END:variables
}
