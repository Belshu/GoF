package com.ejemplo.domain.facturas;

public class FacturaPremium extends Factura {
    @Override
    public String generar() {
        return "Factura premium";
    }
}