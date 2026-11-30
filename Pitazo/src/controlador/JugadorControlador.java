package controlador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import modelo.datos.Repositorio;
import modelo.entidades.Equipo;
import modelo.entidades.Jugador;

/**
 *
 * @author jhosh0
 */
public class JugadorControlador {

    private static final String MSG_ARCHIVO =
            "No se pudo guardar la información. Revise el archivo de datos.";
    private static final int EDAD_MINIMA = 10;
    private static final int EDAD_MAXIMA = 60;
    private static final int DORSAL_MINIMO = 1;
    private static final int DORSAL_MAXIMO = 99;

    private final Repositorio<Jugador> repoJugadores;
    private final Repositorio<Equipo> repoEquipos;

    public JugadorControlador(Repositorio<Jugador> repoJugadores, Repositorio<Equipo> repoEquipos) {
        this.repoJugadores = repoJugadores;
        this.repoEquipos = repoEquipos;
    }

    public void registrar(String idTexto, String apellidoTexto, String nombreTexto, String edadTexto,
            String dorsalTexto, Equipo equipoElegido) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("Identificación", idTexto);
        String apellido = Validaciones.validarTextoSeguro("Apellido", apellidoTexto);
        String nombre = Validaciones.validarTextoSeguro("Nombre", nombreTexto);
        int edad = validarEdad(edadTexto);
        int dorsal = validarDorsal(dorsalTexto);

        try {
            Equipo equipo = resolverEquipo(equipoElegido);

            if (repoJugadores.existe(id)) {
                throw new ReglaNegocioException("Ya existe un jugador con la identificación " + id + ".");
            }
            validarDorsalLibre(equipo, dorsal, id);

            Jugador jugador = new Jugador(id, nombre, apellido, edad, equipo, dorsal);
            repoJugadores.agregar(jugador);
            equipo.agregarJugador(jugador);
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    public Jugador consultarPorId(String idTexto) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("Identificación", idTexto);
        return buscarObligatorio(id);
    }

    public List<Jugador> listarJugadores() throws ReglaNegocioException {
        try {
            return repoJugadores.listar();
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los jugadores.", e);
        }
    }

    public void modificar(String idTexto, String apellidoTexto, String nombreTexto, String edadTexto,
            String dorsalTexto, Equipo equipoElegido) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("Identificación", idTexto);
        String apellido = Validaciones.validarTextoSeguro("Apellido", apellidoTexto);
        String nombre = Validaciones.validarTextoSeguro("Nombre", nombreTexto);
        int edad = validarEdad(edadTexto);
        int dorsal = validarDorsal(dorsalTexto);

        try {
            Jugador jugador = buscarObligatorio(id);
            Equipo nuevo = resolverEquipo(equipoElegido);
            Equipo anterior = jugador.getEquipo();

            validarDorsalLibre(nuevo, dorsal, id);

            jugador.setApellido(apellido);
            jugador.setNombre(nombre);
            jugador.setEdad(edad);
            jugador.setDorsal(dorsal);

            if (anterior == null || anterior.getId() != nuevo.getId()) {
                if (anterior != null) {
                    anterior.quitarJugador(jugador);
                }
                jugador.setEquipo(nuevo);
                nuevo.agregarJugador(jugador);
            }

            repoJugadores.actualizar(jugador);
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    public void eliminar(String idTexto) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("Identificación", idTexto);
        Jugador jugador = buscarObligatorio(id);

        try {
            if (jugador.getEquipo() != null) {
                jugador.getEquipo().quitarJugador(jugador);
            }
            repoJugadores.eliminar(id);
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    public List<Equipo> listarEquiposDisponibles() throws ReglaNegocioException {
        try {
            return repoEquipos.listar();
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los equipos.", e);
        }
    }

    public List<Jugador> consultarPlantilla(Equipo equipoElegido) throws ReglaNegocioException {
        try {
            return new ArrayList<>(resolverEquipo(equipoElegido).getJugadores());
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los equipos.", e);
        }
    }

    public Jugador buscarJugador(int id) throws ReglaNegocioException {
        return buscarObligatorio(id);
    }

    public List<Jugador> listarPorEquipo(int idEquipo) throws ReglaNegocioException {
        try {
            Equipo equipo = repoEquipos.buscarPorId(idEquipo);
            if (equipo == null) {
                throw new ReglaNegocioException("No se encontró ningún equipo con el ID " + idEquipo + ".");
            }
            return new ArrayList<>(equipo.getJugadores());
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los equipos.", e);
        }
    }

    private int validarEdad(String edadTexto) throws ReglaNegocioException {
        int edad = Validaciones.convertirEnteroNoNegativo("Edad", edadTexto);
        return Validaciones.validarRango("Edad", edad, EDAD_MINIMA, EDAD_MAXIMA);
    }

    private int validarDorsal(String dorsalTexto) throws ReglaNegocioException {
        int dorsal = Validaciones.convertirEnteroPositivo("Dorsal", dorsalTexto);
        return Validaciones.validarRango("Dorsal", dorsal, DORSAL_MINIMO, DORSAL_MAXIMO);
    }

    private void validarDorsalLibre(Equipo equipo, int dorsal, int idJugador) throws ReglaNegocioException {
        if (equipo.dorsalOcupado(dorsal, idJugador)) {
            throw new ReglaNegocioException("El dorsal " + dorsal + " ya está ocupado en " + equipo.getNombre() + ".");
        }
    }

    private Equipo resolverEquipo(Equipo elegido) throws ReglaNegocioException, IOException {
        if (elegido == null) {
            throw new ReglaNegocioException("Debe seleccionar un equipo.");
        }
        Equipo guardado = repoEquipos.buscarPorId(elegido.getId());
        if (guardado == null) {
            throw new ReglaNegocioException("El equipo seleccionado ya no existe.");
        }
        return guardado;
    }

    private Jugador buscarObligatorio(int id) throws ReglaNegocioException {
        try {
            Jugador jugador = repoJugadores.buscarPorId(id);
            if (jugador == null) {
                throw new ReglaNegocioException("No se encontró ningún jugador con la identificación " + id + ".");
            }
            return jugador;
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los jugadores.", e);
        }
    }
}
