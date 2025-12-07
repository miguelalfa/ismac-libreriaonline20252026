package com.distribuida.libreria_spring.service;

import com.distribuida.libreria_spring.model.Autor
import dao.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
public class AutorServiceImpl implements AutorService{

    @Autowired
    private AutorRepository

    @Override
    public List<Autor> findAll();{
        return AutorRepository.findAll();
    }
    @Override
    public Optiotnal <Autor> findOne (int id);{
        return AutorRepository.findById(id);
    }

    @Override
    public Autor save (Autor autor);{
        Object autorRepository;
        return AutorRepository.save(autor);
    }

    @Override
    public Autor update )int id, Autor autor);{
        Optiotnal <Autor> autor1 = AutorRepository.findById(id);
        autor1.orElse(null).setid_autor(autor.getid_autor());
        autor1.orElse(null).setnombre(autor.getnombre());
        autor1.orElse(null).setapellido(autor.getapellido());
        autor1.orElse(null).setpais(autor.getpais());
        autor1.orElse(null).setdireccion(autor.getdireccion());
        autor1.orElse(null).settelefono(autor.gettelefono());
        autor1.orElse(null).setcorreo(autor.getcorreo());

        return autorRepository.save(autor1.orElse(null));
    }

    @Override
    public void delente (int id);{

        if(autorRepository.existsById(id)){
            autorRepository.deleteById(id);
        }
    }
        return null;
}

}