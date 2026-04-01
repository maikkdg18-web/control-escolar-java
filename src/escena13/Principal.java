package escena13;

import javax.swing.ImageIcon;

public class Principal extends javax.swing.JFrame {

    /**
     * Constructor de la clase Principal.
     * Configura la ventana principal al iniciar el sistema.
     */
    public Principal() {
        this.setTitle("Escena13 "); // Establece el título de la ventana
        setIconImage(new ImageIcon(getClass().getResource("/imagenes/icono.png")).getImage()); // Establece el icono
        initComponents(); // Inicializa componentes
        this.setExtendedState(Principal.MAXIMIZED_BOTH); // Maximiza la ventana
        setLocationRelativeTo(null); // Centra la ventana
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnLOGIN = new javax.swing.JButton();
        lbltitulo = new javax.swing.JLabel();
        lblsubtitulo = new javax.swing.JLabel();
        lblbackground = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(0, 0, 0));
        setIconImages(null);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnLOGIN.setBackground(new java.awt.Color(255, 204, 0));
        btnLOGIN.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        btnLOGIN.setText("LOGIN");
        btnLOGIN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLOGINActionPerformed(evt);
            }
        });
        getContentPane().add(btnLOGIN, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 400, 120, 50));

        lbltitulo.setFont(new java.awt.Font("Bernard MT Condensed", 0, 115)); // NOI18N
        lbltitulo.setForeground(new java.awt.Color(255, 255, 255));
        lbltitulo.setText("Escena 13");
        getContentPane().add(lbltitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 130, 500, 110));

        lblsubtitulo.setFont(new java.awt.Font("Bodoni MT Black", 0, 50)); // NOI18N
        lblsubtitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblsubtitulo.setText("Profesionales en danza");
        getContentPane().add(lblsubtitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 210, 770, 160));

        lblbackground.setBackground(new java.awt.Color(0, 0, 0));
        lblbackground.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/PANTALLANEGRA REDIMENSIONADA.png"))); // NOI18N
        lblbackground.setMaximumSize(new java.awt.Dimension(1366, 768));
        lblbackground.setMinimumSize(new java.awt.Dimension(1366, 768));
        lblbackground.setOpaque(true);
        lblbackground.setPreferredSize(new java.awt.Dimension(1366, 768));
        getContentPane().add(lblbackground, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1366, 768));

        jLabel2.setText("jLabel2");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 140, -1, -1));

        jLabel1.setText("jLabel1");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 170, 340, 200));

        jLabel3.setText("jLabel3");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 170, 190, 210));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Método que se ejecuta al hacer clic en el botón LOGIN
    private void btnLOGINActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLOGINActionPerformed
        LOGIN lg = new LOGIN(); // Crea una nueva instancia de LOGIN
        lg.setVisible(true); // Muestra la ventana de LOGIN
        this.setVisible(false); // Oculta la ventana principal
    }//GEN-LAST:event_btnLOGINActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLOGIN;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel lblbackground;
    private javax.swing.JLabel lblsubtitulo;
    private javax.swing.JLabel lbltitulo;
    // End of variables declaration//GEN-END:variables

}
