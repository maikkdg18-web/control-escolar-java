package escena13;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Ventana para la vista general de disciplinas.
 * Permite agregar, actualizar, eliminar y listar disciplinas asociadas a docentes y grupos.
 */
public class VGDisciplina extends javax.swing.JFrame {

    /**
     * Constructor. Inicializa la ventana, íconos y datos.
     */
    public VGDisciplina() {
        this.setTitle("Escena13 | Control escolar | Disciplinas");
        setIconImage(new ImageIcon(getClass().getResource("/imagenes/icono.png")).getImage());
        initComponents();
        setLocationRelativeTo(null);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        cargarDisciplinas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaDisciplinas = new javax.swing.JTable();
        btnRegresar = new javax.swing.JButton();
        btnAct = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        btnRecargar = new javax.swing.JButton();
        FONDO = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("DISCIPLINAS");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(510, 80, 310, 90);

        tablaDisciplinas.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablaDisciplinas);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(290, 250, 750, 402);

        btnRegresar.setText("Regresar");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });
        getContentPane().add(btnRegresar);
        btnRegresar.setBounds(860, 200, 180, 40);

        btnAct.setText("Actualizar");
        btnAct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActActionPerformed(evt);
            }
        });
        getContentPane().add(btnAct);
        btnAct.setBounds(670, 200, 180, 40);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEliminar);
        btnEliminar.setBounds(490, 200, 170, 40);

        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        getContentPane().add(btnAgregar);
        btnAgregar.setBounds(290, 200, 190, 40);

        btnRecargar.setText("Recargar");
        btnRecargar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRecargarActionPerformed(evt);
            }
        });
        getContentPane().add(btnRecargar);
        btnRecargar.setBounds(180, 200, 90, 40);

        FONDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/PANTALLANEGRA REDIMENSIONADA.png"))); // NOI18N
        getContentPane().add(FONDO);
        FONDO.setBounds(0, 0, 1390, 770);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Acción del botón Eliminar. Elimina la disciplina seleccionada.
     */
    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        int fila = tablaDisciplinas.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una disciplina para eliminar.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar esta disciplina?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int idDisciplina = Integer.parseInt(tablaDisciplinas.getValueAt(fila, 0).toString());

        try (Connection con = ConexionBD.conectar()) {
            String sql = "DELETE FROM disciplina WHERE id_Disciplina = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idDisciplina);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Disciplina eliminada.");
            cargarDisciplinas();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    /**
     * Acción del botón Agregar. Abre la ventana para registrar una nueva disciplina.
     */
    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        AgregarDisciplina ven = new AgregarDisciplina();
        ven.setVisible(true);
    }//GEN-LAST:event_btnAgregarActionPerformed

    /**
     * Acción del botón Actualizar. Abre la ventana para editar la disciplina seleccionada.
     */
    private void btnActActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActActionPerformed
        int fila = tablaDisciplinas.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una disciplina para actualizar.");
            return;
        }

        int idDisciplina = Integer.parseInt(tablaDisciplinas.getValueAt(fila, 0).toString());
        new ActualizarDisciplina(idDisciplina).setVisible(true);
    }//GEN-LAST:event_btnActActionPerformed
    
    /**
     * Acción del botón Regresar. Vuelve a la ventana principal.
     */
    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        new VPrincipal("Control_escolar").setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

    /**
     * Acción del botón Recargar. Vuelve a cargar las disciplinas desde la base de datos.
     */
    private void btnRecargarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecargarActionPerformed
        cargarDisciplinas();
    }//GEN-LAST:event_btnRecargarActionPerformed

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
            java.util.logging.Logger.getLogger(VGDisciplina.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VGDisciplina.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VGDisciplina.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VGDisciplina.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new VGDisciplina().setVisible(true);
            }
        });
    }

    /**
     * Método que carga las disciplinas desde la base de datos y las muestra en la tabla.
     */
    private void cargarDisciplinas() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Nivel");
        modelo.addColumn("Docente");
        modelo.addColumn("Grupo");

        try (Connection con = ConexionBD.conectar()) {
            String sql = """
            SELECT d.id_Disciplina, d.nombre, d.nivel, doc.nombre AS docente, g.id_grupo
            FROM disciplina d
            JOIN docente doc ON d.id_Docente = doc.id_Docente
            JOIN grupo g ON d.id_grupo = g.id_grupo
        """;

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Object[] fila = new Object[5];
                fila[0] = rs.getInt("id_Disciplina");
                fila[1] = rs.getString("nombre");
                fila[2] = rs.getString("nivel");
                fila[3] = rs.getString("docente");
                fila[4] = rs.getString("id_grupo");
                modelo.addRow(fila);
            }

            tablaDisciplinas.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar disciplinas: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel FONDO;
    private javax.swing.JButton btnAct;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnRecargar;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaDisciplinas;
    // End of variables declaration//GEN-END:variables
}
