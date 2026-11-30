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
import vista.Navegacion;

/**
 *
 * @author jhosh0
 */
public class Main {

    public static void main(String[] args) {
        try {
            // Orden: primero lo que no depende de nada, luego lo que depende.
            RepositorioEquipo repoEquipos = new RepositorioEquipo("datos/equipos.txt");
            RepositorioJugador repoJugadores = new RepositorioJugador(repoEquipos, "datos/jugadores.txt");
            RepositorioCampeonato repoCampeonatos = new RepositorioCampeonato("datos/campeonatos.txt");
            RepositorioPartido repoPartidos = new RepositorioPartido("datos/partidos.txt");
            RepositorioUsuario repoUsuarios = new RepositorioUsuario("datos/usuarios.txt");
            // TODO compañeros: crear aquí sus repositorios (estadios...)

            LoginControlador loginControlador = new LoginControlador(repoUsuarios);
            UsuarioControlador usuarioControlador = new UsuarioControlador(repoUsuarios, loginControlador);
            EquipoControlador equipoControlador = new EquipoControlador(repoEquipos);
            JugadorControlador jugadorControlador = new JugadorControlador(repoJugadores, repoEquipos);
            CampeonatoControlador campeonatoControlador =
                    new CampeonatoControlador(repoCampeonatos, repoEquipos, repoPartidos);
            EstadisticaControlador estadisticaControlador =
                    new EstadisticaControlador(repoJugadores, repoEquipos);
            PartidoControlador partidoControlador = new PartidoControlador(repoPartidos);
            // TODO compañeros: crear aquí sus controladores

           loginControlador.crearAdministradorInicial();
            Navegacion navegacion = new Navegacion(loginControlador, usuarioControlador, equipoControlador,
                    jugadorControlador, campeonatoControlador, estadisticaControlador, partidoControlador);
            SwingUtilities.invokeLater(navegacion::mostrarLogin);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "No se pudieron cargar los datos: " + e.getMessage(),
                    "Error al iniciar", JOptionPane.ERROR_MESSAGE);
        } catch (ReglaNegocioException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error al iniciar", JOptionPane.ERROR_MESSAGE);
        }
    }
}
