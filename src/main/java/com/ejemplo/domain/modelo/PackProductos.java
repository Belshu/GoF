package com.ejemplo.domain.modelo;

import java.util.ArrayList;
import java.util.List;

public class PackProductos implements ProductoBase{
	private String nombre;
	private List<ProductoBase> productos = new ArrayList<>();

    public PackProductos(String nombre) {
        this.nombre = nombre;
    }

    public void agregarProducto(ProductoBase producto) {
        productos.add(producto);
    }

    public void eliminarProducto(ProductoBase producto) {
        productos.remove(producto);
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double getPrecio() {
        double total = 0;

        for (ProductoBase producto : productos) {
            total += producto.getPrecio();
        }

        return total;
    }

    @Override
    public void mostrar() {
        System.out.println("PACK: " + nombre);
        
        for (ProductoBase producto : productos) {
            producto.mostrar();
        }

        System.out.println("TOTAL PACK: " + getPrecio() + " €");
    }

}
