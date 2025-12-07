package com.distribuida.libreria_spring.service;

import com.distribuida.libreria_spring.model.Factura_detalle;
import dao.Factura_detalleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Factura_detalleServiceImpl implements Factura_detalleService {

    @Autowired
    private Factura_detalleRepository factura_detalleRepository;

    @Override
    public List<Factura_detalle> findAll() {
        return factura_detalleRepository.findAll();
    }

    @Override
    public Optional<Factura_detalle> findOne(int id) {
        return factura_detalleRepository.findById(id);
    }

    @Override
    public Factura_detalle save(Factura_detalle detalle) {
        return factura_detalleRepository.save(detalle);
    }

    @Override
    public Factura_detalle update(int id, Factura_detalle detalle) {
        Optional<Factura_detalle> obj2 = factura_detalleRepository.findById(id);

        if (obj2.isPresent()) {
            Factura_detalle obj = obj2.get();
            obj.setCantidad(detalle.getCantidad());
            obj.setPrecioUnitario(detalle.getPrecioUnitario());
            obj.setSubtotal(detalle.getSubtotal());
            obj.setFactura(detalle.getFactura());
            obj.setProducto(detalle.getProducto());
            return factura_detalleRepository.save(obj);
        }

        return null;
    }

    @Override
    public void delete(int id) {
        if (factura_detalleRepository.existsById(id)) {
            factura_detalleRepository.deleteById(id);
        }
    }
}

