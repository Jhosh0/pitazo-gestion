/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.datos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import modelo.entidades.EstadoPartido;
import modelo.entidades.Partido;

/**
 *
 * @author Wilson
 */

// Maneja la lista de partidos y los guarda en un txt
public class RepositorioPartido implements Repositorio<Partido> {

    private final ArrayList<Partido> partidos = new ArrayList<>();
    private final String archivo;

    public RepositorioPartido(String archivo) throws IOException {
        this.archivo = archivo;
        cargarArchivo(); // lee lo que ya este guardado
    }

    private void cargarArchivo() throws IOException {
        partidos.clear();
        File file = new File(archivo);
        if (!file.exists()) {
            File carpeta = file.getParentFile();
            if (carpeta != null && !carpeta.exists()) {
                carpeta.mkdirs();
            }
            file.createNewFile(); // crea el archivo si aun no existe
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue; // ignora lineas vacias
                }
                String[] datos = linea.split(";");
                if (datos.length >= 9) {
                    Partido partido = new Partido();
                    partido.setId(Integer.parseInt(datos[0].trim()));
                    partido.setIdCampeonato(Integer.parseInt(datos[1].trim()));
                    partido.setIdEstadio(Integer.parseInt(datos[2].trim()));
                    partido.setIdEquipoLocal(Integer.parseInt(datos[3].trim()));
                    partido.setIdEquipoVisitante(Integer.parseInt(datos[4].trim()));
                    partido.setFecha(datos[5].trim());
                    partido.setGolesLocal(Integer.parseInt(datos[6].trim()));
                    partido.setGolesVisitante(Integer.parseInt(datos[7].trim()));
                    partido.setEstado(EstadoPartido.valueOf(datos[8].trim()));
                    partidos.add(partido);
                }
            }
        }
    }

    private void guardarArchivo() throws IOException {
        File file = new File(archivo);
        File carpeta = file.getParentFile();
        if (carpeta != null && !carpeta.exists()) {
            carpeta.mkdirs();
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (Partido p : partidos) {
                bw.write(p.toLineaArchivo());
                bw.newLine();
            }
        }
    }

    @Override
    public boolean existe(int id) throws IOException {
        for (Partido p : partidos) {
            if (p.getId() == id) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean agregar(Partido registro) throws IOException {
        if (registro == null || existe(registro.getId())) {
            return false; // evita ids repetidos
        }
        partidos.add(registro);
        guardarArchivo();
        return true;
    }

    @Override
    public Partido buscarPorId(int id) throws IOException {
        for (Partido p : partidos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    @Override
    public List<Partido> listar() throws IOException {
        return new ArrayList<>(partidos);
    }

    @Override
    public boolean actualizar(Partido registro) throws IOException {
        if (registro == null) {
            return false;
        }
        for (int i = 0; i < partidos.size(); i++) {
            if (partidos.get(i).getId() == registro.getId()) {
                partidos.set(i, registro);
                guardarArchivo();
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) throws IOException {
        for (int i = 0; i < partidos.size(); i++) {
            if (partidos.get(i).getId() == id) {
                partidos.remove(i);
                guardarArchivo();
                return true;
            }
        }
        return false;
    }
}