<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<form action="pedido" method="post">
    <h2>Datos del cliente</h2>

    <label>Nombre:</label>
    <input type="text" name="nombre" required>

    <br>

    <label>Email:</label>
    <input type="email" name="email" required>

    <br>

    <label>Tipo de pedido:</label>
    <select name="TIPO_PEDIDO">
        <option value="normal">Normal</option>
        <option value="premium">Premium</option>
    </select>
    
    <br><br>

	<label>Método de pago:</label>
    <select name="METODO_PAGO">
    	<option value="tarjeta">Tarjeta</option>
    	<option value="paypal">Paypal</option>
    	<option value="transferencia">Transferencia bancaria</option>
    </select>

    <br><br>

    <button type="submit">Confirmar pedido</button>
</form>