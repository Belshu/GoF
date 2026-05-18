package com.ejemplo.domain.pedidos;

import java.util.ArrayList;
import java.util.List;

import com.ejemplo.domain.Cliente;
import com.ejemplo.domain.LineaPedido;

public abstract class Pedido {
    private Cliente cliente;
    private List<LineaPedido> lineas = new ArrayList<>();
    private String estado;

    public Pedido(Cliente cliente, List<LineaPedido> lineas) {
        this.cliente = cliente;
        this.lineas = lineas;
        this.estado = "PENDIENTE";
    }

    public Cliente getCliente() { return cliente; }
    public List<LineaPedido> getLineas() { return lineas; }
    public String getEstado() { return estado; }

    public void confirmar() {
        this.estado = "CONFIRMADO";
    }

    public double calcularTotal() {
        double total = 0;
        
        for (LineaPedido linea : lineas) {
            total += linea.getSubtotal();
        }
        
        return total;
    }
    
    public abstract String getTipoPedido();
}