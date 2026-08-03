<%-- 
    Document   : eliminarProducto
    Created on : 2 ago 2026, 19:50:31
    Author     : luis_
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Eliminar Producto</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">
    <h2 class="text-danger">Eliminar producto</h2>
    <form action="InventarioServlet" method="get" class="mt-3">
        <input type="hidden" name="accion" value="eliminar">
        <div class="mb-3">
            <label class="form-label">ID:</label>
            <input type="number" name="id" class="form-control">
        </div>
        <button type="submit" class="btn btn-danger">Eliminar</button>
        <a href="index.jsp" class="btn btn-secondary">Volver al inicio</a>
    </form>
</body>
</html>
