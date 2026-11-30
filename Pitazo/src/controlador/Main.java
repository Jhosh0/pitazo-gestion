/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import modelo.datos.RepositorioEquipo;
import modelo.datos.RepositorioJugador;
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
            // TODO compañeros: crear aquí sus repositorios (estadios, campeonatos, partidos...)

            EquipoControlador equipoControlador = new EquipoControlador(repoEquipos);
            JugadorControlador jugadorControlador = new JugadorControlador(repoJugadores, repoEquipos);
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
