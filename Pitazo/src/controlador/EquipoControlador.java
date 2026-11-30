/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.IOException;
import java.util.List;
import modelo.datos.Repositorio;
import modelo.entidades.Equipo;
import modelo.entidades.Jugador;

/**
 *
 * @author jhosh0
 */
public class EquipoControlador {

    private static final String MSG_ARCHIVO =
            "No se pudo guardar la información. Revise el archivo de datos.";

    public static void actualizar(String text, String text0, String text1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private final Repositorio<Equipo> repoEquipos;

    public EquipoControlador(Repositorio<Equipo> repoEquipos) {
        this.repoEquipos = repoEquipos;
    }

    public void registrar(String idTexto, String nombreTexto, String ciudadTexto)
            throws ReglaNegocioException, IOException {
        int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
        String nombre = Validaciones.validarTextoSeguro("Nombre", nombreTexto);
        String ciudad = Validaciones.validarTextoSeguro("Ciudad", ciudadTexto);

        try {
            if (repoEquipos.existe(id)) {
                throw new ReglaNegocioException("Ya existe un equipo con el ID " + id + ".");
            }
            repoEquipos.agregar(new Equipo(id, nombre, ciudad));
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    public Equipo consultarPorId(String idTexto) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
        return buscarObligatorio(id);
    }

    public List<Equipo> listarEquipos() throws ReglaNegocioException {
        try {
            return repoEquipos.listar();
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los equipos.", e);
        }
    }

    public void modificar(String idTexto, String nombreTexto, String ciudadTexto)
            throws ReglaNegocioException {

        int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
        String nombre = Validaciones.validarTextoSeguro("Nombre", nombreTexto);
        String ciudad = Validaciones.validarTextoSeguro("Ciudad", ciudadTexto);

        Equipo equipo = buscarObligatorio(id);
        equipo.setNombre(nombre);
        equipo.setCiudad(ciudad);

        try {
            repoEquipos.actualizar(equipo);
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    public void eliminar(String idTexto) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
        Equipo equipo = buscarObligatorio(id);

        if (equipo.tieneJugadores()) {
            throw new ReglaNegocioException(
                    "No se puede eliminar el equipo porque tiene jugadores.");
        }
        if (tienePartidosAsociados(id)) {
            throw new ReglaNegocioException(
                    "No se puede eliminar el equipo porque tiene partidos asociados.");
        }

        try {
            repoEquipos.eliminar(id);
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    public List<Jugador> consultarPlantilla(String idTexto) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
        return buscarObligatorio(id).getJugadores();
    }

    /**
     * Indica si el equipo participa en algún partido.
     * TODO (persona de Partidos): recibir un Repositorio<Partido> en el
     * constructor y devolver true si algún partido usa este equipo como
     * local o visitante.
     */
    public boolean tienePartidosAsociados(int idEquipo) {
        return false;
    }

    private Equipo buscarObligatorio(int id) throws ReglaNegocioException {
        try {
            Equipo equipo = repoEquipos.buscarPorId(id);
            if (equipo == null) {
                throw new ReglaNegocioException("No se encontró ningún equipo con el ID " + id + ".");
            }
            return equipo;
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los equipos.", e);
        }
    }
}
