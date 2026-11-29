package modelo.datos;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import modelo.entidades.Equipo;
import modelo.entidades.Jugador;

/**
 *
 * @author jhosh0
 */
public class RepositorioJugador implements Repositorio<Jugador> {

    private static final int CAMPOS = 11;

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

        try (PrintWriter pw = new PrintWriter(new FileWriter(fichero))) {
            for (Jugador j : jugadores) {
                pw.println(j.getId() + ";"
                        + j.getNombre() + ";"
                        + j.getApellido() + ";"
                        + j.getEdad() + ";"
                        + j.getEquipo().getId() + ";"
                        + j.getDorsal() + ";"
                        + j.getMinutosJugados() + ";"
                        + j.getGoles() + ";"
                        + j.getFaltas() + ";"
                        + j.contarAmarillas() + ";"
                        + j.contarRojas());
            }
        }
    }

    private void cargarArchivo() throws IOException {
        File fichero = new File(archivo);
        if (!fichero.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] datos = linea.split(";", -1);
                if (datos.length != CAMPOS) {
                    throw new IOException("Línea con formato inválido en " + archivo + ": " + linea);
                }
                try {
                    Equipo equipo = repoEquipos.buscarPorId(Integer.parseInt(datos[4].trim()));
                    if (equipo == null) {
                        throw new IOException("Jugador sin equipo válido en " + archivo + ": " + linea);
                    }

                    Jugador j = new Jugador(
                            Integer.parseInt(datos[0].trim()),
                            datos[1],
                            datos[2],
                            Integer.parseInt(datos[3].trim()),
                            equipo,
                            Integer.parseInt(datos[5].trim()),
                            Integer.parseInt(datos[6].trim()),
                            Integer.parseInt(datos[7].trim()),
                            Integer.parseInt(datos[8].trim()),
                            Integer.parseInt(datos[9].trim()),
                            Integer.parseInt(datos[10].trim()));

                    jugadores.add(j);
                    equipo.agregarJugador(j);
                } catch (NumberFormatException ex) {
                    throw new IOException("Dato numérico inválido en " + archivo + ": " + linea, ex);
                }
            }
        }
    }
}
