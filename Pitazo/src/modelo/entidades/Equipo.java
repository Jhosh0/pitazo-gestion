package modelo.entidades;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jhosh0
 */
public class Equipo {

    private int id;
    private String nombre;
    private String ciudad;
    private List<Jugador> jugadores = new ArrayList<>();

    public Equipo() {
    }

    public Equipo(int id, String nombre, String ciudad) {
        this.id = id;
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }

    public void setJugadores(List<Jugador> jugadores) {
        this.jugadores = jugadores != null ? jugadores : new ArrayList<>();
    }

    public boolean tieneJugadores() {
        return !jugadores.isEmpty();
    }

    public boolean tieneJugador(int idJugador) {
        for (Jugador j : jugadores) {
            if (j.getId() == idJugador) {
                return true;
            }
        }
        return false;
    }

    public boolean dorsalOcupado(int dorsal, int idJugadorExcluido) {
        for (Jugador j : jugadores) {
            if (j.getDorsal() == dorsal && j.getId() != idJugadorExcluido) {
                return true;
            }
        }
        return false;
    }

    public boolean agregarJugador(Jugador jugador) {
        if (jugador == null || tieneJugador(jugador.getId()) || dorsalOcupado(jugador.getDorsal(), jugador.getId())) {
            return false;
        }
        return jugadores.add(jugador);
    }

    public boolean quitarJugador(Jugador jugador) {
        if (jugador == null) {
            return false;
        }
        return jugadores.removeIf(j -> j.getId() == jugador.getId());
    }

    public boolean quitarJugadorPorDorsal(int dorsal) {
        return jugadores.removeIf(j -> j.getDorsal() == dorsal);
    }

    @Override
    public String toString() {
        return id + " - " + nombre;
    }
}
