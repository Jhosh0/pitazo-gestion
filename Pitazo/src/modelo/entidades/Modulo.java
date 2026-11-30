package modelo.entidades;

public enum Modulo {

    ESTADIOS("Estadios"),
    EQUIPOS("Equipos"),
    JUGADORES("Jugadores"),
    CAMPEONATOS("Torneos"),
    PARTIDOS("Partidos"),
    ESTADISTICAS("Estadísticas"),
    USUARIOS("Usuarios");

    private final String nombre;

    Modulo(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
