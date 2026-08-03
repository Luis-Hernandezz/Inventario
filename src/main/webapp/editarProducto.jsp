<%-- 
    Document   : editarProducto
    Created on : 2 ago 2026, 19:39:23
    Author     : luis_
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Editar Producto</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">
    <h2 class="text-warning">Editar producto</h2>
    <form action="InventarioServlet" method="get" class="mt-3">
        <input type="hidden" name="accion" value="actualizar">
        <div class="mb-3">
            <label class="form-label">ID:</label>
            <input type="number" name="id" class="form-control">
        </div>
        <div class="mb-3">
            <label class="form-label">Nuevo nombre:</label>
            <input type="text" name="nombre" class="form-control">
        </div>
        <div class="mb-3">
            <label class="form-label">Nueva cantidad:</label>
            <input type="number" name="cantidad" class="form-control">
        </div>
        <div class="mb-3">
            <label class="form-label">Nuevo precio:</label>
            <input type="text" name="precio" class="form-control">
        </div>
        <div class="mb-3">
            <label class="form-label">Nueva localidad:</label>
            <input type="text" name="localidad" class="form-control">
        </div>
        <button type="submit" class="btn btn-warning">Actualizar</button>
        <a href="index.jsp" class="btn btn-secondary">Volver al inicio</a>
    </form>
</body>
</html>
