/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.IOException;
import modelo.datos.RepositorioUsuario;
import modelo.entidades.Rol;
import modelo.entidades.Usuario;

/**
 *
 * @author jhosh0
 */
public class UsuarioControlador {
    private static final int CLAVE_MINIMA = 8;
    private final RepositorioUsuario repoUsuarios;

    public UsuarioControlador(RepositorioUsuario repoUsuarios) {
        this.repoUsuarios = repoUsuarios;
    }

    // valida las credenciales y devuelve el usuario, no dice qué falló
    public Usuario iniciarSesion(String usuarioTexto, String clave) throws ReglaNegocioException {
        String nombre = Validaciones.validarObligatorio("Usuario", usuarioTexto);
        if (clave == null || clave.isEmpty()) {
            throw new ReglaNegocioException("El campo «Contraseña» es obligatorio.");
        }
        Usuario usuario = repoUsuarios.buscarPorNombreUsuario(nombre);
        if (usuario == null || !Seguridad.coincide(clave, usuario.getSal(), usuario.getHash())) {
            throw new ReglaNegocioException("Usuario o contraseña incorrectos.");
        }
        return usuario;
    }

    // Crea una cuenta, la primera queda como administrador
    public Usuario registrar(String nombreCompletoTexto, String usuarioTexto,
                             String clave, String confirmacion) throws ReglaNegocioException {
        String nombreCompleto = Validaciones.validarTextoSeguro("Nombre completo", nombreCompletoTexto);
        String nombreUsuario = Validaciones.validarTextoSeguro("Usuario", usuarioTexto);
        if (nombreUsuario.contains(" ")) {
            throw new ReglaNegocioException("El usuario no puede contener espacios.");
        }
        if (clave == null || clave.length() < CLAVE_MINIMA) {
            throw new ReglaNegocioException("La contraseña debe tener al menos " + CLAVE_MINIMA + " caracteres.");
        }
        if (!clave.equals(confirmacion)) {
            throw new ReglaNegocioException("La contraseña y su confirmación no coinciden.");
        }
        if (repoUsuarios.existe(nombreUsuario)) {
            throw new ReglaNegocioException("Ya existe un usuario con ese nombre.");
        }

        Rol rol = repoUsuarios.cantidad() == 0 ? Rol.ADMINISTRADOR : Rol.USUARIO;
        String sal = Seguridad.generarSal();
        Usuario nuevo = new Usuario(nombreUsuario, nombreCompleto, rol, sal,
                Seguridad.calcularHash(clave, sal));
        try {
            repoUsuarios.agregar(nuevo);
        } catch (IOException e) {
            throw new ReglaNegocioException("No se pudo guardar la cuenta. Revise el archivo de datos.", e);
        }
        return nuevo;
    }
}
