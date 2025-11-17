package com.distribuida.principal;

import com.distribuida.beans.Cliente;

public class FacturaPrincipal {

    private static java.lang.Object System;

    public static void main(String[] args){

        Cliente cliente = new Cliente(1,"1712464799","Miguel","Jaramillo","Quito","0999399438","migueljaramilloalfa@gmail.com");

        Factura factura = new Factura();

        factura.setIdFactura(1);
        factura.setNumFactura("FAC-0001");
        factura.setFecha(new Date());
        factura.setTotalNeto(100.00);
        factura.setIva(15.00);
        factura.setTotal(115.00);

            //se inyecta dependencias
        factura.setCliente(cliente);

        System.out.println(Factura.toString());


    }
