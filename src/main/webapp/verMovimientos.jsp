<%-- 
    Document   : verMovimientos
    Created on : 2 ago 2026, 22:17:17
    Author     : luis_
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="com.mycompany.inventariobisuteria.ConexionBD" %>
<html>
<head>
    <title>Historial de Movimientos</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">
    <h2 class="text-primary">Historial de movimientos</h2>
    <%
        try (Connection conn = ConexionBD.conectar()) {
            String sql = "SELECT m.id, p.nombre, m.tipo, m.cantidad, m.fecha " +
                         "FROM movimientos m JOIN productos p ON m.producto_id = p.id ORDER BY m.fecha DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
    %>
            <table class="table table-striped table-bordered">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Producto</th>
                        <th>Tipo</th>
                        <th>Cantidad</th>
                        <th>Fecha</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        while (rs.next()) {
                    %>
                        <tr>
                            <td><%= rs.getInt("id") %></td>
                            <td><%= rs.getString("nombre") %></td>
                            <td><%= rs.getString("tipo") %></td>
                            <td><%= rs.getInt("cantidad") %></td>
                            <td><%= rs.getTimestamp("fecha") %></td>
                        </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
    <%
        } catch (Exception e) {
            out.println("<div class='alert alert-danger'>Error: " + e.getMessage() + "</div>");
        }
    %>
    <a href="index.jsp" class="btn btn-secondary mt-3">Volver al inicio</a>
</body>
</html>
