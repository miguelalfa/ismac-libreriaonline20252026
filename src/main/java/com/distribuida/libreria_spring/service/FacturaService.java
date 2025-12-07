package com.distribuida.libreria_spring.service;

import java.util.List;

public interface FacturaService {

    public List<Factura> findAll();

    public Factura findOne (int id);

    public Factura save (Factura factura);

    public Factura update )int id, Factura factura);

    public void delente (int id);

}
