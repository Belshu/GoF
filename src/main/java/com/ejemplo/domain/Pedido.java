package com.ejemplo.domain;

import java.util.List;

public class Pedido {

    private Cliente cliente;
    private List<LineaPedido> lineas;
    private String direccionEnvio;
    private String metodoPago;
    private String observaciones;
    private String estado;

    public Pedido(Cliente cliente, List<LineaPedido> lineas,
                  String direccionEnvio, String metodoPago,
                  String observaciones, String estado) {
        this.cliente = cliente;
        this.lineas = lineas;
        this.direccionEnvio = direccionEnvio;
        this.metodoPago = metodoPago;
        this.observaciones = observaciones;
        this.estado = estado;
    }

    public Cliente getCliente() { return cliente; }
    public List<LineaPedido> getLineas() { return lineas; }
    public String getDireccionEnvio() { return direccionEnvio; }
    public String getMetodoPago() { return metodoPago; }
    public String getObservaciones() { return observaciones; }
    public String getEstado() { return estado; }

    public double calcularTotal() {
        double total = 0;
        for (LineaPedido linea : lineas) {
            total += linea.getSubtotal();
        }
        return total;
    }
}
