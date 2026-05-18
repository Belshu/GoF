<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ page import="com.ejemplo.domain.pedidos.*, com.ejemplo.domain.notificaciones.*, com.ejemplo.domain.facturas.*" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
    Pedido pedido = (Pedido) request.getAttribute("PEDIDO");
    Factura factura = (Factura) request.getAttribute("FACTURA");
    Notificacion notificacion = (Notificacion) request.getAttribute("NOTIFICACION");
%>

<h1>Resultado</h1>

<p>Tipo de pedido: <%= pedido.getTipo() %></p>
<p>Factura: <%= factura.generar() %></p>
<p>Notificación: <%= notificacion.enviar() %></p>

<a href="catalogo">Volver al catálogo</a>
</body>
</html>