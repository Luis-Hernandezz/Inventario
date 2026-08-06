Programa para registro de inventario, alta de producto, modificacion, eliminacion y busqueda de innevtario.

# InventarioBisuteria

Aplicación web en Java con Servlets y JSP para gestionar un inventario de bisutería.  
Permite registrar productos, consultar, editar y eliminar información almacenada en MySQL.

---

##  Tabla de contenidos (ToC)

- [Introducción](#introducción)
- [Requerimientos técnicos](#requerimientos-técnicos)
- [Instalación paso a paso](#instalación-paso-a-paso)
- [Configuración del sistema](#configuración-del-sistema)
- [Manual de uso](#manual-de-uso)
- [Contribución](#contribución)
- [Roadmap de mejoras futuras](#roadmap-de-mejoras-futuras)

---

##  Introducción
Este proyecto fue desarrollado en NetBeans 21 con JDK 21 y desplegado en GlassFish 7.  
La base de datos se gestiona en MySQL Workbench 8.0.  
El objetivo es administrar un inventario de productos de bisutería.

---

##  Requerimientos técnicos
- JDK 21  
- NetBeans 21  
- GlassFish 7  
- MySQL 8.0  
- MySQL Workbench 8.0 CE  
- Driver JDBC: `mysql-connector-j-8.0.33.jar`

---

##  Instalación paso a paso
1. Crear la base de datos en MySQL:
   ```sql
   CREATE DATABASE inventario_bisuteria;
   USE inventario_bisuteria;
   CREATE TABLE productos (
       id INT AUTO_INCREMENT PRIMARY KEY,
       nombre VARCHAR(100) NOT NULL,
       cantidad INT NOT NULL,
       precio DECIMAL(10,2) NOT NULL
   );
