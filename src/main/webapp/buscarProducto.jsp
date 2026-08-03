<%-- 
    Document   : buscarProducto
    Created on : 2 ago 2026, 21:38:50
    Author     : luis_
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Buscar Producto</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">
    <h2 class="text-info">Buscar producto</h2>
    <form action="InventarioServlet" method="get" class="mt-3">
        <input type="hidden" name="accion" value="buscar">

        <div class="mb-3">
            <label class="form-label">Buscar por:</label>
            <select name="criterio" class="form-select">
                <option value="id">ID</option>
                <option value="nombre">Nombre</option>
                <option value="localidad">Localidad</option>
            </select>
        </div>

        <div class="mb-3">
            <label class="form-label">Valor:</label>
            <input type="text" name="valor" class="form-control">
        </div>

        <button type="submit" class="btn btn-primary">Buscar</button>
        <a href="index.jsp" class="btn btn-secondary">Volver al inicio</a>
    </form>
</body>
</html>
