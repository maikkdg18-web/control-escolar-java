package escena13;

import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;
import java.util.Calendar;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;
import javax.swing.ImageIcon;

// Clase para registrar un nuevo alumno al sistema
public class AgregarAlumno extends javax.swing.JFrame {

    // Constructor principal: configura la ventana, carga disciplinas y niveles
    public AgregarAlumno() {
        this.setTitle("Escena13 | Control escolar | Agregar Alumno");
        setIconImage(new ImageIcon(getClass().getResource("/imagenes/icono.png")).getImage());
        initComponents();
        setLocationRelativeTo(null);
        cargarDisciplinas();
        cargarNiveles();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        TituloAlumno = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        Spndia = new javax.swing.JSpinner();
        Spnmes = new javax.swing.JSpinner();
        Spnanio = new javax.swing.JSpinner();
        txttutor = new javax.swing.JTextField();
        txtnumemer1 = new javax.swing.JTextField();
        txtcelular = new javax.swing.JTextField();
        txtcorreo = new javax.swing.JTextField();
        txtdireccion = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        BtnOkey = new javax.swing.JButton();
        BtnCancelar = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        combosexo = new javax.swing.JComboBox<>();
        comboDisciplina = new javax.swing.JComboBox<>();
        comboNivel = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        TituloAlumno.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        TituloAlumno.setText("              Agregar Alumno");

        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });

        Spndia.setModel(new javax.swing.SpinnerNumberModel(1, 1, 32, 1));

        Spnmes.setModel(new javax.swing.SpinnerNumberModel(1, 0, 12, 1));

        Spnanio.setModel(new javax.swing.SpinnerNumberModel(1990, 1990, 2015, 1));

        txttutor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttutorActionPerformed(evt);
            }
        });

        txtnumemer1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnumemer1ActionPerformed(evt);
            }
        });

        txtcelular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcelularActionPerformed(evt);
            }
        });

        txtcorreo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcorreoActionPerformed(evt);
            }
        });

        txtdireccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdireccionActionPerformed(evt);
            }
        });

        jLabel1.setText("Nombre del Alumno:");

        jLabel2.setText("Fecha de Nacimiento:");

        jLabel3.setText("Número de emergencia:");

        jLabel4.setText("Dirección:");

        jLabel5.setText("Celular:");

        jLabel6.setText("Tutor:");

        jLabel7.setText("Correo:");

        BtnOkey.setText("Agregar");
        BtnOkey.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnOkeyActionPerformed(evt);
            }
        });

        BtnCancelar.setText("Cancelar");
        BtnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCancelarActionPerformed(evt);
            }
        });

        jLabel8.setText("Sexo:");

        combosexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione su sexo.", "Masculino", "Femenino" }));

        comboDisciplina.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        comboNivel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel9.setText("Disciplina de interés:");

        jLabel10.setText("Nivel:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(108, 108, 108)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7))
                        .addGap(94, 94, 94)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(BtnOkey)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BtnCancelar))
                            .addComponent(txtcorreo)
                            .addComponent(txttutor, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(comboDisciplina, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(Spndia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Spnmes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Spnanio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtNombre)
                            .addComponent(txtnumemer1)
                            .addComponent(txtdireccion)
                            .addComponent(txtcelular)
                            .addComponent(combosexo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(comboNivel, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(134, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TituloAlumno, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TituloAlumno, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Spndia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Spnmes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Spnanio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtnumemer1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboDisciplina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 19, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(comboNivel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(combosexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtdireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtcelular, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txttutor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtcorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnOkey)
                    .addComponent(BtnCancelar))
                .addGap(35, 35, 35))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void txttutorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttutorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttutorActionPerformed

    private void txtnumemer1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnumemer1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnumemer1ActionPerformed

    private void txtcelularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcelularActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcelularActionPerformed

    private void txtcorreoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcorreoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcorreoActionPerformed

    private void txtdireccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdireccionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtdireccionActionPerformed

    // Evento al hacer clic en "Agregar"
    private void BtnOkeyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnOkeyActionPerformed
        try (Connection con = ConexionBD.conectar()) {
            // Recolecta los datos del formulario
            String nombre = txtNombre.getText();
            String emergencia = txtnumemer1.getText();
            String direccion = txtdireccion.getText();
            String celular = txtcelular.getText();
            String tutor = txttutor.getText();
            String correo = txtcorreo.getText();
            String sexo = combosexo.getSelectedItem().toString();

            int dia = (int) Spndia.getValue();
            int mes = (int) Spnmes.getValue();
            int anio = (int) Spnanio.getValue();

            // Calcula la edad
            Calendar cal = Calendar.getInstance();
            cal.set(anio, mes - 1, dia);
            java.sql.Date fechaNacimiento = new java.sql.Date(cal.getTimeInMillis());
            int edad = calcularEdad(fechaNacimiento);

            // Obtiene nivel y disciplina
            String nivel = comboNivel.getSelectedItem().toString();
            String disciplina = comboDisciplina.getSelectedItem().toString();

            // Busca el id_grupo a partir del nivel seleccionado
            String idGrupo = null;
            String grupoQuery = "SELECT id_grupo FROM grupo WHERE nivel_grupo = ? LIMIT 1";
            PreparedStatement psGrupo = con.prepareStatement(grupoQuery);
            psGrupo.setString(1, nivel);
            ResultSet rsGrupo = psGrupo.executeQuery();
            if (rsGrupo.next()) {
                idGrupo = rsGrupo.getString("id_grupo");
            }

            // Busca el id_Disciplina a partir del nombre
            Integer idDisciplina = null;
            String discQuery = "SELECT id_Disciplina FROM disciplina WHERE nombre = ?";
            PreparedStatement psDisc = con.prepareStatement(discQuery);
            psDisc.setString(1, disciplina);
            ResultSet rsDisc = psDisc.executeQuery();
            if (rsDisc.next()) {
                idDisciplina = rsDisc.getInt("id_Disciplina");
            }

            // Inserta el alumno en la base de datos
            String sql = "INSERT INTO alumno (nombre, edad, fecha_de_nacimiento, numero_de_emergencia, nombre_tutor, numero_celular, correo, direccion, sexo, id_grupo, id_Disciplina) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            ps.setString(1, nombre);
            ps.setInt(2, edad);
            ps.setDate(3, fechaNacimiento);
            ps.setString(4, emergencia);
            ps.setString(5, tutor);
            ps.setString(6, celular);
            ps.setString(7, correo);
            ps.setString(8, direccion);
            ps.setString(9, sexo);
            ps.setString(10, idGrupo);
            ps.setInt(11, idDisciplina);

            ps.executeUpdate();

            // Recupera el ID generado para generar contrasena y usuario
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int idGenerado = rs.getInt(1);
                String contrasena = "2025-" + idGenerado;
                String usuarioMySQL = "Alumno" + idGenerado;

                // Actualiza la contrasena en la tabla alumno
                String updateSql = "UPDATE alumno SET contrasena = ? WHERE id_Alumno = ?";
                try (PreparedStatement psUpdate = con.prepareStatement(updateSql)) {
                    psUpdate.setString(1, contrasena);
                    psUpdate.setInt(2, idGenerado);
                    psUpdate.executeUpdate();
                }

                // Crea el usuario en MySQL
                String crearUsuario = "CREATE USER '" + usuarioMySQL + "'@'localhost' IDENTIFIED BY ?";
                try (PreparedStatement psCrear = con.prepareStatement(crearUsuario)) {
                    psCrear.setString(1, contrasena);
                    psCrear.executeUpdate();
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(this, "Alumno registrado, pero error al crear usuario MySQL: " + e.getMessage());
                }

                // Otorga permisos SELECT al nuevo usuario
                String permisos = "GRANT SELECT ON escena13_6.* TO '" + usuarioMySQL + "'@'localhost'";
                try (PreparedStatement psPermisos = con.prepareStatement(permisos)) {
                    psPermisos.executeUpdate();
                }

                JOptionPane.showMessageDialog(this, "Alumno registrado correctamente.\nContraseña: " + contrasena);
                this.dispose();
            }

        } catch (SQLIntegrityConstraintViolationException ex) {
            JOptionPane.showMessageDialog(this, "El correo ya está registrado, intente otro.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar: " + ex.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error inesperado: " + e.getMessage());
        }
    }//GEN-LAST:event_BtnOkeyActionPerformed

     // Evento para cerrar la ventana sin registrar
    private void BtnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCancelarActionPerformed
        this.dispose();
    }//GEN-LAST:event_BtnCancelarActionPerformed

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
            java.util.logging.Logger.getLogger(AgregarAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AgregarAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AgregarAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AgregarAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AgregarAlumno().setVisible(true);
            }
        });
    }

    // Llena el combo de niveles desde la base de datos
    private void cargarNiveles() {
        try (Connection con = ConexionBD.conectar()) {
            String sql = "SELECT DISTINCT nivel_grupo FROM grupo";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            comboNivel.removeAllItems();
            while (rs.next()) {
                comboNivel.addItem(rs.getString("nivel_grupo"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar niveles: " + e.getMessage());
        }
    }

     // Llena el combo de disciplinas desde la base de datos
    private void cargarDisciplinas() {
        try (Connection con = ConexionBD.conectar()) {
            String sql = "SELECT nombre FROM disciplina";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            comboDisciplina.removeAllItems();
            while (rs.next()) {
                comboDisciplina.addItem(rs.getString("nombre"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar disciplinas: " + e.getMessage());
        }
    }

     // Calcula la edad con base en la fecha de nacimiento
    private int calcularEdad(java.sql.Date fechaNacimiento) {
        Calendar nacimiento = Calendar.getInstance();
        nacimiento.setTime(fechaNacimiento);
        Calendar hoy = Calendar.getInstance();

        int edad = hoy.get(Calendar.YEAR) - nacimiento.get(Calendar.YEAR);
        if (hoy.get(Calendar.MONTH) < nacimiento.get(Calendar.MONTH)
                || (hoy.get(Calendar.MONTH) == nacimiento.get(Calendar.MONTH)
                && hoy.get(Calendar.DAY_OF_MONTH) < nacimiento.get(Calendar.DAY_OF_MONTH))) {
            edad--;
        }
        return edad;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnCancelar;
    private javax.swing.JButton BtnOkey;
    private javax.swing.JSpinner Spnanio;
    private javax.swing.JSpinner Spndia;
    private javax.swing.JSpinner Spnmes;
    private javax.swing.JLabel TituloAlumno;
    private javax.swing.JComboBox<String> comboDisciplina;
    private javax.swing.JComboBox<String> comboNivel;
    private javax.swing.JComboBox<String> combosexo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtcelular;
    private javax.swing.JTextField txtcorreo;
    private javax.swing.JTextField txtdireccion;
    private javax.swing.JTextField txtnumemer1;
    private javax.swing.JTextField txttutor;
    // End of variables declaration//GEN-END:variables
}
