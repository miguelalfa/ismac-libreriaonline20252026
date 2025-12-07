package com.distribuida.libreria_spring.service;

import com.distribuida.libreria_spring.model.Categoria;
import dao.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
public class CategoriaServiceImpl implements CategoriaService{

    @Autowired
    private CategoriaRepository

    @Override
    public List<Categoria> findAll();{
        return categoriaRepository.findAll();
    }
    @Override
    public Optiotnal <Categoria> findOne (int id);{
        return categoriaRepository.findById(id);
    }

    @Override
    public Categoria save (Categoria categoria);{
        Object categoriaRepository;
        return categoriaRepository.save(categoria);
    }

    @Override
    public Categoria update )int id, Categoria categoria);{
        Optiotnal <Categoria> categoria2 = categoriaRepository.findById(id);
        categoria2.orElse(null).setid_categoria(categoria.getid_categoria());
        categoria2.orElse(null).setcategoria(categoria.getcategoria());
        categoria2.orElse(null).setdescripcion(categoria.getdescripcion());


        return categoriaRepository.save(categoria2.orElse(null));
    }

    @Override
    public void delente (int id);{

        if(categoriaRepository.existsById(id)){
            categoriaRepository.deleteById(id);
        }
    }
        return null;
}

}
