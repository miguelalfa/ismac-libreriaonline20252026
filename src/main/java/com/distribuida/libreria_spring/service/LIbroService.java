package com.distribuida.libreria_spring.service;

public interface LIbroService {

    public List<Libro> findAll();

    public Libro findOne (int id);

    public Libro save (Libro libro);

    public Libro update )int id, Libro libro);

    public void delente (int id);
}
