package modelo.entidades;

public class Usuario {

    private final int id;
    private String nombreUsuario;
    private String nombreCompleto;
    private Rol rol;
    private String sal;
    private String hash;

    public Usuario(int id, String nombreUsuario, String nombreCompleto, Rol rol, String sal, String hash) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor a 0");
        }
        this.id = id;
        this.nombreUsuario = nombreUsuario;
        this.nombreCompleto = nombreCompleto;
        this.rol = rol;
        this.sal = sal;
        this.hash = hash;
    }

    public int getId() {
        return id;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public String getSal() {
        return sal;
    }

    public String getHash() {
        return hash;
    }

    public void cambiarCredenciales(String sal, String hash) {
        this.sal = sal;
        this.hash = hash;
    }

    public boolean esAdministrador() {
        return rol == Rol.ADMINISTRADOR;
    }

    public boolean puedeAcceder(Modulo modulo) {
        return rol != null && rol.puedeAcceder(modulo);
    }

    @Override
    public String toString() {
        return nombreUsuario;
    }
}
