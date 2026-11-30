/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

/**
 *
 * @author jhosh0
 */
public class Usuario {
    private final String nombreUsuario;
    private final String nombreCompleto;
    private final Rol rol;
    private final String sal;
    private final String hash;

    public Usuario(String nombreUsuario, String nombreCompleto, Rol rol, String sal, String hash) {
        this.nombreUsuario = nombreUsuario;
        this.nombreCompleto = nombreCompleto;
        this.rol = rol;
        this.sal = sal;
        this.hash = hash;
    }

    public String getNombreUsuario() { return nombreUsuario; }
    public String getNombreCompleto() { return nombreCompleto; }
    public Rol getRol() { return rol; }
    public String getSal() { return sal; }
    public String getHash() { return hash; }

}
