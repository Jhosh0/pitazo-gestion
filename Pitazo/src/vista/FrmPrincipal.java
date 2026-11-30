package vista;

import controlador.LoginControlador;
import java.awt.Dimension;
import java.awt.Window;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;
import javax.swing.JButton;
import javax.swing.JFrame;
import modelo.entidades.Modulo;
import modelo.entidades.Usuario;

public class FrmPrincipal extends javax.swing.JFrame {

    private static final int ANCHO_TARJETA = 210;
    private static final int ALTO_TARJETA = 100;
    private static final int COLUMNAS = 3;

    private final Navegacion navegacion;
    private final LoginControlador login;
    private boolean sesionCerrada;

    public FrmPrincipal(Navegacion navegacion) {
        this.navegacion = navegacion;
        this.login = navegacion.getLoginControlador();
        initComponents();
        Usuario usuario = login.getUsuarioActual();
        lblSesion.setText("Bienvenido, " + usuario.getNombreCompleto() + " (" + usuario.getNombreUsuario()
                + ")  ·  Rol: " + usuario.getRol().getNombre());
        organizarModulos();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        pnlEncabezado = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblSesion = new javax.swing.JLabel();
        btnCerrarSesion = new javax.swing.JButton();
        btnTorneos = new javax.swing.JButton();
        btnEquipos = new javax.swing.JButton();
        btnJugadores = new javax.swing.JButton();
        btnPartidos = new javax.swing.JButton();
        btnEstadisticas = new javax.swing.JButton();
        btnUsuarios = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Pitazo - FrmPrincipal");
        setResizable(false);

        pnlFondo.setBackground(new java.awt.Color(238, 241, 245));
        pnlFondo.setPreferredSize(new java.awt.Dimension(760, 475));
        pnlFondo.setLayout(null);

        pnlEncabezado.setBackground(new java.awt.Color(31, 58, 96));
        pnlEncabezado.setLayout(null);

        lblTitulo.setText("Panel Principal");
        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlEncabezado.add(lblTitulo);
        lblTitulo.setBounds(0, 0, 760, 50);

        pnlFondo.add(pnlEncabezado);
        pnlEncabezado.setBounds(0, 0, 760, 50);

        lblSesion.setText(" ");
        lblSesion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSesion.setForeground(new java.awt.Color(31, 58, 96));
        pnlFondo.add(lblSesion);
        lblSesion.setBounds(40, 65, 500, 25);

        btnCerrarSesion.setText("Cerrar sesión");
        btnCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarSesionActionPerformed(evt);
            }
        });
        pnlFondo.add(btnCerrarSesion);
        btnCerrarSesion.setBounds(590, 63, 130, 30);

        btnTorneos.setForeground(new java.awt.Color(31, 58, 96));
        btnTorneos.setText("<html><center><span style='font-size:17pt'>Torneos</span><br><span style='font-size:9pt'>Campeonatos e inscripción</span></center></html>");
        btnTorneos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTorneosActionPerformed(evt);
            }
        });
        pnlFondo.add(btnTorneos);
        btnTorneos.setBounds(40, 120, 210, 100);

        btnEquipos.setForeground(new java.awt.Color(31, 58, 96));
        btnEquipos.setText("<html><center><span style='font-size:17pt'>Equipos</span><br><span style='font-size:9pt'>Equipos y ciudades</span></center></html>");
        btnEquipos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEquiposActionPerformed(evt);
            }
        });
        pnlFondo.add(btnEquipos);
        btnEquipos.setBounds(270, 120, 210, 100);

        btnJugadores.setForeground(new java.awt.Color(31, 58, 96));
        btnJugadores.setText("<html><center><span style='font-size:17pt'>Jugadores</span><br><span style='font-size:9pt'>Plantillas por equipo</span></center></html>");
        btnJugadores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnJugadoresActionPerformed(evt);
            }
        });
        pnlFondo.add(btnJugadores);
        btnJugadores.setBounds(40, 270, 210, 100);

        btnPartidos.setForeground(new java.awt.Color(31, 58, 96));
        btnPartidos.setText("<html><center><span style='font-size:17pt'>Partidos</span><br><span style='font-size:9pt'>Programación y resultados</span></center></html>");
        btnPartidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPartidosActionPerformed(evt);
            }
        });
        pnlFondo.add(btnPartidos);
        btnPartidos.setBounds(500, 120, 210, 100);

        btnEstadisticas.setForeground(new java.awt.Color(31, 58, 96));
        btnEstadisticas.setText("<html><center><span style='font-size:17pt'>Estadísticas</span><br><span style='font-size:9pt'>Goles, minutos y tarjetas</span></center></html>");
        btnEstadisticas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEstadisticasActionPerformed(evt);
            }
        });
        pnlFondo.add(btnEstadisticas);
        btnEstadisticas.setBounds(270, 270, 210, 100);

        btnUsuarios.setForeground(new java.awt.Color(31, 58, 96));
        btnUsuarios.setText("<html><center><span style='font-size:17pt'>Usuarios</span><br><span style='font-size:9pt'>Cuentas y roles</span></center></html>");
        btnUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsuariosActionPerformed(evt);
            }
        });
        pnlFondo.add(btnUsuarios);
        btnUsuarios.setBounds(500, 270, 210, 100);

        getContentPane().add(pnlFondo, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        cerrarSesion();
    }//GEN-LAST:event_btnCerrarSesionActionPerformed

    private void btnTorneosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTorneosActionPerformed
        abrir(Modulo.CAMPEONATOS, () -> new FrmGestionCampeonato(navegacion.getCampeonatoControlador(), this));
    }//GEN-LAST:event_btnTorneosActionPerformed

    private void btnEquiposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEquiposActionPerformed
        abrir(Modulo.EQUIPOS, () -> new FrmGestionEquipo(navegacion.getEquipoControlador()));
    }//GEN-LAST:event_btnEquiposActionPerformed

    private void btnJugadoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJugadoresActionPerformed
        abrir(Modulo.JUGADORES, () -> new FrmGestionJugador(navegacion.getJugadorControlador(), this));
    }//GEN-LAST:event_btnJugadoresActionPerformed

    private void btnPartidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPartidosActionPerformed
       abrir(Modulo.PARTIDOS, () -> new formPartidos(navegacion.getPartidoControlador()));
    }//GEN-LAST:event_btnPartidosActionPerformed

    private void btnEstadisticasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadisticasActionPerformed
        abrir(Modulo.ESTADISTICAS, () -> new FrmEstadisticaJugador(navegacion.getEstadisticaControlador(), this));
    }//GEN-LAST:event_btnEstadisticasActionPerformed

    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuariosActionPerformed
        abrir(Modulo.USUARIOS, () -> new FrmGestionUsuario(navegacion.getUsuarioControlador(), this));
    }//GEN-LAST:event_btnUsuariosActionPerformed

    @Override
    public void setVisible(boolean visible) {
        if (visible && sesionCerrada) {
            return;
        }
        super.setVisible(visible);
    }

    private void organizarModulos() {
        Map<JButton, Modulo> modulos = new LinkedHashMap<>();
        
        modulos.put(btnTorneos, Modulo.CAMPEONATOS);
        modulos.put(btnEquipos, Modulo.EQUIPOS);
        modulos.put(btnJugadores, Modulo.JUGADORES);
        modulos.put(btnPartidos, Modulo.PARTIDOS);
        modulos.put(btnEstadisticas, Modulo.ESTADISTICAS);
        modulos.put(btnUsuarios, Modulo.USUARIOS);

        int visibles = 0;
        for (Map.Entry<JButton, Modulo> entrada : modulos.entrySet()) {
            JButton boton = entrada.getKey();
            boolean permitido = login.tieneAcceso(entrada.getValue());
            boton.setVisible(permitido);
            if (permitido) {
                int columna = visibles % COLUMNAS;
                int fila = visibles / COLUMNAS;
                boton.setBounds(40 + columna * 235, 115 + fila * 115, ANCHO_TARJETA, ALTO_TARJETA);
                visibles++;
            }
        }
        int filas = (visibles + COLUMNAS - 1) / COLUMNAS;
        pnlFondo.setPreferredSize(new Dimension(pnlFondo.getPreferredSize().width, 115 + filas * 115 + 15));
        pack();
    }

