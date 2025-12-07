package com.distribuida.libreria_spring.service;

import com.distribuida.libreria_spring.model.Factura;
import dao.FacturaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FacturaServiceImpl implements FacturaService {

    @Autowired
    private FacturaRepository facturaRepository;

    @Override
    public List<Factura> findAll() {
        return facturaRepository.findAll();
    }

    @Override
    public Optional<Factura> findOne(int id) {
        return facturaRepository.findById(id);
    }

    @Override
    public Factura save(Factura factura) {
        return facturaRepository.save(factura);
    }

    @Override
    public Factura update(int id, Factura factura) {
        Optional<Factura> factura2 = facturaRepository.findById(id);

        if (factura2.isPresent()) {
            Factura obj = factura2.get();
            obj.setNumero(factura.getNumero());
            obj.setFecha(factura.getFecha());
            obj.setTotal(factura.getTotal());
            return facturaRepository.save(obj);
        }

        return null;
    }

    @Override
    public void delete(int id) {
        if (facturaRepository.existsById(id)) {
            facturaRepository.deleteById(id);
        }
    }
}

