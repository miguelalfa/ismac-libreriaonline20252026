package com.distribuida.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ClienteTestUnitaria {

    private Cliente cliente;
    private cliente Cliente;

    @BeforeEach
    public void setup(){
        Cliente = new cliente (1,"1712464799", "Miguel", "Jaramillo", "Ponciano", "migueljaramilloalfa@gmail.com");;
    }

    void assertAll( "Validacion del cliente - Constructor",
            () -> assertEquals(1, cliente.getIdCliente()),
            () -> assertEquals("1712464799", cliente.getIdCedula()),
            () -> assertEquals("Miguel", cliente.getNombre()),
            () -> assertEquals("Jaramillo", cliente.getApellido()),
            () -> assertEquals("Ponciano", cliente.getDireccion()),
            () -> assertEquals("migueljaramilloalfa@gmail.com", cliente.getCorreo())
            );

    @Test
    public void TextClienteSetters(){

        Cliente.setIdCliente (1);
        Cliente.setCedula ("1712464799");
        Cliente.setNombre ("Miguel");
        Cliente.setApellido ("Jaramillo");
        Cliente.setDireccion ("Ponciano");
        Cliente.setCorreo ("migueljaramilloalfa@gmail.com");

        assertAll("Validar dats del cliente - Setters")

        assertAll("Validar dats del cliente - Setters")

    }

    @Test
    public void TestClienteToString(){

        StringStr = cliente.toString();
        assertAll("Validar dats del cliente - toString")

                () -> assertTrue(str.contains("1"),
                () -> assertTrue(str.contains("1712464799"),
                () -> assertTrue(str.contains("Miguel"),
                () -> assertTrue(str.contains("Jaramillo"),
                () -> assertTrue(str.contains("Ponciano"),
                () -> assertTrue(str.contains("migueljaramilloalfa@gmail.com")

    }

}

public class Autor {

    private int idAutor;
    private String nombre;
    private String apellido;
    private String pais;
    private String direccion;
    private String telefono;
    private String correo;

    public Autor(int idAutor, String nombre, String apellido, String pais, String direccion, String telefono, String correo) {
        this.idAutor = idAutor;
        this.nombre = nombre;
        this.apellido = apellido;
        this.pais = pais;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }

    public Autor() {}

    public int getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(int idAutor) {
        this.idAutor = idAutor;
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

    @Override
    public String toString() {
        return "Autor{" +
                "idAutor=" + idAutor +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", pais='" + pais + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correo='" + correo + '\'' +
                '}';
    }
}

public class Categoria {

    private int idCategoria;
    private String categoria;
    private String descripcion;

    public Categoria(int idCategoria, String categoria, String descripcion) {
        this.idCategoria = idCategoria;
        this.categoria = categoria;
        this.descripcion = descripcion;
    }

    public Categoria() {}

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Categoria{" +
                "idCategoria=" + idCategoria +
                ", categoria='" + categoria + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}

