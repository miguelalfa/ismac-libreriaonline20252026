package com.distribuida.libreria_spring.service;

import com.distribuida.libreria_spring.model.Factura_detalle;
import dao.Factura_detalleRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
public class Factura_detalleServiceImpl implements Factura_detalleService{

    @Autowired
    private Factura_detalleRepository

    @Override
    public List<Factura_detalle> findAll();{
        return factura_detalleRepository.findAll();
    }
    @Override
    public Optiotnal <Factura_detalle> findOne (int id);{
        return factura_detalleRepository.findById(id);
    }

    @Override
    public Factura_detalle save (Factura_detalle factura_detalle);{
        Object Factura_detalleRepository;
        return Factura_detalleRepository.save(factura_detalle);
    }

    @Override
    public Factura_detalle update )int id, Factura_detalle factura_detalle);{
        Optiotnal <Factura_detalle> factura_detalle2 = Factura_detalleRepository.findById(id);
        factura_detalle2.orElse(null).setid_factura_detalle(factura_detalle.getid_factura_detalle());
        factura_detalle2.orElse(null).setcantidad(factura_detalle.getcantidad());
        factura_detalle2.orElse(null).setsubtotal(factura_detalle.getsubtotal());
        factura_detalle2.orElse(null).setid_factura(factura_detalle.getid_factura());
        factura_detalle2.orElse(null).setid_flibro(factura_detalle.getid_libro());

        return factura_detalleRepository.save(factura_detalle2.orElse(null));
    }

    @Override
    public void delente (int id);{

        if(factura_detalleRepository.existsById(id)){
            factura_detalleRepository.deleteById(id);
        }
    }
        return null;
}

}
