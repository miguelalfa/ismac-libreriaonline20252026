package com.distribuida.beans;

public class FacturaDetalle {

    private int id_factura_detalle;
    private int cantidad;
    private Float subtotal;
    private int id_factura;
    private int id_libro;

    private Id_Factura id_factura;
    private Id_Libro id_libro;

    public FacturaDetalle(int id_factura_detalle, int cantidad, Float subtotal, int id_factura, int id_libro, Id_Factura id_factura1, Id_Libro id_libro1) {
        this.id_factura_detalle = id_factura_detalle;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        this.id_factura = id_factura;
        this.id_libro = id_libro;
        this.id_factura = id_factura1;
        this.id_libro = id_libro1;
    }

    public int getId_factura_detalle() {
        return id_factura_detalle;
    }

    public void setId_factura_detalle(int id_factura_detalle) {
        this.id_factura_detalle = id_factura_detalle;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Float getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Float subtotal) {
        this.subtotal = subtotal;
    }

    public int getId_factura() {
        return id_factura;
    }

    public void setId_factura(Id_Factura id_factura) {
        this.id_factura = id_factura;
    }

    public void setId_factura(int id_factura) {
        this.id_factura = id_factura;
    }

    public int getId_libro() {
        return id_libro;
    }

    public void setId_libro(Id_Libro id_libro) {
        this.id_libro = id_libro;
    }

    public void setId_libro(int id_libro) {
        this.id_libro = id_libro;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "FacturaDetalle{" +
                "id_factura_detalle=" + id_factura_detalle +
                ", cantidad=" + cantidad +
                ", subtotal=" + subtotal +
                ", id_factura=" + id_factura +
                ", id_libro=" + id_libro +
                ", id_factura=" + id_factura +
                ", id_libro=" + id_libro +
                '}';
    }
}
