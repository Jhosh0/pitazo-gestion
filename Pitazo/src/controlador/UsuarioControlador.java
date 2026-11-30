package controlador;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import modelo.datos.RepositorioUsuario;
import modelo.entidades.Modulo;
import modelo.entidades.Rol;
import modelo.entidades.Usuario;

public class UsuarioControlador {

    private static final String MSG_ARCHIVO =
            "No se pudo guardar la información. Revise el archivo de datos.";
    private static final int MIN_USUARIO = 3;
    private static final int MAX_USUARIO = 20;
    private static final int MIN_CONTRASENA = 6;
    private static final int MAX_CONTRASENA = 30;

    private final RepositorioUsuario repoUsuarios;
    private final LoginControlador login;

    public UsuarioControlador(RepositorioUsuario repoUsuarios, LoginControlador login) {
        this.repoUsuarios = repoUsuarios;
        this.login = login;
    }

    public void registrar(String idTexto, String usuarioTexto, String nombreTexto, Rol rol,
            char[] contrasena, char[] confirmacion) throws ReglaNegocioException {
        try {
            login.exigirAcceso(Modulo.USUARIOS);
            int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
            String nombreUsuario = validarNombreUsuario(usuarioTexto);
            String nombre = Validaciones.validarTextoSeguro("Nombre", nombreTexto);
            validarRol(rol);
            validarContrasena(contrasena, confirmacion);

            if (repoUsuarios.existe(id)) {
                throw new ReglaNegocioException("Ya existe un usuario con el ID " + id + ".");
            }
            validarNombreUsuarioLibre(nombreUsuario, id);

            String sal = Seguridad.generarSal();
            String hash = Seguridad.calcularHash(contrasena, sal);
            repoUsuarios.agregar(new Usuario(id, nombreUsuario, nombre, rol, sal, hash));
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        } finally {
            limpiar(contrasena, confirmacion);
        }
    }

    public Usuario consultarPorId(String idTexto) throws ReglaNegocioException {
        login.exigirAcceso(Modulo.USUARIOS);
        int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
        return buscarObligatorio(id);
    }

    public List<Usuario> listarUsuarios() throws ReglaNegocioException {
        login.exigirAcceso(Modulo.USUARIOS);
        try {
            return repoUsuarios.listar();
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los usuarios.", e);
        }
    }

    public Rol[] listarRoles() {
        return Rol.values();
    }

    public void modificar(String idTexto, String usuarioTexto, String nombreTexto, Rol rol)
            throws ReglaNegocioException {
        login.exigirAcceso(Modulo.USUARIOS);
        int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
        String nombreUsuario = validarNombreUsuario(usuarioTexto);
        String nombre = Validaciones.validarTextoSeguro("Nombre", nombreTexto);
        validarRol(rol);

        Usuario usuario = buscarObligatorio(id);
        validarNombreUsuarioLibre(nombreUsuario, id);

        if (usuario.esAdministrador() && rol != Rol.ADMINISTRADOR) {
            if (esUsuarioActual(usuario)) {
                throw new ReglaNegocioException("No puede quitarse a sí mismo el rol de administrador.");
            }
            if (repoUsuarios.contarAdministradores() <= 1) {
                throw new ReglaNegocioException("Debe quedar al menos un administrador en el sistema.");
            }
        }

        usuario.setNombreUsuario(nombreUsuario);
        usuario.setNombreCompleto(nombre);
        usuario.setRol(rol);
        guardar(usuario);
    }

    public void cambiarContrasena(String idTexto, char[] nueva, char[] confirmacion) throws ReglaNegocioException {
        try {
            login.exigirAcceso(Modulo.USUARIOS);
            int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
            Usuario usuario = buscarObligatorio(id);
            validarContrasena(nueva, confirmacion);

            String sal = Seguridad.generarSal();
            usuario.cambiarCredenciales(sal, Seguridad.calcularHash(nueva, sal));
            guardar(usuario);
        } finally {
            limpiar(nueva, confirmacion);
        }
    }

