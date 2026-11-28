/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
    private List<Jugador> jugadores;

    public Equipo() {
    }

    public Equipo(int id, String nombre, String ciudad) {
        this.id = id;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.jugadores = new ArrayList<>();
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
        this.jugadores = jugadores;
    }

    //métodos
    public boolean tieneJugador(int idJugador) {
        for (Jugador j : jugadores) {
            if (j.getId() == idJugador) {
                return true;
            }
        }
        return false;
    }

    public boolean agregarJugador(Jugador jugador) {
        if (jugador == null) {
            return false;
        }

        for (Jugador j : jugadores) {
            if (tieneJugador(jugador.getId()) || j.getDorsal() == jugador.getDorsal()) {
                return false;
            }
        }
        return jugadores.add(jugador);
    }

    public boolean quitarJugador(Jugador jugador) {
        if (jugador == null) {
            return false;
        }
        return jugadores.remove(jugador);
    }

    public boolean quitarJugadorPorDorsal(int dorsal) {
        for (Jugador j : jugadores) {
            if (j.getDorsal() == dorsal) {
                return jugadores.remove(j);
            }
        }
        return false;
    }

}
