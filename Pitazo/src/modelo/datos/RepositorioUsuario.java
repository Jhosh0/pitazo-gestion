/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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

/**
 *
 * @author jhosh0
 */
public class RepositorioUsuario {
    private final ArrayList<Usuario> usuarios = new ArrayList<>();
    private final String archivo;

    public RepositorioUsuario(String archivo) throws IOException {
        this.archivo = archivo;
        cargarArchivo();
    }

    public boolean agregar(Usuario usuario) throws IOException {
        if (usuario == null || existe(usuario.getNombreUsuario())) {
            return false;
        }
        usuarios.add(usuario);
        guardarArchivo();
        return true;
    }

    public Usuario buscarPorNombreUsuario(String nombreUsuario) {
        for (Usuario u : usuarios) {
            if (u.getNombreUsuario().equalsIgnoreCase(nombreUsuario)) {
                return u;
            }
        }
        return null;
    }

    public boolean existe(String nombreUsuario) {
        return buscarPorNombreUsuario(nombreUsuario) != null;
    }

    public int cantidad() {
        return usuarios.size();
    }

    public List<Usuario> listar() {
        return new ArrayList<>(usuarios);
    }

    private void guardarArchivo() throws IOException {
        File fichero = new File(archivo);
        if (fichero.getParentFile() != null) {
            fichero.getParentFile().mkdirs();
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(fichero))) {
            for (Usuario u : usuarios) {
                pw.println(u.getNombreUsuario() + ";" + u.getNombreCompleto() + ";"
                        + u.getRol().name() + ";" + u.getSal() + ";" + u.getHash());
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
                String[] d = linea.split(";", -1);
                if (d.length == 5) {
                    try {
                        usuarios.add(new Usuario(d[0], d[1], Rol.valueOf(d[2]), d[3], d[4]));
                    } catch (IllegalArgumentException ex) {
                        throw new IOException("Rol inválido en " + archivo + ": " + linea);
                    }
                }
            }
        }
    }
}
