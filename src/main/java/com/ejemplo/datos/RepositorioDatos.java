package com.ejemplo.datos;

import java.util.ArrayList;
import java.util.List;

import com.ejemplo.domain.Producto;

public class RepositorioDatos {
    private List<Producto> productos;
    private static RepositorioDatos instancia; 

    private RepositorioDatos() {
    	productos = new ArrayList<>();
    	
        productos.add(new Producto(1, "Teclado", 25.99, 10));
        productos.add(new Producto(2, "Ratón", 12.50, 20));
        productos.add(new Producto(3, "Monitor", 149.99, 5));
    }
    
    public static RepositorioDatos getInstancia() {
    	if(instancia == null) {
    		instancia = new RepositorioDatos();
    	}
    	
    	return instancia;
    }

    public List<Producto> obtenerProductos() {
        return productos;
    }

    public Producto buscarProductoPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) return p;
        }
        return null;
    }
}
