package com.ejemplo.domain;

import java.util.ArrayList;
import java.util.List;

public class Carrito {
    private List<LineaPedido> lineas = new ArrayList<>();

    public void agregarProducto(Producto producto, int cantidad) {
        lineas.add(new LineaPedido(producto, cantidad));
    }

    public List<LineaPedido> getLineas() {
        return lineas;
    }

    public double calcularTotal() {
        double total = 0;
        for (LineaPedido linea : lineas) {
            total += linea.getSubtotal();
        }
        return total;
    }
}