/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Clase de conexión a MySQL
 * @author luis_
 */


package com.mycompany.inventariobisuteria;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {
    public static Connection conectar() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/inventario_bisuteria?useSSL=false&serverTimezone=UTC",
                "root",        // Usuario de MySQL
                "1234"         // Contraseña de MySQL
            );
            System.out.println("Conexión exitosa a MySQL ✔");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
