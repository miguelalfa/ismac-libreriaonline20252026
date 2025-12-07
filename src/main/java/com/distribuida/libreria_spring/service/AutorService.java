package com.distribuida.libreria_spring.service;

import java.util.List;

public interface AutorService {

    public List<Autor> findAll();

    public Autor findOne (int id);

    public Autor save (Autor autor);

    public Autor update )int id, Autor autor);

    public void delente (int id);
}
