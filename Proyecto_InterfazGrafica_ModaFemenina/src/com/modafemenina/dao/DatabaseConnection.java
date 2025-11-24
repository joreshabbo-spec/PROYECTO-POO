package com.modafemenina.dao;

import com.modafemenina.config.DatabaseConfig;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection {

    public static Connection getConnection() throws SQLException {
        Connection connection = DatabaseConfig.conectar();
        if (connection == null) {
            throw new SQLException("No se pudo establecer conexión con la base de datos");
        }
        return connection;
    }

    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("🔌 Conexión cerrada");
            } catch (SQLException e) {
                System.err.println("Error cerrando conexión: " + e.getMessage());
            }
        }
    }
}