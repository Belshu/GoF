package com.ejemplo.domain;

import com.ejemplo.domain.modelo.ProductoBase;

public class Producto implements ProductoBase{
    private int id;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() { return id; }
    @Override
    public String getNombre() { return nombre; }
    @Override
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    public void reducirStock(int cantidad) {
        this.stock -= cantidad;
    }

	@Override
	public void mostrar() {
		System.out.println(nombre + " - " + precio + " €");
	}
}