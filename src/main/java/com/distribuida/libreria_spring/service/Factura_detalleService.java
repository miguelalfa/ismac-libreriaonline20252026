package com.distribuida.libreria_spring.service;

import java.util.List;

public interface Factura_detalleService {

    public List<Factura_detalle> findAll();

    public Factura_detalle findOne (int id);

    public Factura_detalle save (Factura_detalle cliente);

    public Factura_detalle update )int id, Factura_detalle factura_detalle);

    public void delente (int id);
}
