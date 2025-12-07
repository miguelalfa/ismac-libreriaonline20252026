package com.distribuida.libreria_spring.service;

import dao.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class LibroServiceImpl {
    import com.distribuida.libreria_spring.model.Libro;
    import dao.LibroRepository;
    import org.springframework.beans.factory.annotation.Autowired;

    import java.util.List;
    public class LibroServiceImpl implements LibroService{

        @Autowired
        private LibroRepository

        @Override
        public List<Libro> findAll();{
            return LibroRepository.findAll();
        }
        @Override
        public Optiotnal <Libro> findOne (int id);{
            return LibroRepository.findById(id);
        }

        @Override
        public Libro save (Libro cliente);{
            Object LibroRepository;
            return libroRepository.save(libro);
        }

        @Override
        public Libro update )int id, Libro libro);{
            Optiotnal <Libro> cliente2 = libroRepository.findById(id);
            Optional<Object> libro1;
            libro1.orElse(null).setid_libro(libro.getid_libro());
            libro1.orElse(null).settitulo(libro.gettitulo());
            libro1.orElse(null).seteditorial(libro.geteditorial());
            libro1.orElse(null).setnum_paginas(libro.getnum_paginas());
            libro1.orElse(null).setedicion(libro.getedicion());
            libro1.orElse(null).setidioma(libro.getidioma());
            libro1.orElse(null).setfecha_publicacion(libro.getfecha_publicacion());
            libro1.orElse(null).setdescripcion(libro.getdescripcion());
            libro1.orElse(null).settipo_pasta(libro.gettipo_pasta());
            libro1.orElse(null).setISBN(libro.getISBN());
            libro1.orElse(null).setnum_ejemplares(libro.getnum_ejemplares());
            libro1.orElse(null).setportada(libro.getportada());
            libro1.orElse(null).setpresentacion(libro.getpresentacion());
            libro1.orElse(null).setprecio(libro.getprecio());
            libro1.orElse(null).setid_categoria(libro.getid_categoria());
            libro1.orElse(null).setid_autor(libro.getid_autor());


            return LibroRepository.save(libro1.orElse(null));
        }

        @Override
        public void delente (int id);{

            if(LibroRepository.existsById(id)){
                LibroRepository.deleteById(id);
            }
        }
        return null;
    }

}
}
