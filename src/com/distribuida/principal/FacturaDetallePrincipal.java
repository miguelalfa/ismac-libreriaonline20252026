package com.distribuida.principal;

import com.distribuida.beans.Cliente;
import com.distribuida.beans.FacturaDetalle;

public class FacturaDetallePrincipal {

    Public class FacturaPrincipal {

        private static java.lang.Object System;

        public static void main(String[] args){

            Cliente cliente = new Cliente(1,"1712464799","Miguel","Jaramillo","Quito","0999399438","migueljaramilloalfa@gmail.com");

            Factura factura = new Factura();

            FacturaDetalle.setid_factura_detalle(1);
            FacturaDetalle.setcantidad("FAC-0001");
            FacturaDetalle.setsubtotal(new Date());
            FacturaDetalle.setlid_factura(100.00);
            FacturaDetalle.setid_libro(15.00);


            //se inyecta dependencias
            FacturaDetalle.setCliente(cliente);

            System.out.println(FacturaDEtalle.toString());



        }
