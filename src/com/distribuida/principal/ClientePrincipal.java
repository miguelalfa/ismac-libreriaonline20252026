package com.distribuida.principal;

import com.distribuida.beans.Cliente;

public class ClientePrincipal {

    private static java.lang.Object System;

    public static void main(String[] args){

        Cliente cliente = new Cliente(1,"1712464799","Miguel","Jaramillo","Quito","0999399438","migueljaramilloalfa@gmail.com");

        System.out.println(cliente.toSpring());



    }
}
