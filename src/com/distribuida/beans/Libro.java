package com.distribuida.beans;

public class Libro {

    private int id_libro;
    private String titulo;
    private String editorial;
    private int num_paginas;
    private String idioma;
    private Date fecha_publicacion;
    private String descripcion;
    private String tipo_pasta;
    private String ISBN;
    private int num_ejemplares;
    private String portada;
    private String presentacion;
    private Float precio;
    private String id_categoria;
    private String id_autor;

    public Libro(int id_libro, String titulo, String editorial, int num_paginas, String idioma, Date fecha_publicacion, String descripcion, String tipo_pasta, String ISBN, int num_ejemplares, String portada, String presentacion, Float precio, String id_categoria, String id_autor) {
        this.id_libro = id_libro;
        this.titulo = titulo;
        this.editorial = editorial;
        this.num_paginas = num_paginas;
        this.idioma = idioma;
        this.fecha_publicacion = fecha_publicacion;
        this.descripcion = descripcion;
        this.tipo_pasta = tipo_pasta;
        this.ISBN = ISBN;
        this.num_ejemplares = num_ejemplares;
        this.portada = portada;
        this.presentacion = presentacion;
        this.precio = precio;
        this.id_categoria = id_categoria;
        this.id_autor = id_autor;
    }

    public int getId_libro() {
        return id_libro;
    }

    public void setId_libro(int id_libro) {
        this.id_libro = id_libro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public int getNum_paginas() {
        return num_paginas;
    }

    public void setNum_paginas(int num_paginas) {
        this.num_paginas = num_paginas;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Date getFecha_publicacion() {
        return fecha_publicacion;
    }

    public void setFecha_publicacion(Date fecha_publicacion) {
        this.fecha_publicacion = fecha_publicacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipo_pasta() {
        return tipo_pasta;
    }

    public void setTipo_pasta(String tipo_pasta) {
        this.tipo_pasta = tipo_pasta;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public int getNum_ejemplares() {
        return num_ejemplares;
    }

    public void setNum_ejemplares(int num_ejemplares) {
        this.num_ejemplares = num_ejemplares;
    }

    public String getPortada() {
        return portada;
    }

    public void setPortada(String portada) {
        this.portada = portada;
    }

    public String getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }

    public Float getPrecio() {
        return precio;
    }

    public void setPrecio(Float precio) {
        this.precio = precio;
    }

    public String getId_categoria() {
        return id_categoria;
    }

    public void setId_categoria(String id_categoria) {
        this.id_categoria = id_categoria;
    }

    public String getId_autor() {
        return id_autor;
    }

    public void setId_autor(String id_autor) {
        this.id_autor = id_autor;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "Libro{" +
                "id_libro=" + id_libro +
                ", titulo='" + titulo + '\'' +
                ", editorial='" + editorial + '\'' +
                ", num_paginas=" + num_paginas +
                ", idioma='" + idioma + '\'' +
                ", fecha_publicacion=" + fecha_publicacion +
                ", descripcion='" + descripcion + '\'' +
                ", tipo_pasta='" + tipo_pasta + '\'' +
                ", ISBN='" + ISBN + '\'' +
                ", num_ejemplares=" + num_ejemplares +
                ", portada='" + portada + '\'' +
                ", presentacion='" + presentacion + '\'' +
                ", precio=" + precio +
                ", id_categoria='" + id_categoria + '\'' +
                ", id_autor='" + id_autor + '\'' +
                '}';
    }
}
