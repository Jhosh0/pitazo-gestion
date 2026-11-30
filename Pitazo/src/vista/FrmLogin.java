package vista;

import controlador.LoginControlador;
import controlador.ReglaNegocioException;

public class FrmLogin extends javax.swing.JFrame {

    private final Navegacion navegacion;
    private final LoginControlador login;

    public FrmLogin(Navegacion navegacion) {
        this.navegacion = navegacion;
        this.login = navegacion.getLoginControlador();
        initComponents();
        getRootPane().setDefaultButton(btnIngresar);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        pnlEncabezado = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblContrasena = new javax.swing.JLabel();
        txtContrasena = new javax.swing.JPasswordField();
        lblIntentos = new javax.swing.JLabel();
        btnIngresar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Pitazo - FrmLogin");
        setResizable(false);

        pnlFondo.setBackground(new java.awt.Color(238, 241, 245));
        pnlFondo.setPreferredSize(new java.awt.Dimension(420, 270));
        pnlFondo.setLayout(null);

        pnlEncabezado.setBackground(new java.awt.Color(31, 58, 96));
        pnlEncabezado.setLayout(null);

        lblTitulo.setText("Pitazo");
        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlEncabezado.add(lblTitulo);
        lblTitulo.setBounds(0, 0, 420, 50);

        pnlFondo.add(pnlEncabezado);
        pnlEncabezado.setBounds(0, 0, 420, 50);

        lblSubtitulo.setText("Iniciar sesión");
        lblSubtitulo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(31, 58, 96));
        lblSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlFondo.add(lblSubtitulo);
        lblSubtitulo.setBounds(0, 62, 420, 22);

        lblUsuario.setText("Usuario:");
        lblUsuario.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblUsuario);
        lblUsuario.setBounds(50, 100, 100, 25);

        pnlFondo.add(txtUsuario);
        txtUsuario.setBounds(150, 100, 220, 25);

        lblContrasena.setText("Contraseña:");
        lblContrasena.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pnlFondo.add(lblContrasena);
        lblContrasena.setBounds(50, 140, 100, 25);

        txtContrasena.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtContrasenaActionPerformed(evt);
            }
        });
        pnlFondo.add(txtContrasena);
        txtContrasena.setBounds(150, 140, 220, 25);

        lblIntentos.setText(" ");
        lblIntentos.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblIntentos.setForeground(new java.awt.Color(176, 42, 42));
        lblIntentos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlFondo.add(lblIntentos);
        lblIntentos.setBounds(50, 175, 320, 20);

        btnIngresar.setText("Ingresar");
        btnIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnIngresar);
        btnIngresar.setBounds(100, 210, 100, 32);

        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });
        pnlFondo.add(btnSalir);
        btnSalir.setBounds(220, 210, 100, 32);

        getContentPane().add(pnlFondo, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtContrasenaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtContrasenaActionPerformed
        ingresar();
    }//GEN-LAST:event_txtContrasenaActionPerformed

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarActionPerformed
        ingresar();
    }//GEN-LAST:event_btnIngresarActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        dispose();
    }//GEN-LAST:event_btnSalirActionPerformed

    private void ingresar() {
        try {
            login.iniciarSesion(txtUsuario.getText(), txtContrasena.getPassword());
            dispose();
            navegacion.mostrarMenu();
        } catch (ReglaNegocioException ex) {
            txtContrasena.setText("");
            Dialogos.error(this, ex.getMessage());
            if (login.estaBloqueado()) {
                System.exit(0);
            }
            if (login.intentosRestantes() < LoginControlador.MAX_INTENTOS) {
                lblIntentos.setText("Le quedan " + login.intentosRestantes() + " intento(s).");
            }
            txtContrasena.requestFocus();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIngresar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel lblContrasena;
    private javax.swing.JLabel lblIntentos;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JPanel pnlEncabezado;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
