package modelo.entidades;

import java.util.ArrayList;
import java.util.List;

public class Campeonato {

    private int id;
    private String nombre;
    private int anio;
    private final List<Integer> idsEquiposInscritos = new ArrayList<>();

    public Campeonato(int id, String nombre, int anio) {
        this.id = id;
        this.nombre = nombre;
        this.anio = anio;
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

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public List<Integer> getIdsEquiposInscritos() {
        return new ArrayList<>(idsEquiposInscritos);
    }

    public boolean estaInscrito(int idEquipo) {
        return idsEquiposInscritos.contains(idEquipo);
    }

    public boolean inscribirEquipo(int idEquipo) {
        if (estaInscrito(idEquipo)) {
            return false;
        }
        return idsEquiposInscritos.add(idEquipo);
    }

    public boolean retirarEquipo(int idEquipo) {
        return idsEquiposInscritos.remove(Integer.valueOf(idEquipo));
    }

    public int cantidadInscritos() {
        return idsEquiposInscritos.size();
    }

    public boolean mismoNombreYAnio(String otroNombre, int otroAnio) {
        return anio == otroAnio && nombre != null && nombre.equalsIgnoreCase(otroNombre.trim());
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " " + anio;
    }
}
