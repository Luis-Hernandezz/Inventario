/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package com.mycompany.inventariobisuteria;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author luis_
 */

@WebServlet("/InventarioServlet")
public class InventarioServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try (Connection conn = ConexionBD.conectar()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='es'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Control de Inventario</title>");
            out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css'>");
            out.println("</head>");
            out.println("<body class='container mt-4'>");

            out.println("<h2 class='text-primary mb-4'>Control de Inventario en GlassFish</h2>");

            if (conn != null) {
                String accion = request.getParameter("accion");

                // CREAR
                if ("crear".equals(accion)) {
                    String sql = "INSERT INTO productos (nombre, cantidad, precio, localidad) VALUES (?, ?, ?, ?)";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, request.getParameter("nombre"));
                    ps.setInt(2, Integer.parseInt(request.getParameter("cantidad")));
                    ps.setBigDecimal(3, new java.math.BigDecimal(request.getParameter("precio")));
                    ps.setString(4, request.getParameter("localidad"));
                    ps.executeUpdate();
                    out.println("<div class='alert alert-success'>Producto insertado correctamente ✔</div>");
                    out.println("<a href='index.jsp' class='btn btn-secondary mt-3'>Volver al inicio</a>");
                }

                // ACTUALIZAR
                else if ("actualizar".equals(accion)) {
                    String sql = "UPDATE productos SET nombre=?, cantidad=?, precio=?, localidad=? WHERE id=?";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, request.getParameter("nombre"));
                    ps.setInt(2, Integer.parseInt(request.getParameter("cantidad")));
                    ps.setBigDecimal(3, new java.math.BigDecimal(request.getParameter("precio")));
                    ps.setString(4, request.getParameter("localidad"));
                    ps.setInt(5, Integer.parseInt(request.getParameter("id")));
                    int filas = ps.executeUpdate();
                    out.println("<div class='alert alert-warning'>" + filas + " producto(s) actualizado(s) ✔</div>");
                    out.println("<a href='index.jsp' class='btn btn-secondary mt-3'>Volver al inicio</a>");
                }

                // ELIMINAR
                else if ("eliminar".equals(accion)) {
                    String sql = "DELETE FROM productos WHERE id=?";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setInt(1, Integer.parseInt(request.getParameter("id")));
                    int filas = ps.executeUpdate();
                    out.println("<div class='alert alert-danger'>" + filas + " producto(s) eliminado(s) ✔</div>");
                    out.println("<a href='index.jsp' class='btn btn-secondary mt-3'>Volver al inicio</a>");
                }

                // MOVIMIENTO
                else if ("movimiento".equals(accion)) {
                    int productoId = Integer.parseInt(request.getParameter("producto_id"));
                    String tipo = request.getParameter("tipo");
                    int cantidad = Integer.parseInt(request.getParameter("cantidad"));

                    // Insertar en movimientos
                    String sqlMov = "INSERT INTO movimientos (producto_id, tipo, cantidad) VALUES (?, ?, ?)";
                    PreparedStatement psMov = conn.prepareStatement(sqlMov);
                    psMov.setInt(1, productoId);
                    psMov.setString(2, tipo);
                    psMov.setInt(3, cantidad);
                    psMov.executeUpdate();

                    // Actualizar stock
                    String sqlUpdate;
                    if ("entrada".equals(tipo)) {
                        sqlUpdate = "UPDATE productos SET cantidad = cantidad + ? WHERE id = ?";
                    } else {
                        sqlUpdate = "UPDATE productos SET cantidad = cantidad - ? WHERE id = ?";
                    }
                    PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate);
                    psUpdate.setInt(1, cantidad);
                    psUpdate.setInt(2, productoId);
                    psUpdate.executeUpdate();

                    out.println("<div class='alert alert-info'>Movimiento registrado correctamente ✔</div>");
                    out.println("<a href='index.jsp' class='btn btn-secondary mt-3'>Volver al inicio</a>");
                }

                // BUSCAR
                else if ("buscar".equals(accion)) {
                    String criterio = request.getParameter("criterio");
                    String valor = request.getParameter("valor");

                    String sql;
                    if ("id".equals(criterio)) {
                        sql = "SELECT * FROM productos WHERE id = ?";
                    } else if ("nombre".equals(criterio)) {
                        sql = "SELECT * FROM productos WHERE nombre LIKE ?";
                        valor = "%" + valor + "%";
                    } else {
                        sql = "SELECT * FROM productos WHERE localidad LIKE ?";
                        valor = "%" + valor + "%";
                    }

                    PreparedStatement ps = conn.prepareStatement(sql);
                    if ("id".equals(criterio)) {
                        ps.setInt(1, Integer.parseInt(valor));
                    } else {
                        ps.setString(1, valor);
                    }

                    ResultSet rs = ps.executeQuery();

                    out.println("<h3 class='text-primary mt-4'>Resultados de búsqueda</h3>");
                    out.println("<table class='table table-striped table-bordered'>");
                    out.println("<thead class='table-dark'><tr><th>ID</th><th>Nombre</th><th>Cantidad</th><th>Precio</th><th>Localidad</th></tr></thead>");
                    out.println("<tbody>");
                    while (rs.next()) {
                        out.println("<tr>");
                        out.println("<td>" + rs.getInt("id") + "</td>");
                        out.println("<td>" + rs.getString("nombre") + "</td>");
                        out.println("<td>" + rs.getInt("cantidad") + "</td>");
                        out.println("<td>$" + rs.getBigDecimal("precio") + "</td>");
                        out.println("<td>" + rs.getString("localidad") + "</td>");
                        out.println("</tr>");
                    }
                    out.println("</tbody></table>");
                    out.println("<a href='index.jsp' class='btn btn-secondary mt-3'>Volver al inicio</a>");
                }

                // LISTA DE PRODUCTOS
                else {
                    String sql = "SELECT * FROM productos";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    out.println("<h3 class='text-primary mt-4'>Lista de productos</h3>");
                    out.println("<table class='table table-striped table-bordered'>");
                    out.println("<thead class='table-dark'><tr><th>ID</th><th>Nombre</th><th>Cantidad</th><th>Precio</th><th>Localidad</th></tr></thead>");
                    out.println("<tbody>");
                    while (rs.next()) {
                        out.println("<tr>");
                        out.println("<td>" + rs.getInt("id") + "</td>");
                        out.println("<td>" + rs.getString("nombre") + "</td>");
                        out.println("<td>" + rs.getInt("cantidad") + "</td>");
                        out.println("<td>$" + rs.getBigDecimal("precio") + "</td>");
                        out.println("<td>" + rs.getString("localidad") + "</td>");
                        out.println("</tr>");
                    }
                    out.println("</tbody></table>");
                    out.println("<a href='index.jsp' class='btn btn-secondary mt-3'>Volver al inicio</a>");
                }
            } else {
                out.println("<div class='alert alert-danger'>Error al conectar a MySQL ✖</div>");
            }

            out.println("</body>");
            out.println("</html>");
        } catch (Exception e) {
            out.println("<div class='alert alert-danger'>Error: " + e.getMessage() + "</div>");
        }
    }
}