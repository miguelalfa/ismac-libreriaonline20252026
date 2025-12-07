package com.distribuida.libreria_spring.service;

import com.distribuida.libreria_spring.model.Factura;
import dao.FacturaRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
public class ClienteServiceImpl implements ClienteService{

    @Autowired
    private FacturaRepository

    @Override
    public List<Factura> findAll();{
        return FacturaRepository.findAll();
    }
    @Override
    public Optiotnal <Factura> findOne (int id);{
        return FacturaRepository.findById(id);
    }

    @Override
    public Factura save (Factura factura);{
        Object FacturaRepository;
        return FacturaRepository.save(factura);
    }

    @Override
    public Factura update )int id, Factura factura);{
        Optiotnal <Factura> factura1 = facturaRepository.findById(id);
        factura1.orElse(null).setNumFactura(factura.getNumFactura());
        factura1.orElse(null).setFecha(factura.getFecha());
        factura1.orElse(null).setTotalNeto(factura.getTotalNeto());
        factura1.orElse(null).setIva(factura.getIva());

        return Facturaepository.save(factura1.orElse(null));
    }

    @Override
    public void delente (int id);{

        if(FacturaRepository.existsById(id)){
            FacturaRepository.deleteById(id);
        }
    }
        return null;
}

}
