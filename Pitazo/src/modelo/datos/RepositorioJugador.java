/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.datos;

import java.io.IOException;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import modelo.entidades.Equipo;
import modelo.entidades.Jugador;


/**
 *
 * @author jhosh0
 */
public class RepositorioJugador implements Repositorio<Jugador> {
    
    private final ArrayList<Jugador> jugadores = new ArrayList<>();
    private final RepositorioEquipo repoEquipos;
    private final String archivo;
    
    public RepositorioJugador(RepositorioEquipo repoEquipos, String archivo) throws IOException {
        this.repoEquipos = repoEquipos;
        this.archivo = archivo;
        cargarArchivo();
    }


    @Override
    public boolean agregar(Jugador jugador) throws IOException {
        if (jugador == null || existe(jugador.getId())) {
            return false;
        }
        jugadores.add(jugador);
        guardarArchivo();
        return true;
    }

    @Override
    public Jugador buscarPorId(int id) throws IOException {
        for (Jugador jugador : jugadores) {
            if (jugador.getId() == id) {
                return jugador;
            }
        }
        return null;
    }

    @Override
    public List<Jugador> listar() throws IOException {
        return new ArrayList<>(jugadores);
    }

    @Override
    public boolean actualizar(Jugador jugador) throws IOException {
        if (jugador == null) {
            return false;
        }
        for (int i = 0; i < jugadores.size(); i++) {
            if (jugadores.get(i).getId() == jugador.getId()) {
                jugadores.set(i, jugador);
                guardarArchivo();
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) throws IOException {
        boolean eliminado = jugadores.removeIf(jugador -> jugador.getId() == id);
        if (eliminado) {
            guardarArchivo();
        }
        return eliminado;
    }

    @Override
    public boolean existe(int id) throws IOException {
        return buscarPorId(id) != null;
    }

    
    public List<Jugador> listarPorEquipo(int idEquipo) throws IOException {
        List<Jugador> resultado = new ArrayList<>();
        for (Jugador jugador : jugadores) {
            if (jugador.getEquipo() != null && jugador.getEquipo().getId() == idEquipo) {
                resultado.add(jugador);
            }
        }
        return resultado;
    }

    
    public int contarPorEquipo(int idEquipo) throws IOException {
        return listarPorEquipo(idEquipo).size();
    }
    
    
    private void guardarArchivo() throws IOException {
        File fichero = new File(archivo);
        if (fichero.getParentFile() != null) {
            fichero.getParentFile().mkdirs();
        }

        FileWriter fw = new FileWriter(fichero);
        PrintWriter pw = new PrintWriter(fw);

        for (Jugador j : jugadores) {
            pw.println(j.getId() + ";" +
                       j.getApellido() + ";" +
                       j.getNombre() + ";" +
                       j.getEdad() + ";" +
                       j.getEquipo().getId() + ";" + // Solo el id del equipo.
                       j.getMinutosJugados() + ";" +
                       j.getGoles() + ";" +
                       j.getFaltas() + ";" +
                       j.getTarjetas());
        }

        pw.close();
    }

    
    private void cargarArchivo() throws IOException {
        File fichero = new File(archivo);

        if (!fichero.exists()) {
            return;
        }

        FileReader fr = new FileReader(fichero);
        BufferedReader br = new BufferedReader(fr);

        String linea;
        while ((linea = br.readLine()) != null) {
            String[] datos = linea.split(";", -1);

            if (datos.length == 9) {
                try {
                    int idEquipo = Integer.parseInt(datos[4]);
                    Equipo equipo = repoEquipos.buscarPorId(idEquipo);

                    if (equipo == null) { // Jugador huérfano: su equipo ya no existe.
                        br.close();
                        throw new IOException("Jugador sin equipo válido en " + archivo + ": " + linea);
                    }

                    Jugador j = new Jugador(
                            Integer.parseInt(datos[0]), // id
                            datos[1],                   // apellido
                            datos[2],                   // nombre
                            Integer.parseInt(datos[3]), // edad
                            equipo,                     // equipo
                            Integer.parseInt(datos[5]), // minutos jugados
                            Integer.parseInt(datos[6]), // goles
                            Integer.parseInt(datos[7]), // faltas
                            Integer.parseInt(datos[8])); // tarjetas

                    jugadores.add(j);
                    equipo.agregarJugador(j); // Reconstruye la plantilla.
                } catch (NumberFormatException ex) {
                    br.close();
                    throw new IOException("Dato numérico inválido en " + archivo + ": " + linea);
                }
            }
        }

        br.close();
    }
}
