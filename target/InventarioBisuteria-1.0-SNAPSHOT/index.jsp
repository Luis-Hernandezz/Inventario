<%-- 
    Document   : index
    Created on : 2 ago 2026, 16:05:19
    Author     : luis_
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Inventario Bisutería</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">
    <h1 class="text-primary">¡Bienvenido al sistema de inventario!</h1>
    <div class="list-group mt-3">
        <a href="nuevoProducto.jsp" class="list-group-item list-group-item-action">Agregar producto</a>
        <a href="editarProducto.jsp" class="list-group-item list-group-item-action">Editar producto</a>
        <a href="eliminarProducto.jsp" class="list-group-item list-group-item-action">Eliminar producto</a>
        <a href="InventarioServlet" class="list-group-item list-group-item-action">Ver productos</a>
        <p><a href="buscarProducto.jsp" class="list-group-item list-group-item-action">Buscar producto</a></p>
        <p><a href="movimientos.jsp" class="list-group-item list-group-item-action">Registrar movimiento</a></p>
        <p><a href="verMovimientos.jsp" class="list-group-item list-group-item-action">Ver historial de movimientos</a></p>
    </div>
</body>
</html>