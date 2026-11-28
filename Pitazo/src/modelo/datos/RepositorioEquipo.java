/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelo.datos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import modelo.entidades.Equipo;
import java.io.*; 

/**
 *
 * @author jhosh0
 */
public class RepositorioEquipo implements Repositorio<Equipo> {
    
    private final ArrayList<Equipo> equipos = new ArrayList<>();
    private final String archivo;
    
    public RepositorioEquipo(String archivo) throws IOException {
        this.archivo = archivo;
        cargarArchivo(); // Llena el ArrayList al crear el repositorio.
    }


    @Override
    public boolean agregar(Equipo equipo) throws IOException {
        if (equipo == null || existe(equipo.getId())) {
            return false;
        }
        equipos.add(equipo);
        guardarArchivo();
        return true;
    }

    @Override
    public Equipo buscarPorId(int id) throws IOException {
        for (Equipo equipo : equipos) {
            if (equipo.getId() == id) {
                return equipo;
            }
        }
        return null;
    }

    @Override
    public List<Equipo> listar() throws IOException {
        return new ArrayList<>(equipos);
    }

    @Override
    public boolean actualizar(Equipo equipo) throws IOException {
        if (equipo == null) {
            return false;
        }
        for (int i = 0; i < equipos.size(); i++) {
            if (equipos.get(i).getId() == equipo.getId()) {
                equipos.set(i, equipo);
                guardarArchivo();
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) throws IOException {
        boolean eliminado = equipos.removeIf(equipo -> equipo.getId() == id);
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

        FileWriter fw = new FileWriter(fichero);
        PrintWriter pw = new PrintWriter(fw);

        for (Equipo e : equipos) {
            pw.println(e.getId() + ";" + e.getNombre() + ";" + e.getCiudad());
        }

        pw.close();
    }
    
    private void cargarArchivo() throws IOException {
        File fichero = new File(archivo);

        if (!fichero.exists()) {
            return; 
        }

        FileReader fr = new FileReader(fichero);
        BufferedReader br = new BufferedReader(fr);

        String linea;
        while ((linea = br.readLine()) != null) {
            String[] datos = linea.split(";", -1);

            if (datos.length == 3) { 
                try {
                    Equipo e = new Equipo(Integer.parseInt(datos[0]), datos[1], datos[2]);
                    equipos.add(e); 
                } catch (NumberFormatException ex) {
                    br.close();
                    throw new IOException("Id inválido en " + archivo + ": " + linea);
                }
            }
        }

        br.close();
    }


}
