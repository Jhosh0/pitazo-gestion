/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

/**
 *
 * @author Wilson
 */

// Guarda los datos de un partido, su fecha, estado y marcador
public class Partido {

    // Datos de identificacion y programación del encuentro
    private int id;
    private int idCampeonato;
    private int idEstadio;
    private int idEquipoLocal;
    private int idEquipoVisitante;
    private String fecha;

    // Marcador y estado actual del partido
    private int golesLocal;
    private int golesVisitante;
    private EstadoPartido estado;

    // Constructor vacío: deja el partido programado y con marcador 0-0
    public Partido() {
        this.estado = EstadoPartido.PROGRAMADO;
        this.golesLocal = 0;
        this.golesVisitante = 0;
    }

    // Constructor para registrar un partido nuevo al programarlo
    public Partido(int id, int idCampeonato, int idEstadio, int idEquipoLocal, int idEquipoVisitante, String fecha) {
        this.id = id;
        this.idCampeonato = idCampeonato;
        this.idEstadio = idEstadio;
        this.idEquipoLocal = idEquipoLocal;
        this.idEquipoVisitante = idEquipoVisitante;
        this.fecha = fecha;
        this.golesLocal = 0;
        this.golesVisitante = 0;
        this.estado = EstadoPartido.PROGRAMADO;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdCampeonato() {
        return idCampeonato;
    }

    public void setIdCampeonato(int idCampeonato) {
        this.idCampeonato = idCampeonato;
    }

    public int getIdEstadio() {
        return idEstadio;
    }

    public void setIdEstadio(int idEstadio) {
        this.idEstadio = idEstadio;
    }

    public int getIdEquipoLocal() {
        return idEquipoLocal;
    }

    public void setIdEquipoLocal(int idEquipoLocal) {
        this.idEquipoLocal = idEquipoLocal;
    }

    public int getIdEquipoVisitante() {
        return idEquipoVisitante;
    }

    public void setIdEquipoVisitante(int idEquipoVisitante) {
        this.idEquipoVisitante = idEquipoVisitante;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(int golesLocal) {
        this.golesLocal = golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }

    public void setGolesVisitante(int golesVisitante) {
        this.golesVisitante = golesVisitante;
    }

    public EstadoPartido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPartido estado) {
        this.estado = estado;
    }

    
    public String toLineaArchivo() {
        return id + ";" + idCampeonato + ";" + idEstadio + ";" + idEquipoLocal + ";"
                + idEquipoVisitante + ";" + fecha + ";" + golesLocal + ";" + golesVisitante + ";" + estado;
    }

    // Devuelve el resumen del partido
    @Override
    public String toString() {
        return "Partido #" + id + " (" + fecha + ") [" + estado + "] "
                + "Local ID:" + idEquipoLocal + " (" + golesLocal + ") vs "
                + "Visitante ID:" + idEquipoVisitante + " (" + golesVisitante + ")";
    }
}
