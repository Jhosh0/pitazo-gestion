package controlador;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import modelo.datos.Repositorio;
import modelo.datos.RepositorioCampeonato;
import modelo.entidades.Campeonato;
import modelo.entidades.Equipo;
import modelo.entidades.Partido;

public class CampeonatoControlador {

    private static final String MSG_ARCHIVO =
            "No se pudo guardar la información. Revise el archivo de datos.";
    private static final String MSG_LECTURA =
            "No se pudo leer la información de los campeonatos.";
    private static final int ANIO_MINIMO = 1900;

    private final RepositorioCampeonato repoCampeonatos;
    private final Repositorio<Equipo> repoEquipos;
    private final Repositorio<Partido> repoPartidos;

    public CampeonatoControlador(RepositorioCampeonato repoCampeonatos, Repositorio<Equipo> repoEquipos,
            Repositorio<Partido> repoPartidos) {
        this.repoCampeonatos = repoCampeonatos;
        this.repoEquipos = repoEquipos;
        this.repoPartidos = repoPartidos;
    }

    public void registrar(String idTexto, String nombreTexto, String anioTexto) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
        String nombre = Validaciones.validarTextoSeguro("Nombre", nombreTexto);
        int anio = validarAnio(anioTexto);

        if (repoCampeonatos.buscar(id) != null) {
            throw new ReglaNegocioException("Ya existe un campeonato con el ID " + id + ".");
        }
        validarNombreYAnioUnicos(nombre, anio, id);

        try {
            repoCampeonatos.agregar(new Campeonato(id, nombre, anio));
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    public Campeonato consultarPorId(String idTexto) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
        return buscarObligatorio(id);
    }

    public Campeonato consultarPorNombreYAnio(String nombreTexto, String anioTexto) throws ReglaNegocioException {
        String nombre = Validaciones.validarTextoSeguro("Nombre", nombreTexto);
        int anio = Validaciones.convertirEnteroPositivo("Año", anioTexto);
        Campeonato campeonato = repoCampeonatos.buscar(nombre, anio);
        if (campeonato == null) {
            throw new ReglaNegocioException("No se encontró el campeonato «" + nombre + "» del año " + anio + ".");
        }
        return campeonato;
    }

