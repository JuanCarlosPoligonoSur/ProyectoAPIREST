package com.mycompany.ada_proyecto2.database;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DatabaseConnection {

    private DatabaseConnection() {
    }

    public static Connection getConnection() throws SQLException {
        String url = resolveValue("db.url", "DB_URL", "jdbc.url");
        String user = resolveValue("db.user", "DB_USER", "jdbc.user");
        String password = resolveValue("db.password", "DB_PASSWORD", "jdbc.password");

        if (url == null || user == null || password == null) {
            throw new SQLException(
                    "No se ha configurado la conexión a MySQL. Define DB_URL, DB_USER y DB_PASSWORD " +
                    "o crea un archivo local en tu usuario con jdbc.url/jdbc.user/jdbc.password."
            );
        }

        return DriverManager.getConnection(url, user, password);
    }

    private static String resolveValue(String systemProperty, String envVar, String propertyKey) {
        String value = System.getProperty(systemProperty);
        if (value != null && !value.isBlank()) {
            return value;
        }

        value = System.getenv(envVar);
        if (value != null && !value.isBlank()) {
            return value;
        }

        Path localProperties = Paths.get(System.getProperty("user.home"), "alquiler-coches-db.properties");
        if (Files.exists(localProperties)) {
            Properties props = new Properties();
            try {
                props.load(Files.newInputStream(localProperties));
                value = props.getProperty(propertyKey);
                if (value != null && !value.isBlank()) {
                    return value;
                }
            } catch (IOException ignored) {
            }
        }

        return null;
    }
}
