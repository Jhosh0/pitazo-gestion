package modelo.entidades;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jhosh0
 */
public class Jugador extends Persona {

    private Equipo equipo;
    private int dorsal;
    private int minutosJugados;
    private int goles;
    private int faltas;
    private final List<TipoTarjeta> tarjetas = new ArrayList<>();

    public Jugador(int id, String nombre, String apellido, int edad, Equipo equipo, int dorsal) {
        super(id, nombre, apellido, edad);
        this.equipo = equipo;
        this.dorsal = dorsal;
    }

    public Jugador(int id, String nombre, String apellido, int edad, Equipo equipo, int dorsal,
            int minutosJugados, int goles, int faltas, int amarillas, int rojas) {
        this(id, nombre, apellido, edad, equipo, dorsal);
        establecerEstadisticas(minutosJugados, goles, faltas, amarillas, rojas);
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }

    public int getMinutosJugados() {
        return minutosJugados;
    }

    public int getGoles() {
        return goles;
    }

    public int getFaltas() {
        return faltas;
    }

    public List<TipoTarjeta> getTarjetas() {
        return new ArrayList<>(tarjetas);
    }

    public int contarAmarillas() {
        return contarTarjetas(TipoTarjeta.AMARILLA);
    }

    public int contarRojas() {
        return contarTarjetas(TipoTarjeta.ROJA);
    }

    public void sacarTarjeta(TipoTarjeta tipo) {
        if (tipo != null) {
            tarjetas.add(tipo);
        }
    }

    public void sumarEstadisticas(int minutos, int goles, int faltas, int amarillas, int rojas) {
        this.minutosJugados += minutos;
        this.goles += goles;
        this.faltas += faltas;
        agregarTarjetas(TipoTarjeta.AMARILLA, amarillas);
        agregarTarjetas(TipoTarjeta.ROJA, rojas);
    }

    public final void establecerEstadisticas(int minutos, int goles, int faltas, int amarillas, int rojas) {
        this.minutosJugados = minutos;
        this.goles = goles;
        this.faltas = faltas;
        tarjetas.clear();
        agregarTarjetas(TipoTarjeta.AMARILLA, amarillas);
        agregarTarjetas(TipoTarjeta.ROJA, rojas);
    }

    public String getNombreCompleto() {
        return getNombre() + " " + getApellido();
    }

    private void agregarTarjetas(TipoTarjeta tipo, int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            tarjetas.add(tipo);
        }
    }

    private int contarTarjetas(TipoTarjeta tipo) {
        int contador = 0;
        for (TipoTarjeta t : tarjetas) {
            if (t == tipo) {
                contador++;
            }
        }
        return contador;
    }

    @Override
    public String toString() {
        return "#" + dorsal + " " + getNombreCompleto();
    }
}
