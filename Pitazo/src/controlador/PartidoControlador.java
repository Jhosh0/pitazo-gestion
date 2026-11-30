/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import modelo.datos.Repositorio;
import modelo.entidades.EstadoPartido;
import modelo.entidades.Partido;

/**
 *
 * @author Wilson
 */
// Reglas de negocio de partidos, marcadores y tabla de posiciones
public class PartidoControlador {

    private static final String MSG_ARCHIVO =
            "No se pudo guardar la información. Revise el archivo de datos.";
    private static final String MSG_LECTURA =
            "No se pudo leer la información de los partidos.";

    private final Repositorio<Partido> repoPartidos;

    public PartidoControlador(Repositorio<Partido> repoPartidos) {
        this.repoPartidos = repoPartidos;
    }

    // RF12: programa un partido validando ids, equipos distintos y fecha
    public Partido programarPartido(String idTexto, String idCampeonatoTexto, String idEstadioTexto,
            String idEquipoLocalTexto, String idEquipoVisitanteTexto, String fechaTexto)
            throws ReglaNegocioException {

        int id = Validaciones.convertirEnteroPositivo("ID del partido", idTexto);
        int idCampeonato = Validaciones.convertirEnteroPositivo("ID del campeonato", idCampeonatoTexto);
        int idEstadio = Validaciones.convertirEnteroPositivo("ID del estadio", idEstadioTexto);
        int idEquipoLocal = Validaciones.convertirEnteroPositivo("Equipo local", idEquipoLocalTexto);
        int idEquipoVisitante = Validaciones.convertirEnteroPositivo("Equipo visitante", idEquipoVisitanteTexto);
        String fecha = Validaciones.validarTextoSeguro("Fecha", fechaTexto);

        if (idEquipoLocal == idEquipoVisitante) {
            throw new ReglaNegocioException("Un equipo no puede jugar contra sí mismo.");
        }

        try {
            if (repoPartidos.existe(id)) {
                throw new ReglaNegocioException("Ya existe un partido con el ID " + id + ".");
            }
            Partido partido = new Partido(id, idCampeonato, idEstadio, idEquipoLocal, idEquipoVisitante, fecha);
            repoPartidos.agregar(partido);
            return partido;
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    // RF13: lista todos los partidos
    public List<Partido> listarPartidos() throws ReglaNegocioException {
        try {
            return repoPartidos.listar();
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_LECTURA, e);
        }
    }

    // RF13: filtra los partidos de un campeonato
    public List<Partido> listarPorCampeonato(String idCampeonatoTexto) throws ReglaNegocioException {
        int idCampeonato = Validaciones.convertirEnteroPositivo("ID del campeonato", idCampeonatoTexto);
        List<Partido> filtrados = new ArrayList<>();
        for (Partido p : listarPartidos()) {
            if (p.getIdCampeonato() == idCampeonato) {
                filtrados.add(p);
            }
        }
        return filtrados;
    }

    // RF13: busca un partido por id
    public Partido buscarPorId(String idTexto) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("ID del partido", idTexto);
        return buscarObligatorio(id);
    }

