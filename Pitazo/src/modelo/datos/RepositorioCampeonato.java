package modelo.datos;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import modelo.entidades.Campeonato;

public class RepositorioCampeonato implements Repositorio<Campeonato> {

    private final ArrayList<Campeonato> campeonatos = new ArrayList<>();
    private final String archivo;

    public RepositorioCampeonato(String archivo) throws IOException {
        this.archivo = archivo;
        cargarArchivo();
    }

    @Override
    public boolean agregar(Campeonato campeonato) throws IOException {
        if (campeonato == null || existe(campeonato.getId())) {
            return false;
        }
        campeonatos.add(campeonato);
        guardarArchivo();
        return true;
    }

    public Campeonato buscar(int id) {
        for (Campeonato c : campeonatos) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public Campeonato buscar(String nombre, int anio) {
        if (nombre == null) {
            return null;
        }
        for (Campeonato c : campeonatos) {
            if (c.mismoNombreYAnio(nombre, anio)) {
                return c;
            }
        }
        return null;
    }

    @Override
    public Campeonato buscarPorId(int id) throws IOException {
        return buscar(id);
    }

    @Override
    public List<Campeonato> listar() throws IOException {
        return new ArrayList<>(campeonatos);
    }

    @Override
    public boolean actualizar(Campeonato campeonato) throws IOException {
        if (campeonato == null) {
            return false;
        }
        for (int i = 0; i < campeonatos.size(); i++) {
            if (campeonatos.get(i).getId() == campeonato.getId()) {
                campeonatos.set(i, campeonato);
                guardarArchivo();
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) throws IOException {
        boolean eliminado = campeonatos.removeIf(c -> c.getId() == id);
        if (eliminado) {
            guardarArchivo();
        }
        return eliminado;
    }

    @Override
    public boolean existe(int id) throws IOException {
        return buscar(id) != null;
    }

    private void guardarArchivo() throws IOException {
        File fichero = new File(archivo);
        if (fichero.getParentFile() != null) {
            fichero.getParentFile().mkdirs();
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(fichero))) {
            for (Campeonato c : campeonatos) {
                StringBuilder ids = new StringBuilder();
                for (Integer idEquipo : c.getIdsEquiposInscritos()) {
                    if (ids.length() > 0) {
                        ids.append(",");
                    }
                    ids.append(idEquipo);
                }
                pw.println(c.getId() + ";" + c.getNombre() + ";" + c.getAnio() + ";" + ids);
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
                if (datos.length != 4) {
                    throw new IOException("Línea con formato inválido en " + archivo + ": " + linea);
                }
                try {
                    Campeonato c = new Campeonato(
                            Integer.parseInt(datos[0].trim()),
                            datos[1],
                            Integer.parseInt(datos[2].trim()));

                    if (!datos[3].trim().isEmpty()) {
                        for (String idEquipo : datos[3].split(",")) {
                            c.inscribirEquipo(Integer.parseInt(idEquipo.trim()));
                        }
                    }
                    campeonatos.add(c);
                } catch (NumberFormatException ex) {
                    throw new IOException("Dato numérico inválido en " + archivo + ": " + linea, ex);
                }
            }
        }
    }
}
