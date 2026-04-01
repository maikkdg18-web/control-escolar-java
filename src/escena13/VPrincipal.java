package escena13;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class VPrincipal extends javax.swing.JFrame {

    private final String tipoUsuario;

    public VPrincipal(String tipoUsuario1) {
        this.setTitle("Escena13 | Control Escolar | Ventana Principal");
        setIconImage(new ImageIcon(getClass().getResource("/imagenes/icono.png")).getImage());
        initComponents();
        this.tipoUsuario = tipoUsuario1;
        setLocationRelativeTo(null);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BTNgrupoC_E = new javax.swing.JButton();
        BTNdocenteC_E = new javax.swing.JButton();
        BtnAlumnoC_E = new javax.swing.JButton();
        BTNdisciplinaC_E = new javax.swing.JButton();
        BTNaulaC_E = new javax.swing.JButton();
        BTNhorariosC_E = new javax.swing.JButton();
        BtnCerrarsesion = new javax.swing.JButton();
        lblBACK = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        BTNgrupoC_E.setText("GRUPO");
        BTNgrupoC_E.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNgrupoC_EActionPerformed(evt);
            }
        });
        getContentPane().add(BTNgrupoC_E);
        BTNgrupoC_E.setBounds(0, 250, 250, 67);

        BTNdocenteC_E.setText("DOCENTE");
        BTNdocenteC_E.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNdocenteC_EActionPerformed(evt);
            }
        });
        getContentPane().add(BTNdocenteC_E);
        BTNdocenteC_E.setBounds(0, 140, 250, 65);

        BtnAlumnoC_E.setText("ALUMNO");
        BtnAlumnoC_E.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAlumnoC_EActionPerformed(evt);
            }
        });
        getContentPane().add(BtnAlumnoC_E);
        BtnAlumnoC_E.setBounds(0, 30, 250, 70);

        BTNdisciplinaC_E.setText("DISCIPLINA");
        BTNdisciplinaC_E.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNdisciplinaC_EActionPerformed(evt);
            }
        });
        getContentPane().add(BTNdisciplinaC_E);
        BTNdisciplinaC_E.setBounds(0, 580, 250, 70);

        BTNaulaC_E.setText("AULA");
        BTNaulaC_E.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNaulaC_EActionPerformed(evt);
            }
        });
        getContentPane().add(BTNaulaC_E);
        BTNaulaC_E.setBounds(0, 470, 250, 70);

        BTNhorariosC_E.setText("HORARIOS");
        BTNhorariosC_E.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNhorariosC_EActionPerformed(evt);
            }
        });
        getContentPane().add(BTNhorariosC_E);
        BTNhorariosC_E.setBounds(0, 360, 250, 70);

        BtnCerrarsesion.setText("Cerrar Sesión...");
        BtnCerrarsesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCerrarsesionActionPerformed(evt);
            }
        });
        getContentPane().add(BtnCerrarsesion);
        BtnCerrarsesion.setBounds(1209, 50, 140, 23);

        lblBACK.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/REDIMENSIONADA FONDO.png"))); // NOI18N
        getContentPane().add(lblBACK);
        lblBACK.setBounds(0, 0, 1391, 768);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnCerrarsesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCerrarsesionActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this, "¿Estás seguro de cerrar sesión?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            new LOGIN().setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_BtnCerrarsesionActionPerformed

    private void BtnAlumnoC_EActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAlumnoC_EActionPerformed
        VGAlumno ventana = new VGAlumno();
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BtnAlumnoC_EActionPerformed

    private void BTNdocenteC_EActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNdocenteC_EActionPerformed
        VGDocente ventana = new VGDocente();
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BTNdocenteC_EActionPerformed

    private void BTNdisciplinaC_EActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNdisciplinaC_EActionPerformed
        VGDisciplina ven = new VGDisciplina();
        ven.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BTNdisciplinaC_EActionPerformed

    private void BTNgrupoC_EActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNgrupoC_EActionPerformed
        VGGrupo ven = new VGGrupo();
        ven.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BTNgrupoC_EActionPerformed

    private void BTNhorariosC_EActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNhorariosC_EActionPerformed
        VGHorario obj = new VGHorario();
        obj.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BTNhorariosC_EActionPerformed

    private void BTNaulaC_EActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNaulaC_EActionPerformed
        VGAula obj = new VGAula();
        obj.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BTNaulaC_EActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNaulaC_E;
    private javax.swing.JButton BTNdisciplinaC_E;
    private javax.swing.JButton BTNdocenteC_E;
    private javax.swing.JButton BTNgrupoC_E;
    private javax.swing.JButton BTNhorariosC_E;
    private javax.swing.JButton BtnAlumnoC_E;
    private javax.swing.JButton BtnCerrarsesion;
    private javax.swing.JLabel lblBACK;
    // End of variables declaration//GEN-END:variables
}
