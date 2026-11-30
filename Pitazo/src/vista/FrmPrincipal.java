/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import controlador.CampeonatoControlador;
import controlador.EquipoControlador;
import controlador.EstadisticaControlador;
import controlador.JugadorControlador;
import controlador.PartidoControlador;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import modelo.entidades.Rol;
import modelo.entidades.Usuario;

/**
 *
 * @author jhosh0
 */
public class FrmPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmPrincipal.class.getName());

    private final Usuario usuario;
    private final EquipoControlador equipoControlador;
    private final JugadorControlador jugadorControlador;
    private final CampeonatoControlador campeonatoControlador;
    private final PartidoControlador partidoControlador;
    private final EstadisticaControlador estadisticaControlador;
    private final Runnable alCerrarSesion;
    
    
    /**
     * Creates new form FrmPrincipal
     */
    public FrmPrincipal(Usuario usuario,
                        EquipoControlador equipoControlador,
                        JugadorControlador jugadorControlador,
                        CampeonatoControlador campeonatoControlador,
                        PartidoControlador partidoControlador,
                        EstadisticaControlador estadisticaControlador,
                        Runnable alCerrarSesion) {
        this.usuario = usuario;
        this.equipoControlador = equipoControlador;
        this.jugadorControlador = jugadorControlador;
        this.campeonatoControlador = campeonatoControlador;
        this.partidoControlador = partidoControlador;
        this.estadisticaControlador = estadisticaControlador;
        this.alCerrarSesion = alCerrarSesion;

        initComponents();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // El botón de arriba a la derecha muestra el nombre del usuario que inició sesión.
        btnUsuario.setText(usuario.getNombreUsuario());
        btnUsuario.setToolTipText(usuario.getNombreCompleto() + " - "
                + usuario.getRol().name().toLowerCase());

        conectarBotones();
    }
    
    private void conectarBotones() {
        btnEstadios.addActionListener(e -> abrirEstadios());
        btnTorneos.addActionListener(e -> abrirTorneos());
        btnEquipos.addActionListener(e -> abrirEquipos());
        btnJugadores.addActionListener(e -> abrirJugadores());
        btnPartidos.addActionListener(e -> abrirPartidos());
        btnEstadisticas.addActionListener(e -> abrirEstadisticas());
        btnCerrarSesion.addActionListener(e -> cerrarSesion());
        btnUsuario.addActionListener(e -> mostrarPerfil());
    }
    
    private void abrirEquipos() {
        if (tieneAcceso(true)) abrirModulo(new FrmGestionEquipo(equipoControlador));
    }

    private void abrirJugadores() {
        if (tieneAcceso(true)) abrirModulo(new FrmGestionJugador(jugadorControlador, this));
    }

    private void abrirTorneos() {
        if (tieneAcceso(true)) abrirModulo(new FrmGestionCampeonato(campeonatoControlador, this));
    }

    private void abrirPartidos() {
        if (tieneAcceso(false)) abrirModulo(new formPartidos(partidoControlador));
    }

    private void abrirEstadisticas() {
        if (tieneAcceso(false)) abrirModulo(new FrmEstadisticaJugador(estadisticaControlador, this));
    }

    private void abrirEstadios() {
        if (!tieneAcceso(true)) return;
        JOptionPane.showMessageDialog(this, "El módulo de Estadios está en desarrollo.",
                "Módulo en desarrollo", JOptionPane.INFORMATION_MESSAGE);
        // TODO persona de Estadios: abrirModulo(new FrmGestionEstadio(estadioControlador, this));
    }
    

        private void cerrarSesion() {
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Desea cerrar la sesión?",
                "Cerrar sesión", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            alCerrarSesion.run(); // vuelve a mostrar el login
            dispose();
        }
    }
    

     private void mostrarPerfil() {
        JOptionPane.showMessageDialog(this,
                "Usuario: " + usuario.getNombreUsuario() + "\n"
                + "Nombre: " + usuario.getNombreCompleto() + "\n"
                + "Perfil: " + usuario.getRol().name().toLowerCase(),
                "Sesión activa", JOptionPane.INFORMATION_MESSAGE);
        
        
    private boolean tieneAcceso(boolean soloAdministrador) {
        if (soloAdministrador && usuario.getRol() != Rol.ADMINISTRADOR) {
            JOptionPane.showMessageDialog(this, "Su perfil no tiene acceso a este módulo.",
                    "Acceso restringido", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
        

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlEncabezado = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        btnUsuario = new javax.swing.JButton();
        pnlContenido = new javax.swing.JPanel();
        btnEstadios = new javax.swing.JButton();
        btnTorneos = new javax.swing.JButton();
        btnEquipos = new javax.swing.JButton();
        btnJugadores = new javax.swing.JButton();
        btnPartidos = new javax.swing.JButton();
        btnEstadisticas = new javax.swing.JButton();
        btnCerrarSesión = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Gestión de Estadios y Torneos - Panel Principal");
        setMaximumSize(new java.awt.Dimension(1000, 700));
        setMinimumSize(new java.awt.Dimension(1000, 700));
        setPreferredSize(new java.awt.Dimension(1000, 700));
        setSize(new java.awt.Dimension(1000, 700));

        pnlEncabezado.setBackground(new java.awt.Color(28, 52, 94));
        pnlEncabezado.setPreferredSize(new java.awt.Dimension(100, 70));
        pnlEncabezado.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Gestión de Estadios y Torneos");
        lblTitulo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        pnlEncabezado.add(lblTitulo, java.awt.BorderLayout.CENTER);

        btnUsuario.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnUsuario.setForeground(new java.awt.Color(255, 255, 255));
        btnUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/circle-user-round.png"))); // NOI18N
        btnUsuario.setText("admin");
        btnUsuario.setToolTipText("");
        btnUsuario.setBorderPainted(false);
        btnUsuario.setContentAreaFilled(false);
        btnUsuario.setFocusPainted(false);
        btnUsuario.addActionListener(this::btnUsuarioActionPerformed);
        pnlEncabezado.add(btnUsuario, java.awt.BorderLayout.LINE_END);

        getContentPane().add(pnlEncabezado, java.awt.BorderLayout.PAGE_START);

        pnlContenido.setBackground(new java.awt.Color(240, 244, 250));
        pnlContenido.setMinimumSize(new java.awt.Dimension(1000, 0));
        pnlContenido.setPreferredSize(new java.awt.Dimension(1000, 0));

        btnEstadios.setBackground(new java.awt.Color(255, 255, 255));
        btnEstadios.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btnEstadios.setForeground(new java.awt.Color(28, 52, 94));
        btnEstadios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/stadium.png"))); // NOI18N
        btnEstadios.setText("Estadios");
        btnEstadios.setBorderPainted(false);
        btnEstadios.setFocusPainted(false);
        btnEstadios.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEstadios.setMaximumSize(new java.awt.Dimension(260, 210));
        btnEstadios.setMinimumSize(new java.awt.Dimension(260, 210));
        btnEstadios.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEstadios.addActionListener(this::btnEstadiosActionPerformed);

        btnTorneos.setBackground(new java.awt.Color(255, 255, 255));
        btnTorneos.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btnTorneos.setForeground(new java.awt.Color(28, 52, 94));
        btnTorneos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/trophy.png"))); // NOI18N
        btnTorneos.setText("Torneos");
        btnTorneos.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnTorneos.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnTorneos.addActionListener(this::btnTorneosActionPerformed);

        btnEquipos.setBackground(new java.awt.Color(255, 255, 255));
        btnEquipos.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btnEquipos.setForeground(new java.awt.Color(28, 52, 94));
        btnEquipos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/group.png"))); // NOI18N
        btnEquipos.setText("Equipos");
        btnEquipos.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEquipos.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEquipos.addActionListener(this::btnEquiposActionPerformed);

        btnJugadores.setBackground(new java.awt.Color(255, 255, 255));
        btnJugadores.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btnJugadores.setForeground(new java.awt.Color(28, 52, 94));
        btnJugadores.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/soccer-player.png"))); // NOI18N
        btnJugadores.setText("Jugadores");
        btnJugadores.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnJugadores.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnJugadores.addActionListener(this::btnJugadoresActionPerformed);

        btnPartidos.setBackground(new java.awt.Color(255, 255, 255));
        btnPartidos.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btnPartidos.setForeground(new java.awt.Color(28, 52, 94));
        btnPartidos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/soccer-field.png"))); // NOI18N
        btnPartidos.setText("Partidos");
        btnPartidos.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPartidos.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPartidos.addActionListener(this::btnPartidosActionPerformed);

        btnEstadisticas.setBackground(new java.awt.Color(255, 255, 255));
        btnEstadisticas.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btnEstadisticas.setForeground(new java.awt.Color(28, 52, 94));
        btnEstadisticas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/result.png"))); // NOI18N
        btnEstadisticas.setText("Estadísticas");
        btnEstadisticas.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEstadisticas.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEstadisticas.addActionListener(this::btnEstadisticasActionPerformed);

        btnCerrarSesión.setBackground(new java.awt.Color(255, 255, 255));
        btnCerrarSesión.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnCerrarSesión.setForeground(new java.awt.Color(28, 52, 94));
        btnCerrarSesión.setText("Cerrar Sesión");
        btnCerrarSesión.setBorderPainted(false);
        btnCerrarSesión.setContentAreaFilled(false);
        btnCerrarSesión.setFocusPainted(false);
        btnCerrarSesión.addActionListener(this::btnCerrarSesiónActionPerformed);

        javax.swing.GroupLayout pnlContenidoLayout = new javax.swing.GroupLayout(pnlContenido);
        pnlContenido.setLayout(pnlContenidoLayout);
        pnlContenidoLayout.setHorizontalGroup(
            pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlContenidoLayout.createSequentialGroup()
                .addGap(0, 143, Short.MAX_VALUE)
                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlContenidoLayout.createSequentialGroup()
                        .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(pnlContenidoLayout.createSequentialGroup()
                                .addComponent(btnJugadores, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnPartidos, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnEstadisticas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(pnlContenidoLayout.createSequentialGroup()
                                .addComponent(btnEstadios, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnTorneos, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnEquipos, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(138, 138, 138))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlContenidoLayout.createSequentialGroup()
                        .addComponent(btnCerrarSesión)
                        .addGap(472, 472, 472))))
        );

        pnlContenidoLayout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnEquipos, btnEstadios, btnJugadores, btnPartidos, btnTorneos});

        pnlContenidoLayout.setVerticalGroup(
            pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlContenidoLayout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnEstadios, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(btnEquipos)
                        .addComponent(btnTorneos, javax.swing.GroupLayout.Alignment.LEADING)))
                .addGap(18, 18, 18)
                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnPartidos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnJugadores, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEstadisticas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(57, 57, 57)
                .addComponent(btnCerrarSesión)
                .addContainerGap(70, Short.MAX_VALUE))
        );

        pnlContenidoLayout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnEquipos, btnEstadios, btnJugadores, btnPartidos, btnTorneos});

        getContentPane().add(pnlContenido, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEstadiosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadiosActionPerformed
       // TODO add your handling code here:
    }//GEN-LAST:event_btnEstadiosActionPerformed

    private void btnTorneosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTorneosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnTorneosActionPerformed

    private void btnJugadoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJugadoresActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnJugadoresActionPerformed

    private void btnEquiposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEquiposActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnEquiposActionPerformed

    private void btnUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnUsuarioActionPerformed

    private void btnPartidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPartidosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnPartidosActionPerformed

    private void btnEstadisticasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadisticasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnEstadisticasActionPerformed

    private void btnCerrarSesiónActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesiónActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCerrarSesiónActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarSesión;
    private javax.swing.JButton btnEquipos;
    private javax.swing.JButton btnEstadios;
    private javax.swing.JButton btnEstadisticas;
    private javax.swing.JButton btnJugadores;
    private javax.swing.JButton btnPartidos;
    private javax.swing.JButton btnTorneos;
    private javax.swing.JButton btnUsuario;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlContenido;
    private javax.swing.JPanel pnlEncabezado;
    // End of variables declaration//GEN-END:variables
}
