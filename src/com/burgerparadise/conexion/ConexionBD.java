package com.burgerparadise.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    // Apuntamos al puerto 3307 configurado en tu XAMPP
    private static final String url = "jdbc:mysql://localhost:3307/burger_paradise";
    private static final String usuario = "root";
    private static final String contrasena = ""; // XAMPP por defecto no usa contraseña
    private static Connection conexion = null;

    public static Connection getConexion() {
        try {
            if (conexion == null || conexion.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conexion = DriverManager.getConnection(url, usuario, contrasena);
                System.out.println("Conexión exitosa a la base de datos.");
            }
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error de conexión JDBC: " + e.getMessage());
        }
        return conexion;
    }
}