private void abrir(Modulo modulo, Supplier<JFrame> formulario) {
        if (!login.tieneAcceso(modulo)) {
            Dialogos.error(this, "Su rol no tiene permiso para el módulo de " + modulo.getNombre() + ".");
            return;
        }
        JFrame ventana = formulario.get();
        ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (!sesionCerrada) {
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        FrmPrincipal.this.setVisible(true);
                        FrmPrincipal.this.toFront();
                    });
                }
            }
        });
        setVisible(false);
        ventana.setVisible(true);
    }


    private void abrirPendiente(Modulo modulo) {
        Dialogos.info(this, "El módulo de " + modulo.getNombre() + " todavía no está conectado al menú.");
    }

    private void cerrarSesion() {
        if (!Dialogos.confirmar(this, "¿Desea cerrar la sesión?")) {
            return;
        }
        sesionCerrada = true;
        login.cerrarSesion();
        for (Window ventana : Window.getWindows()) {
            if (ventana != this && ventana.isDisplayable()) {
                ventana.dispose();
            }
        }
        dispose();
        navegacion.mostrarLogin();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnEquipos;
    private javax.swing.JButton btnEstadisticas;
    private javax.swing.JButton btnJugadores;
    private javax.swing.JButton btnPartidos;
    private javax.swing.JButton btnTorneos;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JLabel lblSesion;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlEncabezado;
    private javax.swing.JPanel pnlFondo;
    // End of variables declaration//GEN-END:variables
}
