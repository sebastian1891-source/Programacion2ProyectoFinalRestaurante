package model;

import java.io.Serializable;

public abstract class Producto implements Serializable {
    private static final long serialVersionUID = 1L;

    protected Long id;
    protected String nombre;
    protected String categoria;
    protected double precio;
    protected int stock;
    protected boolean disponible;

    public Producto(Long id, String nombre, String categoria, double precio, int stock) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("Nombre obligatorio");
        if (precio <= 0) throw new IllegalArgumentException("Precio debe ser > 0");
        if (stock < 0) throw new IllegalArgumentException("Stock >= 0");
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.disponible = stock > 0;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public boolean isDisponible() { return disponible; }

    public void descontarStock(int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad debe ser > 0");
        if (cantidad > stock) throw new IllegalArgumentException("Stock insuficiente");
        this.stock -= cantidad;
        this.disponible = stock > 0;
    }

    public void agregarStock(int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad debe ser > 0");
        this.stock += cantidad;
        this.disponible = stock > 0;
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + categoria + ") - $" + precio + " - stock=" + stock;
    }
}