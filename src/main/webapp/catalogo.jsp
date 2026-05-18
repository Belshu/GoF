<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.ejemplo.domain.Producto" %>

<html>
<body>
<h1>Catálogo</h1>

<%
    List<Producto> productos = (List<Producto>) request.getAttribute("PRODUCTOS");
    for (Producto p : productos) {
%>
    <p>
        <%= p.getNombre() %> - <%= p.getPrecio() %> €
        <form action="carrito" method="post">
            <input type="hidden" name="ID_PRODUCTO" value="<%= p.getId() %>">
            <input type="number" name="CANTIDAD" value="1">
            <button type="submit">Añadir</button>
        </form>
    </p>
<%
    }
%>

<a href="carrito.jsp">Ver carrito</a>
</body>
</html>