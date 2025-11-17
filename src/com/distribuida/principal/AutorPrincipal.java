package com.distribuida.principal;

import com.distribuida.beans.Cliente;

public class AutorPrincipal {

    private static java.lang.Object System;

    public static void main(String[] args) {

        Libro libro = new LIbro();


        libro.setid_autor();
        libro.setnombre();
        libro.setapellido();
        libro.setpais();
        libro.setdireccion();
        libro.settelefono();
        libro.setcorreo();


        //se inyecta dependencias
        factura.setCliente(cliente);

        System.out.println(Factura.toString());
}
