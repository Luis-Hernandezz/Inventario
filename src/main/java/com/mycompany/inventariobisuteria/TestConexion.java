/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inventariobisuteria;

import java.sql.Connection;

/**
 * Clase de prueba para verificar la conexión a MySQL
 * @author luis_
 */


public class TestConexion {
    public static void main(String[] args) {
        try {
            Connection conn = ConexionBD.conectar();
            if (conn != null) {
                System.out.println("Conexión exitosa a MySQL ✔");
            } else {
                System.out.println("No se pudo conectar ✖");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
