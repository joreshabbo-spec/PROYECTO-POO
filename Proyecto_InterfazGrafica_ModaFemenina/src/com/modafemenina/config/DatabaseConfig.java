package com.modafemenina.config;

import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    private static final String URL = "jdbc:postgresql://nozomi.proxy.rlwy.net:45614/railway";
    private static final String USER = "postgres";
    private static final String PASSWORD = "avjRIZqBVHwJhjJuLEFPxgBCkdhSvgfV";

    public static Connection conectar() {
        try {
            Connection conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión exitosa a Railway (Public URL)");
            return conexion;
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar: " + e.getMessage());
            JOptionPane.showMessageDialog(null,
                    "Error conectando a la base de datos: " + e.getMessage(),
                    "Error de Conexión",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}