package controlador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import modelo.datos.Repositorio;
import modelo.entidades.Equipo;
import modelo.entidades.Jugador;

public class EstadisticaControlador {

    private static final String MSG_ARCHIVO =
            "No se pudo guardar la información. Revise el archivo de datos.";
    private static final int MAX_MINUTOS_PARTIDO = 120;
    private static final int MAX_GOLES_PARTIDO = 20;
    private static final int MAX_FALTAS_PARTIDO = 30;
    private static final int MAX_AMARILLAS_PARTIDO = 2;
    private static final int MAX_ROJAS_PARTIDO = 1;

    private final Repositorio<Jugador> repoJugadores;
    private final Repositorio<Equipo> repoEquipos;

    public EstadisticaControlador(Repositorio<Jugador> repoJugadores, Repositorio<Equipo> repoEquipos) {
        this.repoJugadores = repoJugadores;
        this.repoEquipos = repoEquipos;
    }

    public void registrar(String idJugadorTexto, String minutosTexto, String golesTexto, String faltasTexto,
            String amarillasTexto, String rojasTexto) throws ReglaNegocioException {
        Jugador jugador = buscarJugador(idJugadorTexto);

        int minutos = leerConTope("Minutos jugados", minutosTexto, MAX_MINUTOS_PARTIDO);
        int goles = leerConTope("Goles", golesTexto, MAX_GOLES_PARTIDO);
        int faltas = leerConTope("Faltas", faltasTexto, MAX_FALTAS_PARTIDO);
        int amarillas = leerConTope("Tarjetas amarillas", amarillasTexto, MAX_AMARILLAS_PARTIDO);
        int rojas = leerConTope("Tarjetas rojas", rojasTexto, MAX_ROJAS_PARTIDO);

        if (minutos == 0 && goles > 0) {
            throw new ReglaNegocioException("Un jugador sin minutos jugados no puede tener goles.");
        }
        if (amarillas == MAX_AMARILLAS_PARTIDO && rojas == 0) {
            throw new ReglaNegocioException("Dos tarjetas amarillas en un partido equivalen a una roja. Registre también la roja.");
        }

        jugador.sumarEstadisticas(minutos, goles, faltas, amarillas, rojas);
        guardar(jugador);
    }

    public void modificar(String idJugadorTexto, String minutosTexto, String golesTexto, String faltasTexto,
            String amarillasTexto, String rojasTexto) throws ReglaNegocioException {
        Jugador jugador = buscarJugador(idJugadorTexto);

        int minutos = Validaciones.convertirEnteroNoNegativo("Minutos jugados", minutosTexto);
        int goles = Validaciones.convertirEnteroNoNegativo("Goles", golesTexto);
        int faltas = Validaciones.convertirEnteroNoNegativo("Faltas", faltasTexto);
        int amarillas = Validaciones.convertirEnteroNoNegativo("Tarjetas amarillas", amarillasTexto);
        int rojas = Validaciones.convertirEnteroNoNegativo("Tarjetas rojas", rojasTexto);

        if (minutos == 0 && goles > 0) {
            throw new ReglaNegocioException("Un jugador sin minutos jugados no puede tener goles.");
        }

        jugador.establecerEstadisticas(minutos, goles, faltas, amarillas, rojas);
        guardar(jugador);
    }

    public Jugador consultarPorJugador(String idJugadorTexto) throws ReglaNegocioException {
        return buscarJugador(idJugadorTexto);
    }

    public List<Jugador> consultarPorEquipo(Equipo equipoElegido) throws ReglaNegocioException {
        return new ArrayList<>(resolverEquipo(equipoElegido).getJugadores());
    }

    public ResumenEquipo resumirEquipo(Equipo equipoElegido) throws ReglaNegocioException {
        Equipo equipo = resolverEquipo(equipoElegido);
        ResumenEquipo resumen = new ResumenEquipo(equipo);
        for (Jugador j : equipo.getJugadores()) {
            resumen.minutos += j.getMinutosJugados();
            resumen.goles += j.getGoles();
            resumen.faltas += j.getFaltas();
            resumen.amarillas += j.contarAmarillas();
            resumen.rojas += j.contarRojas();
            if (resumen.goleador == null || j.getGoles() > resumen.goleador.getGoles()) {
                resumen.goleador = j;
            }
        }
        if (resumen.goleador != null && resumen.goleador.getGoles() == 0) {
            resumen.goleador = null;
        }
        return resumen;
    }

    public List<Equipo> listarEquipos() throws ReglaNegocioException {
        try {
            return repoEquipos.listar();
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los equipos.", e);
        }
    }

    private int leerConTope(String campo, String texto, int maximo) throws ReglaNegocioException {
        int valor = Validaciones.convertirEnteroNoNegativo(campo, texto);
        return Validaciones.validarRango(campo, valor, 0, maximo);
    }

    private void guardar(Jugador jugador) throws ReglaNegocioException {
        try {
            repoJugadores.actualizar(jugador);
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    private Jugador buscarJugador(String idTexto) throws ReglaNegocioException {
        int id = Validaciones.convertirEnteroPositivo("Identificación del jugador", idTexto);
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

    public static class ResumenEquipo {

        public final Equipo equipo;
        public int minutos;
        public int goles;
        public int faltas;
        public int amarillas;
        public int rojas;
        public Jugador goleador;

        public ResumenEquipo(Equipo equipo) {
            this.equipo = equipo;
        }
    }
}
