package org.example.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:postgresql://localhost:5432/Cine";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";

    public static Connection getConectar() {
        Connection conn = null;

        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conectado a la base de datos!");
        } catch (SQLException e) {
            System.out.println("Error conectando: " + e.getMessage());
        }

        return conn;
    }

}
