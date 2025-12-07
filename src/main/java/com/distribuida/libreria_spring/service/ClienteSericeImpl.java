package com.distribuida.libreria_spring.service;

import com.distribuida.libreria_spring.model.Cliente;
import dao.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
public class ClienteServiceImpl implements ClienteService{

    @Autowired
    private ClienteRepository

    @Override
    public List<Cliente> findAll();{
        return clienteRepository.findAll();
    }
    @Override
    public Optiotnal <Cliente> findOne (int id);{
        return clienteRepository.findById(id);
    }

    @Override
    public Cliente save (Cliente cliente);{
        Object clienteRepository;
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente update )int id, Cliente cliente);{
        Optiotnal <Cliente> cliente2 = clienteRepository.findById(id);
        cliente2.orElse(null).setCedula(cliente.getCedula());
        cliente2.orElse(null).setNombre(cliente.getNombre());
        cliente2.orElse(null).setApellido(cliente.getApellido());
        cliente2.orElse(null).setDireccion(cliente.getDireccion());
        cliente2.orElse(null).setTelefono(cliente.getTelefono());
        cliente2.orElse(null).setCorreo(cliente.getCorreo());

        return clienteRepository.save(cliente2.orElse(null));
    }

    @Override
    public void delente (int id);{

        if(clienteRepository.existsById(id)){
            clienteRepository.deleteById(id);
        }
        }
        return null;
    }

}


