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
import vista.FrmPrincipal;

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
            // TODO compañeros: crear aquí sus repositorios (estadios, usuarios...)

            EquipoControlador equipoControlador = new EquipoControlador(repoEquipos);
            JugadorControlador jugadorControlador = new JugadorControlador(repoJugadores, repoEquipos);
            CampeonatoControlador campeonatoControlador =
                    new CampeonatoControlador(repoCampeonatos, repoEquipos, repoPartidos);
            EstadisticaControlador estadisticaControlador =
                    new EstadisticaControlador(repoJugadores, repoEquipos);
            // TODO compañeros: crear aquí sus controladores

           /* SwingUtilities.invokeLater(() ->
                    new FrmPrincipal(equipoControlador, jugadorControlador).setVisible(true)); */

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "No se pudieron cargar los datos: " + e.getMessage(),
                    "Error al iniciar", JOptionPane.ERROR_MESSAGE);
        }
    }
}
