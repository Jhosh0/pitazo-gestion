/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 *
 * @author jhosh0
 */
public class Validaciones {

    public static final String FORMATO_FECHA = "dd/MM/yyyy";

    private static final DateTimeFormatter FORMATEADOR =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private Validaciones() {
    }

    public static String validarObligatorio(String campo, String texto) throws ReglaNegocioException {
        if (texto == null || texto.trim().isEmpty()) {
            throw new ReglaNegocioException("El campo «" + campo + "» es obligatorio.");
        }
        return texto.trim();
    }

    public static String validarTextoSeguro(String campo, String texto) throws ReglaNegocioException {
        String limpio = validarObligatorio(campo, texto);
        if (limpio.contains(";") || limpio.contains("\n") || limpio.contains("\r")) {
            throw new ReglaNegocioException(
                    "El campo «" + campo + "» no puede contener punto y coma ni saltos de línea.");
        }
        return limpio;
    }

    public static int convertirEnteroPositivo(String campo, String texto) throws ReglaNegocioException {
        int valor = convertirEntero(campo, texto);
        if (valor <= 0) {
            throw new ReglaNegocioException("El campo «" + campo + "» debe ser mayor que cero.");
        }
        return valor;
    }

    public static int convertirEnteroNoNegativo(String campo, String texto) throws ReglaNegocioException {
        int valor = convertirEntero(campo, texto);
        if (valor < 0) {
            throw new ReglaNegocioException("El campo «" + campo + "» no puede ser negativo.");
        }
        return valor;
    }

    public static int validarRango(String campo, int valor, int min, int max) throws ReglaNegocioException {
        if (valor < min || valor > max) {
            throw new ReglaNegocioException(
                    "El campo «" + campo + "» debe estar entre " + min + " y " + max + ".");
        }
        return valor;
    }
    
    public static LocalDate convertirFecha(String campo, String texto) throws ReglaNegocioException {
        String limpio = validarObligatorio(campo, texto);
        try {
            return LocalDate.parse(limpio, FORMATEADOR);
        } catch (DateTimeParseException e) {
            throw new ReglaNegocioException(
                    "El campo «" + campo + "» debe ser una fecha válida con formato " + FORMATO_FECHA + ".", e);
        }
    }
    
    private static int convertirEntero(String campo, String texto) throws ReglaNegocioException {
        String limpio = validarObligatorio(campo, texto);
        try {
            return Integer.parseInt(limpio);
        } catch (NumberFormatException e) {
            throw new ReglaNegocioException(
                    "El campo «" + campo + "» debe ser un número entero.", e);
        }
    }
}
