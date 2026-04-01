package escena13;

import javax.swing.*;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

// Clase para actualizar una disciplina existente
public class ActualizarDisciplina extends javax.swing.JFrame {

    private final int idDisciplina; // ID de la disciplina que se va a actualizar
    private final Map<String, Integer> docentesMap = new HashMap<>(); // Mapa para asociar nombre de docente con su ID
    private final Map<String, Integer> gruposMap = new HashMap<>();   // Mapa para asociar ID de grupo con su valor entero

    // Constructor que recibe el ID de la disciplina
    public ActualizarDisciplina(int idDisciplina) {
        this.setTitle("Escena13 | Control escolar | Actualizar Disciplina");
        setIconImage(new ImageIcon(getClass().getResource("/imagenes/icono.png")).getImage());
        initComponents(); // Inicializa componentes gráficos
        setLocationRelativeTo(null); // Centra la ventana
        this.idDisciplina = idDisciplina;
        cargarComboDocentes(); // Llena el combo de docentes desde BD
        cargarComboGrupos();   // Llena el combo de grupos desde BD
        cargarDatosDisciplina(); // Carga datos actuales de la disciplina para mostrarlos en la interfaz
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        comboNivel = new javax.swing.JComboBox<>();
        btnAct = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        comboDocente = new javax.swing.JComboBox<>();
        comboGrupo = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel4.setText("Docente:");

        jLabel5.setText("Grupo:");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("Actualizar Disciplina");

        jLabel2.setText("Nombre Disciplina:");

        jLabel3.setText("Nivel: ");

        comboNivel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione un Nivel.", "Kid", "Juvenil" }));

        btnAct.setText("Actualizar");
        btnAct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActActionPerformed(evt);
            }
        });

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        comboDocente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione un Docente." }));

        comboGrupo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione un Grupo." }));

        jLabel6.setText("ID:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(69, 69, 69)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnAct)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCancelar))
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(comboGrupo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(comboDocente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(comboNivel, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtNombre))))
                .addContainerGap(65, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(comboNivel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboDocente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(comboGrupo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAct)
                    .addComponent(btnCancelar))
                .addGap(69, 69, 69))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Evento que ocurre al hacer clic en "Actualizar"
    private void btnActActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActActionPerformed
        String nombre = txtNombre.getText().trim();
        String nivel = comboNivel.getSelectedItem().toString();
        String docenteNombre = comboDocente.getSelectedItem().toString();
        String grupoID = comboGrupo.getSelectedItem().toString();

        int idDocente = docentesMap.get(docenteNombre);// Obtiene el ID del docente seleccionado

        try (Connection con = ConexionBD.conectar()) {
            // Actualiza la disciplina con los nuevos valores
            String sql = "UPDATE disciplina SET nombre = ?, nivel = ?, id_Docente = ?, id_grupo = ? WHERE id_Disciplina = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, nivel);
            ps.setInt(3, idDocente);
            ps.setString(4, grupoID);
            ps.setInt(5, idDisciplina);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Disciplina actualizada correctamente.");

            this.dispose(); // Cierra la ventana actual
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar disciplina: " + e.getMessage());
        }
    }//GEN-LAST:event_btnActActionPerformed

    // Evento que ocurre al hacer clic en "Cancelar"
    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnCancelarActionPerformed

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
            java.util.logging.Logger.getLogger(ActualizarDisciplina.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ActualizarDisciplina.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ActualizarDisciplina.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ActualizarDisciplina.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {

            }
        });
    }

    // Carga todos los docentes en el comboBox y en el mapa para su uso posterior
    private void cargarComboDocentes() {
        try (Connection con = ConexionBD.conectar()) {
            String sql = "SELECT id_Docente, nombre FROM docente";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id_Docente");
                String nombre = rs.getString("nombre");
                docentesMap.put(nombre, id);
                comboDocente.addItem(nombre);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar docentes: " + e.getMessage());
        }
    }

    // Carga todos los grupos en el comboBox y en el mapa
    private void cargarComboGrupos() {
        try (Connection con = ConexionBD.conectar()) {
            String sql = "SELECT id_grupo FROM grupo";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String idGrupo = rs.getString("id_grupo");
                gruposMap.put(idGrupo, Integer.parseInt(idGrupo));
                comboGrupo.addItem(idGrupo);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar grupos: " + e.getMessage());
        }
    }

    // Carga los datos actuales de la disciplina para mostrarlos en los campos del formulario
    private void cargarDatosDisciplina() {
        try (Connection con = ConexionBD.conectar()) {
            String sql = "SELECT nombre, nivel, id_Docente, id_grupo FROM disciplina WHERE id_Disciplina = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idDisciplina);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                txtID.setText(String.valueOf(idDisciplina));
                txtNombre.setText(rs.getString("nombre"));
                comboNivel.setSelectedItem(rs.getString("nivel"));
                
                // Selecciona el docente en el comboBox
                int idDocente = rs.getInt("id_Docente");
                for (String nombre : docentesMap.keySet()) {
                    if (docentesMap.get(nombre) == idDocente) {
                        comboDocente.setSelectedItem(nombre);
                        break;
                    }
                }
                // Selecciona el grupo en el comboBox
                String idGrupo = rs.getString("id_grupo");
                comboGrupo.setSelectedItem(idGrupo);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAct;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JComboBox<String> comboDocente;
    private javax.swing.JComboBox<String> comboGrupo;
    private javax.swing.JComboBox<String> comboNivel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
