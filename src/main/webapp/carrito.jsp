<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.ejemplo.domain.Pedido, com.ejemplo.domain.LineaPedido" %>
<!DOCTYPE html>

<%
    Pedido pedido = (Pedido) request.getAttribute("PEDIDO");
%>

<html>
<body>
<form action="pedido" method="post">
    <h2>Datos del cliente</h2>

    <input type="text" name="nombre" placeholder="Nombre" required>
    <input type="email" name="email" placeholder="Email" required>

    <h2>Envío</h2>
    <input type="text" name="direccion" placeholder="Dirección de envío" required>

    <h2>Pago</h2>
    <select name="metodoPago">
        <option value="Tarjeta">Tarjeta</option>
        <option value="PayPal">PayPal</option>
        <option value="Transferencia">Transferencia</option>
    </select>

    <h2>Observaciones</h2>
    <textarea name="observaciones"></textarea>

    <button type="submit">Confirmar pedido</button>
</form>
</body>
</html>