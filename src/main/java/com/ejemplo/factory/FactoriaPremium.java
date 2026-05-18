package com.ejemplo.factory;

import com.ejemplo.domain.facturas.Factura;
import com.ejemplo.domain.facturas.FacturaPremium;
import com.ejemplo.domain.notificaciones.Notificacion;
import com.ejemplo.domain.notificaciones.NotificacionSMS;
import com.ejemplo.domain.pedidos.Pedido;
import com.ejemplo.domain.pedidos.PedidoPremium;

public class FactoriaPremium implements IFactoria{

    @Override
    public Pedido crearPedido() {
        return new PedidoPremium();
    }

    @Override
    public Factura crearFactura() {
        return new FacturaPremium();
    }

    @Override
    public Notificacion crearNotificacion() {
        return new NotificacionSMS();
    }
}