    public List<Campeonato> listarCampeonatos() throws ReglaNegocioException {
        try {
            return repoCampeonatos.listar();
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_LECTURA, e);
        }
    }

    public void modificar(String idTexto, String nombreTexto, String anioTexto) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
        String nombre = Validaciones.validarTextoSeguro("Nombre", nombreTexto);
        int anio = validarAnio(anioTexto);

        Campeonato campeonato = buscarObligatorio(id);
        validarNombreYAnioUnicos(nombre, anio, id);

        campeonato.setNombre(nombre);
        campeonato.setAnio(anio);
        guardar(campeonato);
    }

    public void eliminar(String idTexto) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
        buscarObligatorio(id);

        if (tienePartidos(id)) {
            throw new ReglaNegocioException("No se puede eliminar el campeonato porque tiene partidos asociados.");
        }

        try {
            repoCampeonatos.eliminar(id);
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    public void inscribirEquipo(Campeonato campeonatoElegido, Equipo equipoElegido) throws ReglaNegocioException {
        Campeonato campeonato = resolverCampeonato(campeonatoElegido);
        Equipo equipo = resolverEquipo(equipoElegido);

        if (campeonato.estaInscrito(equipo.getId())) {
            throw new ReglaNegocioException("El equipo " + equipo.getNombre()
                    + " ya está inscrito en " + campeonato.getNombre() + " " + campeonato.getAnio() + ".");
        }

        campeonato.inscribirEquipo(equipo.getId());
        guardar(campeonato);
    }

    public void retirarEquipo(Campeonato campeonatoElegido, Equipo equipoElegido) throws ReglaNegocioException {
        Campeonato campeonato = resolverCampeonato(campeonatoElegido);
        Equipo equipo = resolverEquipo(equipoElegido);

        if (!campeonato.estaInscrito(equipo.getId())) {
            throw new ReglaNegocioException("El equipo " + equipo.getNombre() + " no está inscrito en este campeonato.");
        }
        if (equipoTienePartidosEn(campeonato.getId(), equipo.getId())) {
            throw new ReglaNegocioException("No se puede retirar a " + equipo.getNombre()
                    + " porque ya tiene partidos en este campeonato.");
        }

        campeonato.retirarEquipo(equipo.getId());
        guardar(campeonato);
    }

    public List<Equipo> consultarInscritos(Campeonato campeonatoElegido) throws ReglaNegocioException {
        Campeonato campeonato = resolverCampeonato(campeonatoElegido);
        List<Equipo> inscritos = new ArrayList<>();
        try {
            for (Integer idEquipo : campeonato.getIdsEquiposInscritos()) {
                Equipo equipo = repoEquipos.buscarPorId(idEquipo);
                if (equipo != null) {
                    inscritos.add(equipo);
                }
            }
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los equipos.", e);
        }
        return inscritos;
    }

    public List<Equipo> listarEquiposNoInscritos(Campeonato campeonatoElegido) throws ReglaNegocioException {
        Campeonato campeonato = resolverCampeonato(campeonatoElegido);
        List<Equipo> disponibles = new ArrayList<>();
        for (Equipo equipo : listarEquipos()) {
            if (!campeonato.estaInscrito(equipo.getId())) {
                disponibles.add(equipo);
            }
        }
        return disponibles;
    }

    public boolean estaInscrito(int idCampeonato, int idEquipo) {
        Campeonato campeonato = repoCampeonatos.buscar(idCampeonato);
        return campeonato != null && campeonato.estaInscrito(idEquipo);
    }

    public boolean equipoEstaEnAlgunCampeonato(int idEquipo) {
        try {
            for (Campeonato c : repoCampeonatos.listar()) {
                if (c.estaInscrito(idEquipo)) {
                    return true;
                }
            }
        } catch (IOException e) {
            return false;
        }
        return false;
    }

    private List<Equipo> listarEquipos() throws ReglaNegocioException {
        try {
            return repoEquipos.listar();
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los equipos.", e);
        }
    }

    private int validarAnio(String anioTexto) throws ReglaNegocioException {
        int anio = Validaciones.convertirEnteroPositivo("Año", anioTexto);
        return Validaciones.validarRango("Año", anio, ANIO_MINIMO, LocalDate.now().getYear() + 1);
    }

    private void validarNombreYAnioUnicos(String nombre, int anio, int idActual) throws ReglaNegocioException {
        Campeonato existente = repoCampeonatos.buscar(nombre, anio);
        if (existente != null && existente.getId() != idActual) {
            throw new ReglaNegocioException("Ya existe el campeonato «" + nombre + "» en el año " + anio + ".");
        }
    }

    private boolean tienePartidos(int idCampeonato) throws ReglaNegocioException {
        for (Partido p : listarPartidos()) {
            if (p.getIdCampeonato() == idCampeonato) {
                return true;
            }
        }
        return false;
    }

    private boolean equipoTienePartidosEn(int idCampeonato, int idEquipo) throws ReglaNegocioException {
        for (Partido p : listarPartidos()) {
            if (p.getIdCampeonato() == idCampeonato
                    && (p.getIdEquipoLocal() == idEquipo || p.getIdEquipoVisitante() == idEquipo)) {
                return true;
            }
        }
        return false;
    }

    private List<Partido> listarPartidos() throws ReglaNegocioException {
        if (repoPartidos == null) {
            return new ArrayList<>();
        }
        try {
            return repoPartidos.listar();
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los partidos.", e);
        }
    }

    private void guardar(Campeonato campeonato) throws ReglaNegocioException {
        try {
            repoCampeonatos.actualizar(campeonato);
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    private Campeonato resolverCampeonato(Campeonato elegido) throws ReglaNegocioException {
        if (elegido == null) {
            throw new ReglaNegocioException("Debe seleccionar un campeonato.");
        }
        return buscarObligatorio(elegido.getId());
    }

    private Equipo resolverEquipo(Equipo elegido) throws ReglaNegocioException {
        if (elegido == null) {
            throw new ReglaNegocioException("Debe seleccionar un equipo.");
        }
        try {
            Equipo guardado = repoEquipos.buscarPorId(elegido.getId());
            if (guardado == null) {
                throw new ReglaNegocioException("El equipo seleccionado ya no existe.");
            }
            return guardado;
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los equipos.", e);
        }
    }

    private Campeonato buscarObligatorio(int id) throws ReglaNegocioException {
        Campeonato campeonato = repoCampeonatos.buscar(id);
        if (campeonato == null) {
            throw new ReglaNegocioException("No se encontró ningún campeonato con el ID " + id + ".");
        }
        return campeonato;
    }
}
