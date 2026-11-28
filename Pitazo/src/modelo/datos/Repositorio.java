/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelo.datos;

import java.io.IOException;
import java.util.List;

/**
 *
 * @author jhosh0
 */
public interface Repositorio<T> {

    boolean agregar(T registro) throws IOException;

    T buscarPorId(int id) throws IOException;

    List<T> listar() throws IOException;

    boolean actualizar(T registro) throws IOException;

    boolean eliminar(int id) throws IOException;

    boolean existe(int id) throws IOException;

}
