<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ page import="com.ejemplo.domain.Pedido, com.ejemplo.domain.LineaPedido" %>
<!DOCTYPE html>

<%
    Pedido pedido = (Pedido) request.getAttribute("PEDIDO");
%>

<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Pedido confirmado</h1>

<h2>Cliente</h2>

<p>
    <strong>Nombre:</strong>
    <%= pedido.getCliente().getNombre() %>
</p>

<p>
    <strong>Email:</strong>
    <%= pedido.getCliente().getEmail() %>
</p>

<h2>Envío</h2>

<p>
    <strong>Dirección:</strong>
    <%= pedido.getDireccionEnvio() %>
</p>

<h2>Pago</h2>

<p>
    <strong>Método de pago:</strong>
    <%= pedido.getMetodoPago() %>
</p>

<h2>Observaciones</h2>

<p>
    <%= pedido.getObservaciones() %>
</p>

<h2>Productos</h2>

<ul>
<%
    for (LineaPedido linea : pedido.getLineas()) {
%>
    <li>
        <%= linea.getProducto().getNombre() %>
        -
        Cantidad: <%= linea.getCantidad() %>
        -
        Subtotal: <%= linea.getSubtotal() %> €
    </li>
<%
    }
%>
</ul>

<h2>Total</h2>

<p>
    <strong><%= pedido.calcularTotal() %> €</strong>
</p>

<h2>Estado</h2>

<p>
    <%= pedido.getEstado() %>
</p>

<a href="catalogo">Volver al catálogo</a>
</body>
</html>