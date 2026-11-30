package controlador;

import java.io.IOException;
import java.util.Arrays;
import modelo.datos.RepositorioUsuario;
import modelo.entidades.Modulo;
import modelo.entidades.Rol;
import modelo.entidades.Usuario;

public class LoginControlador {

    public static final int MAX_INTENTOS = 3;
    public static final String USUARIO_INICIAL = "admin";
    public static final String CONTRASENA_INICIAL = "Admin123";

    private final RepositorioUsuario repoUsuarios;
    private Usuario usuarioActual;
    private int intentosFallidos;

    public LoginControlador(RepositorioUsuario repoUsuarios) {
        this.repoUsuarios = repoUsuarios;
    }

    public boolean crearAdministradorInicial() throws ReglaNegocioException {
        try {
            if (!repoUsuarios.listar().isEmpty()) {
                return false;
            }
            String sal = Seguridad.generarSal();
            String hash = Seguridad.calcularHash(CONTRASENA_INICIAL.toCharArray(), sal);
            repoUsuarios.agregar(new Usuario(1, USUARIO_INICIAL, "Administrador", Rol.ADMINISTRADOR, sal, hash));
            return true;
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo crear el usuario administrador inicial.", e);
        }
    }

    public Usuario iniciarSesion(String usuarioTexto, char[] contrasena) throws ReglaNegocioException {
        try {
            if (estaBloqueado()) {
                throw new ReglaNegocioException("Superó los " + MAX_INTENTOS + " intentos permitidos.");
            }
            String nombreUsuario = Validaciones.validarObligatorio("Usuario", usuarioTexto);
            if (contrasena == null || contrasena.length == 0) {
                throw new ReglaNegocioException("El campo «Contraseña» es obligatorio.");
            }

            Usuario usuario = repoUsuarios.buscarPorNombreUsuario(nombreUsuario);
            if (usuario == null || !Seguridad.verificar(contrasena, usuario.getSal(), usuario.getHash())) {
                intentosFallidos++;
                if (estaBloqueado()) {
                    throw new ReglaNegocioException("Usuario o contraseña incorrectos. Superó los "
                            + MAX_INTENTOS + " intentos permitidos y el programa se cerrará.");
                }
                throw new ReglaNegocioException("Usuario o contraseña incorrectos. Le quedan "
                        + intentosRestantes() + " intento(s).");
            }

            intentosFallidos = 0;
            usuarioActual = usuario;
            return usuario;
        } finally {
            if (contrasena != null) {
                Arrays.fill(contrasena, '\0');
            }
        }
    }

    public void cerrarSesion() {
        usuarioActual = null;
        intentosFallidos = 0;
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public boolean haySesion() {
        return usuarioActual != null;
    }

    public boolean estaBloqueado() {
        return intentosFallidos >= MAX_INTENTOS;
    }

    public int intentosRestantes() {
        return Math.max(0, MAX_INTENTOS - intentosFallidos);
    }

    public boolean tieneAcceso(Modulo modulo) {
        return haySesion() && usuarioActual.puedeAcceder(modulo);
    }

    public void exigirAcceso(Modulo modulo) throws ReglaNegocioException {
        if (!haySesion()) {
            throw new ReglaNegocioException("Debe iniciar sesión.");
        }
        if (!usuarioActual.puedeAcceder(modulo)) {
            throw new ReglaNegocioException("Su rol (" + usuarioActual.getRol().getNombre()
                    + ") no tiene permiso para el módulo de " + modulo.getNombre() + ".");
        }
    }
}
