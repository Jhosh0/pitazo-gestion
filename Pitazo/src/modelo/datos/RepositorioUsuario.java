package modelo.datos;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import modelo.entidades.Rol;
import modelo.entidades.Usuario;

public class RepositorioUsuario implements Repositorio<Usuario> {

    private static final int CAMPOS = 6;

    private final ArrayList<Usuario> usuarios = new ArrayList<>();
    private final String archivo;

    public RepositorioUsuario(String archivo) throws IOException {
        this.archivo = archivo;
        cargarArchivo();
    }

    @Override
    public boolean agregar(Usuario usuario) throws IOException {
        if (usuario == null || existe(usuario.getId())) {
            return false;
        }
        usuarios.add(usuario);
        guardarArchivo();
        return true;
    }

    @Override
    public Usuario buscarPorId(int id) throws IOException {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    public Usuario buscarPorNombreUsuario(String nombreUsuario) {
        if (nombreUsuario == null) {
            return null;
        }
        for (Usuario u : usuarios) {
            if (u.getNombreUsuario().equalsIgnoreCase(nombreUsuario.trim())) {
                return u;
            }
        }
        return null;
    }

    public int contarAdministradores() {
        int total = 0;
        for (Usuario u : usuarios) {
            if (u.esAdministrador()) {
                total++;
            }
        }
        return total;
    }

    @Override
    public List<Usuario> listar() throws IOException {
        return new ArrayList<>(usuarios);
    }

    @Override
    public boolean actualizar(Usuario usuario) throws IOException {
        if (usuario == null) {
            return false;
        }
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getId() == usuario.getId()) {
                usuarios.set(i, usuario);
                guardarArchivo();
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) throws IOException {
        boolean eliminado = usuarios.removeIf(u -> u.getId() == id);
        if (eliminado) {
            guardarArchivo();
        }
        return eliminado;
    }

    @Override
    public boolean existe(int id) throws IOException {
        return buscarPorId(id) != null;
    }

    private void guardarArchivo() throws IOException {
        File fichero = new File(archivo);
        if (fichero.getParentFile() != null) {
            fichero.getParentFile().mkdirs();
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(fichero))) {
            for (Usuario u : usuarios) {
                pw.println(u.getId() + ";"
                        + u.getNombreUsuario() + ";"
                        + u.getNombreCompleto() + ";"
                        + u.getRol().name() + ";"
                        + u.getSal() + ";"
                        + u.getHash());
            }
        }
    }

    private void cargarArchivo() throws IOException {
        File fichero = new File(archivo);
        if (!fichero.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] datos = linea.split(";", -1);
                if (datos.length != CAMPOS) {
                    throw new IOException("Línea con formato inválido en " + archivo + ": " + linea);
                }
                try {
                    usuarios.add(new Usuario(
                            Integer.parseInt(datos[0].trim()),
                            datos[1],
                            datos[2],
                            Rol.valueOf(datos[3].trim()),
                            datos[4],
                            datos[5]));
                } catch (IllegalArgumentException ex) {
                    throw new IOException("Dato inválido en " + archivo + ": " + linea, ex);
                }
            }
        }
    }
}
