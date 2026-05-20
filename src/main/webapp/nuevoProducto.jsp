<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<body>

<h1>Crear producto desde prototipo</h1>

<form action="crearProducto" method="post">

    <label>Tipo base:</label>
    <select name="tipo">
        <option value="teclado">Teclado</option>
        <option value="raton">Ratón</option>
        <option value="monitor">Monitor</option>
    </select>

    <br><br>

    <label>Nombre nuevo:</label>
    <input type="text" name="nombre" required>

    <br><br>

    <label>Precio:</label>
    <input type="number" step="0.01" name="precio" required>

    <br><br>

    <label>Stock:</label>
    <input type="number" name="stock" required>

    <br><br>

    <button type="submit">Crear producto</button>

</form>

</body>
</html>