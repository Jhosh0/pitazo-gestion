package modelo.entidades;

import java.util.EnumSet;
import java.util.Set;

public enum Rol {

    ADMINISTRADOR("Administrador", EnumSet.allOf(Modulo.class)),
    OPERADOR("Operador", EnumSet.complementOf(EnumSet.of(Modulo.USUARIOS)));

    private final String nombre;
    private final Set<Modulo> modulos;

    Rol(String nombre, Set<Modulo> modulos) {
        this.nombre = nombre;
        this.modulos = modulos;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean puedeAcceder(Modulo modulo) {
        return modulos.contains(modulo);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