    public void eliminar(String idTexto) throws ReglaNegocioException {
        login.exigirAcceso(Modulo.USUARIOS);
        int id = Validaciones.convertirEnteroPositivo("ID", idTexto);
        Usuario usuario = buscarObligatorio(id);

        if (esUsuarioActual(usuario)) {
            throw new ReglaNegocioException("No puede eliminar el usuario con el que inició sesión.");
        }
        if (usuario.esAdministrador() && repoUsuarios.contarAdministradores() <= 1) {
            throw new ReglaNegocioException("Debe quedar al menos un administrador en el sistema.");
        }

        try {
            repoUsuarios.eliminar(id);
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    private String validarNombreUsuario(String texto) throws ReglaNegocioException {
        String nombreUsuario = Validaciones.validarObligatorio("Usuario", texto);
        if (nombreUsuario.length() < MIN_USUARIO || nombreUsuario.length() > MAX_USUARIO) {
            throw new ReglaNegocioException("El campo «Usuario» debe tener entre "
                    + MIN_USUARIO + " y " + MAX_USUARIO + " caracteres.");
        }
        if (!nombreUsuario.matches("[A-Za-z0-9._]+")) {
            throw new ReglaNegocioException(
                    "El campo «Usuario» solo admite letras sin tilde, números, punto y guion bajo.");
        }
        return nombreUsuario;
    }

    private void validarNombreUsuarioLibre(String nombreUsuario, int idActual) throws ReglaNegocioException {
        Usuario existente = repoUsuarios.buscarPorNombreUsuario(nombreUsuario);
        if (existente != null && existente.getId() != idActual) {
            throw new ReglaNegocioException("El usuario «" + nombreUsuario + "» ya está en uso.");
        }
    }

    private void validarRol(Rol rol) throws ReglaNegocioException {
        if (rol == null) {
            throw new ReglaNegocioException("Debe seleccionar un rol.");
        }
    }

    private void validarContrasena(char[] contrasena, char[] confirmacion) throws ReglaNegocioException {
        if (contrasena == null || contrasena.length == 0) {
            throw new ReglaNegocioException("El campo «Contraseña» es obligatorio.");
        }
        if (contrasena.length < MIN_CONTRASENA || contrasena.length > MAX_CONTRASENA) {
            throw new ReglaNegocioException("La contraseña debe tener entre "
                    + MIN_CONTRASENA + " y " + MAX_CONTRASENA + " caracteres.");
        }
        boolean tieneLetra = false;
        boolean tieneNumero = false;
        for (char c : contrasena) {
            tieneLetra |= Character.isLetter(c);
            tieneNumero |= Character.isDigit(c);
        }
        if (!tieneLetra || !tieneNumero) {
            throw new ReglaNegocioException("La contraseña debe tener al menos una letra y un número.");
        }
        if (!Arrays.equals(contrasena, confirmacion)) {
            throw new ReglaNegocioException("La contraseña y su confirmación no coinciden.");
        }
    }

    private boolean esUsuarioActual(Usuario usuario) {
        Usuario actual = login.getUsuarioActual();
        return actual != null && actual.getId() == usuario.getId();
    }

    private void guardar(Usuario usuario) throws ReglaNegocioException {
        try {
            repoUsuarios.actualizar(usuario);
        } catch (IOException e) {
            throw new ReglaNegocioException(MSG_ARCHIVO, e);
        }
    }

    private Usuario buscarObligatorio(int id) throws ReglaNegocioException {
        try {
            Usuario usuario = repoUsuarios.buscarPorId(id);
            if (usuario == null) {
                throw new ReglaNegocioException("No se encontró ningún usuario con el ID " + id + ".");
            }
            return usuario;
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo leer la información de los usuarios.", e);
        }
    }

    private static void limpiar(char[]... claves) {
        for (char[] clave : claves) {
            if (clave != null) {
                Arrays.fill(clave, '\0');
            }
        }
    }
}
