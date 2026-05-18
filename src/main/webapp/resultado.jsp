<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.ejemplo.domain.pedidos.Pedido" %>
<%@ page import="com.ejemplo.domain.LineaPedido" %>
    
<!DOCTYPE html>
<html>
<head>
    <title>Resultado del pedido</title>
</head>
<body>

<h1>Resultado del pedido</h1>

<%
    String error = (String) request.getAttribute("ERROR");
    Pedido pedido = (Pedido) request.getAttribute("PEDIDO");

    if (error != null) {
%>
        <p style="color:red;"><%= error %></p>
        <a href="catalogo">Volver al catálogo</a>
<%
    } else if (pedido != null) {
%>
        <h2>Pedido confirmado</h2>

        <p><strong>Cliente:</strong> <%= pedido.getCliente().getNombre() %></p>
        <p><strong>Email:</strong> <%= pedido.getCliente().getEmail() %></p>
        <p><strong>Tipo:</strong> <%= pedido.getTipoPedido() %></p>
        <p><strong>Estado:</strong> <%= pedido.getEstado() %></p>

        <h3>Productos</h3>

        <ul>
        <%
            for (LineaPedido linea : pedido.getLineas()) {
        %>
            <li>
                <%= linea.getProducto().getNombre() %>
                - Cantidad: <%= linea.getCantidad() %>
                - Subtotal: <%= linea.getSubtotal() %> €
            </li>
        <%
            }
        %>
        </ul>

        <p><strong>Total:</strong> <%= pedido.calcularTotal() %> €</p>

        <a href="catalogo">Hacer otro pedido</a>
<%
    } else {
%>
        <p>No hay ningún pedido que mostrar.</p>
        <a href="catalogo">Volver al catálogo</a>
<%
    }
%>

</body>
</html>