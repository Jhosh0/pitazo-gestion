/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

import modelo.entidades.Persona;
import modelo.entidades.TipoTarjeta;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jhosh0
 */
public class Jugador extends Persona {

    private Equipo equipo;
    private int minutosJugados;
    private int goles;
    private int faltas;
    private boolean expulsado;
    private int dorsal;
    private List<TipoTarjeta> tarjetas;

    public Jugador(int id, String nombre, String apellido, int edad, Equipo equipo) {
        super(id, nombre, apellido, edad);
        this.equipo = equipo;
    }

    public Jugador(int id, String apellido, String nombre, int edad, Equipo equipo, int dorsal, int minutosJugados, int goles, int faltas) {
    super(id, apellido, nombre, edad);
    this.equipo = equipo;
    this.dorsal = dorsal;
    this.minutosJugados = minutosJugados;   // ahora sí se asigna
    this.goles = goles;
    this.faltas = faltas;
    this.tarjetas = new ArrayList<>(tarjetas);
    this.expulsado = tarjetas.contains(TipoTarjeta.ROJA);
}

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public int getMinutosJugados() {
        return minutosJugados;
    }

    public void setMinutosJugados(int minutosJugados) {
        this.minutosJugados = minutosJugados;
    }

    public int getGoles() {
        return goles;
    }

    public void setGoles(int goles) {
        this.goles = goles;
    }

    public int getFaltas() {
        return faltas;
    }

    public void setFaltas(int faltas) {
        this.faltas = faltas;
    }

    public boolean isExpulsado() {
        return expulsado;
    }

    public void setExpulsado(boolean expulsado) {
        this.expulsado = expulsado;
    }

    public List<TipoTarjeta> getTarjetas() {
        return tarjetas;
    }

    public void setTarjetas(List<TipoTarjeta> tarjetas) {
        this.tarjetas = tarjetas;
    }

    public int contarAmarillas() {
        int contador = 0;
        for (TipoTarjeta t : tarjetas) {
            if (t == TipoTarjeta.AMARILLA) {
                contador++;
            }
        }
        return contador;
    }

    public void sacarTarjeta(TipoTarjeta tipo) {
        if (this.expulsado) {
            return;
        }

        this.tarjetas.add(tipo);

        if (tipo == TipoTarjeta.ROJA || contarAmarillas() == 2) {
            if (tipo == TipoTarjeta.AMARILLA) {
                this.tarjetas.add(TipoTarjeta.ROJA);
            }
            this.expulsado = true;
        }
    }

    @Override
    public String toString() {
        return super.toString() + " Equipo: " + equipo
                + " Dorsal: " + dorsal
                + " Minutos Jugados: " + minutosJugados
                + " Goles: " + goles
                + " Faltas: " + faltas
                + " Tarjetas: " + tarjetas
                + " Expulsado: " + expulsado;
    }

}
