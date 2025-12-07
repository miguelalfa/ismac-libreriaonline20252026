package com.distribuida.libreria_spring.service;

import java.util.List;

public interface Categoria {

    public List<Categoria> findAll();

    public Categoria findOne (int id);

    public Categoria save (Categoria categoria);

    public Categoria update )int id, Categoria categoria);

    public void delente (int id);
}