    // RF14: modifica un partido solo si todavia esta programado
    public void editarPartido(String idTexto, String idEstadioTexto,
            String idEquipoLocalTexto, String idEquipoVisitanteTexto, String fechaTexto)
            throws ReglaNegocioException {

        int id = Validaciones.convertirEnteroPositivo("ID del partido", idTexto);
        int idEstadio = Validaciones.convertirEnteroPositivo("ID del estadio", idEstadioTexto);
        int idEquipoLocal = Validaciones.convertirEnteroPositivo("Equipo local", idEquipoLocalTexto);
        int idEquipoVisitante = Validaciones.convertirEnteroPositivo("Equipo visitante", idEquipoVisitanteTexto);
        String fecha = Validaciones.validarTextoSeguro("Fecha", fechaTexto);

        if (idEquipoLocal == idEquipoVisitante) {
            throw new ReglaNegocioException("El equipo local y el visitante no pueden ser el mismo.");
        }

        Partido partido = buscarObligatorio(id);
        if (partido.getEstado() == EstadoPartido.FINALIZADO) {
            throw new ReglaNegocioException("No se puede editar un partido ya finalizado.");
        }

        partido.setIdEstadio(idEstadio);
        partido.setIdEquipoLocal(idEquipoLocal);
        partido.setIdEquipoVisitante(idEquipoVisitante);
        partido.setFecha(fecha);

        try {
            repoPartidos.actualizar(partido);
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    // RF14: elimina un partido si no esta finalizado
    public void eliminarPartido(String idTexto) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("ID del partido", idTexto);
        Partido partido = buscarObligatorio(id);

        if (partido.getEstado() == EstadoPartido.FINALIZADO) {
            throw new ReglaNegocioException("No se puede eliminar un partido finalizado.");
        }

        try {
            repoPartidos.eliminar(id);
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    // RF15 - RF17: guarda goles y pasa el partido a FINALIZADO
    public void registrarResultado(String idPartidoTexto, String golesLocalTexto, String golesVisitanteTexto)
            throws ReglaNegocioException {

        int idPartido = Validaciones.convertirEnteroPositivo("ID del partido", idPartidoTexto);
        int golesLocal = Validaciones.convertirEnteroNoNegativo("Goles del local", golesLocalTexto);
        int golesVisitante = Validaciones.convertirEnteroNoNegativo("Goles del visitante", golesVisitanteTexto);

        Partido partido = buscarObligatorio(idPartido);
        partido.setGolesLocal(golesLocal);
        partido.setGolesVisitante(golesVisitante);
        partido.setEstado(EstadoPartido.FINALIZADO);

        try {
            repoPartidos.actualizar(partido);
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    // Revisa si un equipo tiene partidos registrados (sirve para la validacion de EquipoControlador)
    public boolean equipoTienePartidos(int idEquipo) throws ReglaNegocioException {
        for (Partido p : listarPartidos()) {
            if (p.getIdEquipoLocal() == idEquipo || p.getIdEquipoVisitante() == idEquipo) {
                return true;
            }
        }
        return false;
    }

    // RF20: arma la tabla de posiciones con los partidos finalizados del campeonato
    public List<FilaPosicion> calcularTablaPosiciones(String idCampeonatoTexto) throws ReglaNegocioException {
        int idCampeonato = Validaciones.convertirEnteroPositivo("ID del campeonato", idCampeonatoTexto);
        Map<Integer, FilaPosicion> tabla = new HashMap<>();

        for (Partido p : listarPartidos()) {
            if (p.getIdCampeonato() != idCampeonato || p.getEstado() != EstadoPartido.FINALIZADO) {
                continue;
            }

            FilaPosicion local = tabla.computeIfAbsent(p.getIdEquipoLocal(), FilaPosicion::new);
            FilaPosicion visitante = tabla.computeIfAbsent(p.getIdEquipoVisitante(), FilaPosicion::new);

            int gl = p.getGolesLocal();
            int gv = p.getGolesVisitante();

            local.pj++;
            visitante.pj++;
            local.gf += gl;
            local.gc += gv;
            visitante.gf += gv;
            visitante.gc += gl;

            if (gl > gv) {
                local.pg++;
                local.pts += 3;
                visitante.pp++;
            } else if (gv > gl) {
                visitante.pg++;
                visitante.pts += 3;
                local.pp++;
            } else {
                local.pe++;
                visitante.pe++;
                local.pts += 1;
                visitante.pts += 1;
            }
        }

        List<FilaPosicion> resultado = new ArrayList<>(tabla.values());
        resultado.sort(Comparator
                .comparingInt((FilaPosicion f) -> f.pts).reversed()
                .thenComparingInt(FilaPosicion::getDiferenciaGol).reversed()
                .thenComparingInt((FilaPosicion f) -> f.gf).reversed());
        return resultado;
    }

    private Partido buscarObligatorio(int id) throws ReglaNegocioException {
        try {
            Partido partido = repoPartidos.buscarPorId(id);
            if (partido == null) {
                throw new ReglaNegocioException("No se encontró ningún partido con el ID " + id + ".");
            }
            return partido;
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_LECTURA, e);
        }
    }

    // Fila con datos resumidos para mostrar en la tabla de posiciones
    public static class FilaPosicion {

        public final int idEquipo;
        public int pj;
        public int pg;
        public int pe;
        public int pp;
        public int gf;
        public int gc;
        public int pts;

        public FilaPosicion(int idEquipo) {
            this.idEquipo = idEquipo;
        }

        public int getDiferenciaGol() {
            return gf - gc;
        }
    }
}