package escena13;

import java.awt.HeadlessException;
import java.sql.*;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import javax.swing.ImageIcon;

// Clase para actualizar la información de un alumno en el sistema
public class ActualizaAlumno extends javax.swing.JFrame {

    // ID del alumno que se va a actualizar
    private final int idAlumno;

    // Constructor: recibe el ID del alumno, inicializa componentes y carga datos desde la BD
    public ActualizaAlumno(int idAlumno) {
        this.setTitle("Escena13 | Control escolar | Actualizar Alumno");
        setIconImage(new ImageIcon(getClass().getResource("/imagenes/icono.png")).getImage());
        this.idAlumno = idAlumno;
        initComponents(); // Inicializa los elementos gráficos (campos, botones, etc.)
        setLocationRelativeTo(null); // Centra la ventana
        cargarDisciplinas(); // Llena combo de disciplinas
        cargarNiveles(); // Llena combo de niveles
        cargarDatosAlumno(); // Carga los datos actuales del alumno
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtCelular = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtTutor = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        btnactualizar = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        spndi = new javax.swing.JSpinner();
        btnatras = new javax.swing.JButton();
        Smes = new javax.swing.JSpinner();
        txtNombre = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        sPnanio = new javax.swing.JSpinner();
        jLabel2 = new javax.swing.JLabel();
        txtnumemer = new javax.swing.JTextField();
        comboDisciplina = new javax.swing.JComboBox<>();
        comboNivel = new javax.swing.JComboBox<>();
        comboSexo = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Fecha de Nacimiento:");

        txtDireccion.setText("jTextField1");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Número de Emergencias:");

        txtCelular.setText("jTextField1");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Dirección:");

        txtTutor.setText("jTextField1");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("Número Telefónico:");

        txtCorreo.setText("jTextField1");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("Nombre de Tutor:");

        btnactualizar.setText("Actualizar");
        btnactualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnactualizarActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("Correo Electrónico:");

        spndi.setModel(new javax.swing.SpinnerNumberModel(1, 1, 32, 1));

        btnatras.setText("<---");
        btnatras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnatrasActionPerformed(evt);
            }
        });

        txtNombre.setText("jTextField1");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("Actualizar Datos");

        sPnanio.setModel(new javax.swing.SpinnerNumberModel(1990, 0, 2010, 1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Nombre:");

        txtnumemer.setText("jTextField1");

        comboDisciplina.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione la Disciplina..." }));

        comboNivel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione el Nivel..." }));

        comboSexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione el Sexo...", "Masculino", "Femenino" }));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setText("Nivel:");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel10.setText("Disciplina de interés:");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setText("Sexo:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(btnatras)
                .addGap(65, 65, 65)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(113, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnactualizar)
                        .addGap(285, 285, 285))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING))
                                .addGap(69, 69, 69)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtCelular, javax.swing.GroupLayout.DEFAULT_SIZE, 216, Short.MAX_VALUE)
                                        .addComponent(txtDireccion)
                                        .addComponent(txtTutor))
                                    .addComponent(txtCorreo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel11))
                                .addGap(35, 35, 35)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(comboSexo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(comboNivel, 0, 216, Short.MAX_VALUE)
                                    .addComponent(comboDisciplina, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtnumemer)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(spndi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(Smes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(sPnanio, javax.swing.GroupLayout.PREFERRED_SIZE, 64, Short.MAX_VALUE))
                                    .addComponent(txtNombre))))
                        .addGap(124, 124, 124))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(btnatras))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(jLabel1)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(20, 20, 20)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel4))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(sPnanio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spndi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Smes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtnumemer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboDisciplina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboNivel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboSexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtDireccion, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCelular, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTutor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 71, Short.MAX_VALUE)
                .addComponent(btnactualizar)
                .addGap(23, 23, 23))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

     // Acción del botón "Actualizar"
    private void btnactualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnactualizarActionPerformed
        try {
            // Obtener los valores actuales de los campos
            String correo = txtCorreo.getText().trim();
            String direccion = txtDireccion.getText().trim();
            String celular = txtCelular.getText().trim();
            String numeroEmergencia = txtnumemer.getText().trim();

            // Obtener fecha de nacimiento y calcular edad
            int dia = (int) spndi.getValue();
            int mes = (int) Smes.getValue();
            int anio = (int) sPnanio.getValue();
            int edad = LocalDate.now().getYear() - anio;

            // Llamadas a métodos que ejecutan procedimientos almacenados para actualizar cada campo
            actualizarCorreo(idAlumno, correo);
            actualizarCelular(idAlumno, celular);
            actualizarNumeroEmergencia(idAlumno, numeroEmergencia);
            actualizarDireccion(idAlumno, direccion);
            actualizarNivel(idAlumno, comboNivel.getSelectedItem().toString());
            actualizarDisciplina(idAlumno, comboDisciplina.getSelectedItem().toString());

            // Mostrar mensaje y cerrar la ventana
            JOptionPane.showMessageDialog(this, "Datos actualizados correctamente.");
            this.dispose();

        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + e.getMessage());
        }
    }//GEN-LAST:event_btnactualizarActionPerformed

     // Acción del botón "Atrás": simplemente cierra la ventana
    private void btnatrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnatrasActionPerformed
      this.dispose();
    }//GEN-LAST:event_btnatrasActionPerformed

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
            java.util.logging.Logger.getLogger(ActualizaAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ActualizaAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ActualizaAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ActualizaAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {

            }
        });
    }

     // Llama al SP para actualizar el grupo del alumno basado en el nivel seleccionado
    private void actualizarNivel(int id, String nivel) {
        try (Connection con = ConexionBD.conectar()) {
            String sql = "SELECT id_grupo FROM grupo WHERE nivel_grupo = ? LIMIT 1";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nivel);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String idGrupo = rs.getString("id_grupo");
                CallableStatement cs = con.prepareCall("{ call actualizar_nivel_alumno(?, ?) }");
                cs.setInt(1, id);
                cs.setString(2, idGrupo);
                cs.executeUpdate();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar nivel: " + e.getMessage());
        }
    }

    // Llama al SP para actualizar la disciplina del alumno
    private void actualizarDisciplina(int id, String nombreDisciplina) {
        try (Connection con = ConexionBD.conectar()) {
            String sql = "SELECT id_Disciplina FROM disciplina WHERE nombre = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombreDisciplina);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int idDisciplina = rs.getInt("id_Disciplina");
                CallableStatement cs = con.prepareCall("{ call actualizar_disciplina_alumno(?, ?) }");
                cs.setInt(1, id);
                cs.setInt(2, idDisciplina);
                cs.executeUpdate();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar disciplina: " + e.getMessage());
        }
    }

    // Llama al SP para actualizar el correo del alumno
    private void actualizarCorreo(int id, String nuevoCorreo) {
        try (Connection con = ConexionBD.conectar()) {
            CallableStatement cs = con.prepareCall("{ call actualizacion_correo_alumno(?, ?) }");
            cs.setInt(1, id);
            cs.setString(2, nuevoCorreo);
            int filas = cs.executeUpdate();
            System.out.println("SP correo -> ID: " + id + " | correo: " + nuevoCorreo + " | filas: " + filas);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar correo: " + e.getMessage());
        }
    }

     // Llama al SP para actualizar la dirección del alumno
    private void actualizarDireccion(int id, String nuevaDireccion) {
        try (Connection con = ConexionBD.conectar()) {
            CallableStatement cs = con.prepareCall("{ call actualizacion_direccion(?, ?) }");
            cs.setInt(1, id);
            cs.setString(2, nuevaDireccion);
            int filas = cs.executeUpdate();
            System.out.println("SP direccion -> ID: " + id + " | direccion: " + nuevaDireccion + " | filas: " + filas);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar dirección: " + e.getMessage());
        }
    }

    // Llama al SP para actualizar número de emergencia del alumno
    private void actualizarNumeroEmergencia(int id, String nuevoNumero) {
        try (Connection con = ConexionBD.conectar()) {
            CallableStatement cs = con.prepareCall("{ call actualizacion_numero_emergencia(?, ?) }");
            cs.setInt(1, id);
            cs.setString(2, nuevoNumero);
            cs.execute();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar número de emergencia: " + e.getMessage());
        }
    }

    // Llama al SP para actualizar el número celular del alumno
    private void actualizarCelular(int id, String nuevoCelular) {
        try (Connection con = ConexionBD.conectar()) {
            CallableStatement cs = con.prepareCall("{ call actualizacion_numero(?, ?) }");
            cs.setInt(1, id);
            cs.setString(2, nuevoCelular);
            cs.execute();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar celular: " + e.getMessage());
        }
    }

     // Carga los datos del alumno desde la base de datos y los muestra en los campos
    private void cargarDatosAlumno() {
    try (Connection con = ConexionBD.conectar()) {
        String sql = """
            SELECT 
                a.nombre,
                a.fecha_de_nacimiento,
                a.numero_de_emergencia,
                a.direccion,
                a.numero_celular,
                a.nombre_tutor,
                a.correo,
                a.sexo,
                d.nombre AS disciplina,
                g.nivel_grupo AS nivel
            FROM alumno a
            LEFT JOIN grupo g ON a.id_grupo = g.id_grupo
            LEFT JOIN disciplina d ON a.id_Disciplina = d.id_Disciplina
            WHERE a.id_Alumno = ?
        """;

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idAlumno);
        ResultSet rs = ps.executeQuery();

         // Asignar valores a los campos del formulario
        if (rs.next()) {
            txtNombre.setText(rs.getString("nombre"));
            txtnumemer.setText(rs.getString("numero_de_emergencia"));
            txtDireccion.setText(rs.getString("direccion"));
            txtCelular.setText(rs.getString("numero_celular"));
            txtTutor.setText(rs.getString("nombre_tutor"));
            txtCorreo.setText(rs.getString("correo"));

         
             // Separar fecha en día, mes y año para los spinners
            Date fechaNac = rs.getDate("fecha_de_nacimiento");
            LocalDate fecha = fechaNac.toLocalDate();
            spndi.setValue(fecha.getDayOfMonth());
            Smes.setValue(fecha.getMonthValue());
            sPnanio.setValue(fecha.getYear());

           
             // Seleccionar la disciplina correspondiente
            String disciplina = rs.getString("disciplina");
            for (int i = 0; i < comboDisciplina.getItemCount(); i++) {
                if (comboDisciplina.getItemAt(i).equalsIgnoreCase(disciplina)) {
                    comboDisciplina.setSelectedIndex(i);
                    break;
                }
            }

             // Seleccionar nivel correspondiente
            String nivel = rs.getString("nivel");
            for (int i = 0; i < comboNivel.getItemCount(); i++) {
                if (comboNivel.getItemAt(i).equalsIgnoreCase(nivel)) {
                    comboNivel.setSelectedIndex(i);
                    break;
                }
            }

             // Seleccionar sexo correspondiente
            String sexo = rs.getString("sexo");
            for (int i = 0; i < comboSexo.getItemCount(); i++) {
                if (comboSexo.getItemAt(i).equalsIgnoreCase(sexo)) {
                    comboSexo.setSelectedIndex(i);
                    break;
                }
            }

        } else {
            JOptionPane.showMessageDialog(this, "Alumno no encontrado.");
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error al cargar datos del alumno: " + e.getMessage());
    }
}


    // Llena el ComboBox con los niveles disponibles en la tabla grupo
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

     // Llena el ComboBox con los nombres de las disciplinas existentes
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JSpinner Smes;
    private javax.swing.JButton btnactualizar;
    private javax.swing.JButton btnatras;
    private javax.swing.JComboBox<String> comboDisciplina;
    private javax.swing.JComboBox<String> comboNivel;
    private javax.swing.JComboBox<String> comboSexo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JSpinner sPnanio;
    private javax.swing.JSpinner spndi;
    private javax.swing.JTextField txtCelular;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTutor;
    private javax.swing.JTextField txtnumemer;
    // End of variables declaration//GEN-END:variables
}
