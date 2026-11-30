/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import modelo.datos.RepositorioCampeonato;
import modelo.datos.RepositorioEquipo;
import modelo.datos.RepositorioJugador;
import modelo.datos.RepositorioPartido;
import modelo.datos.RepositorioUsuario;
import modelo.entidades.Usuario;
import vista.FrmLogin;
import vista.FrmPrincipal;

/**
 *
 * @author jhosh0
 */
public class Main {
    private static EquipoControlador equipoControlador;
    private static JugadorControlador jugadorControlador;
    private static CampeonatoControlador campeonatoControlador;
    private static PartidoControlador partidoControlador;
    private static EstadisticaControlador estadisticaControlador;
    private static UsuarioControlador usuarioControlador;

    public static void main(String[] args) {
        try {
            // Primero lo que no depende de nada, luego lo que depende.
            RepositorioEquipo repoEquipos = new RepositorioEquipo("datos/equipos.txt");
            RepositorioJugador repoJugadores = new RepositorioJugador(repoEquipos, "datos/jugadores.txt");
            RepositorioCampeonato repoCampeonatos = new RepositorioCampeonato("datos/campeonatos.txt");
            RepositorioPartido repoPartidos = new RepositorioPartido("datos/partidos.txt");
            RepositorioUsuario repoUsuarios = new RepositorioUsuario("datos/usuarios.txt");

            equipoControlador = new EquipoControlador(repoEquipos);
            jugadorControlador = new JugadorControlador(repoJugadores, repoEquipos);
            campeonatoControlador = new CampeonatoControlador(repoCampeonatos, repoEquipos, repoPartidos);
            partidoControlador = new PartidoControlador(repoPartidos);
            estadisticaControlador = new EstadisticaControlador(repoJugadores, repoEquipos);
            usuarioControlador = new UsuarioControlador(repoUsuarios);

            SwingUtilities.invokeLater(Main::mostrarLogin);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "No se pudieron cargar los datos: " + e.getMessage(),
                    "Error al iniciar", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Abre el login. También se usa al cerrar sesión. */
    public static void mostrarLogin() {
        new FrmLogin(usuarioControlador, Main::abrirPrincipal).setVisible(true);
    }

    private static void abrirPrincipal(Usuario usuario) {
        new FrmPrincipal(usuario, equipoControlador, jugadorControlador, campeonatoControlador,
                partidoControlador, estadisticaControlador, Main::mostrarLogin).setVisible(true);
    }
}
