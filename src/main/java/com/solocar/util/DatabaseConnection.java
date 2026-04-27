package com.solocar.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    
    private static Connection connection = null;
    
    private DatabaseConnection() {}
    
    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        if (connection == null || connection.isClosed()) {
            try {
                Properties props = new Properties();
                // Asegurate de que el archivo db.properties está en src/main/resources
                InputStream input = DatabaseConnection.class.getClassLoader()
                        .getResourceAsStream("db.properties");
                
                if (input == null) {
                    throw new RuntimeException("No se encontró el archivo db.properties en src/main/resources");
                }
                
                props.load(input);
                
                String driver = props.getProperty("db.driver");
                String url = props.getProperty("db.url");
                String user = props.getProperty("db.user");
                String password = props.getProperty("db.password");
                
                Class.forName(driver);
                connection = DriverManager.getConnection(url, user, password);
                
            } catch (Exception e) {
                e.printStackTrace();
                throw new SQLException("Error al conectar con la base de datos: " + e.getMessage());
            }
        }
        return connection;
    }
    
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Conexión cerrada correctamente.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}