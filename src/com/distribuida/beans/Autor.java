package com.distribuida.beans;

public class Autor {

    private int id_aliente;
    private String nombre;
    private String apellido;
    private String pais;
    private String direccion;
    private String telefono
    private String correo;

    public Autor(int id_aliente, String nombre, String apellido, String pais, String direccion, String telefono, String correo) {
        this.id_aliente = id_aliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.pais = pais;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }

    public int getId_aliente() {
        return id_aliente;
    }

    public void setId_aliente(int id_aliente) {
        this.id_aliente = id_aliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }


    @java.lang.Override
    public java.lang.String toString() {
        return "Autor{" +
                "id_aliente=" + id_aliente +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", pais='" + pais + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correo='" + correo + '\'' +
                '}';
    }
}
