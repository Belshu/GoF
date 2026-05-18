package com.ejemplo.builders;

import java.util.List;

import com.ejemplo.domain.Cliente;
import com.ejemplo.domain.LineaPedido;
import com.ejemplo.domain.Pedido;

public class PedidoBuilder {

    private Cliente cliente;
    private List<LineaPedido> lineas;
    private String direccionEnvio;
    private String metodoPago;
    private String observaciones;
    private String estado = "PENDIENTE";

    public PedidoBuilder conCliente(Cliente cliente) {
        this.cliente = cliente;
        return this;
    }

    public PedidoBuilder conLineas(List<LineaPedido> lineas) {
        this.lineas = lineas;
        return this;
    }

    public PedidoBuilder conDireccionEnvio(String direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
        return this;
    }

    public PedidoBuilder conMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
        return this;
    }

    public PedidoBuilder conObservaciones(String observaciones) {
        this.observaciones = observaciones;
        return this;
    }

    public PedidoBuilder conEstado(String estado) {
        this.estado = estado;
        return this;
    }

    public Pedido construir() {
        return new Pedido(cliente, lineas, direccionEnvio, metodoPago, observaciones, estado);
    }
}