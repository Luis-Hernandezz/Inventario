<%-- 
    Document   : movimientos
    Created on : 2 ago 2026, 22:09:24
    Author     : luis_
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="com.mycompany.inventariobisuteria.ConexionBD" %>
<html>
<head>
    <title>Registrar Movimiento</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">
    <h2 class="text-info">Registrar movimiento</h2>
    <form action="InventarioServlet" method="get" class="mt-3">
        <input type="hidden" name="accion" value="movimiento">

        <div class="mb-3">
            <label class="form-label">Producto:</label>
            <select name="producto_id" class="form-select">
                <%
                    try (Connection conn = ConexionBD.conectar()) {
                        String sql = "SELECT id, nombre FROM productos";
                        PreparedStatement ps = conn.prepareStatement(sql);
                        ResultSet rs = ps.executeQuery();
                        while (rs.next()) {
                %>
                            <option value="<%= rs.getInt("id") %>"><%= rs.getString("nombre") %></option>
                <%
                        }
                    } catch (Exception e) {
                        out.println("<option>Error cargando productos</option>");
                    }
                %>
            </select>
        </div>

        <div class="mb-3">
            <label class="form-label">Tipo:</label>
            <select name="tipo" class="form-select">
                <option value="entrada">Entrada</option>
                <option value="salida">Salida</option>
            </select>
        </div>

        <div class="mb-3">
            <label class="form-label">Cantidad:</label>
            <input type="number" name="cantidad" class="form-control">
        </div>

        <button type="submit" class="btn btn-primary">Registrar</button>
        <a href="index.jsp" class="btn btn-secondary">Volver al inicio</a>
    </form>
</body>
</html>
