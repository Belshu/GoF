<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.ejemplo.domain.Producto" %>

<!DOCTYPE html>
<html>
<body>

<h1>Resultado</h1>

<%
    String error = (String) request.getAttribute("error");
    Producto producto = (Producto) request.getAttribute("producto");

    if (error != null) {
%>
        <p style="color:red;"><%= error %></p>
<%
    } else {
%>
        <p>Producto creado desde prototipo:</p>

        <ul>
            <li>Nombre: <%= producto.getNombre() %></li>
            <li>Precio: <%= producto.getPrecio() %> €</li>
            <li>Stock: <%= producto.getStock() %></li>
        </ul>
<%
    }
%>

<a href="nuevoProducto.jsp">Crear otro producto</a>

</body>
</html>