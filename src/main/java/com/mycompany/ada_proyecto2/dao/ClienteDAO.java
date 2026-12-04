package com.mycompany.ada_proyecto2.dao;

import com.mycompany.ada_proyecto2.database.DatabaseConnection;
import com.mycompany.ada_proyecto2.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class ClienteDAO {

    public boolean existsByDni(String dni) throws SQLException {
        String sql = "SELECT 1 FROM CLIENTE WHERE dni_cliente = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, dni.trim());
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean hasCarnetType(String dni, String tipoCarnet) throws SQLException {
        String sql = "SELECT 1 FROM CARNET_CLIENTE cc " +
                "JOIN CARNET c ON c.id_carnet = cc.id_carnet " +
                "WHERE cc.dni_cliente = ? AND c.tipo_carnet = ? LIMIT 1";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, dni.trim());
            statement.setString(2, tipoCarnet.trim());
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();
            }
        }
    }

    public Optional<Cliente> findByDni(String dni) throws SQLException {
        String sql = "SELECT dni_cliente, nombre, apellidos, direccion, telefono, n_tarjeta_credito FROM CLIENTE WHERE dni_cliente = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, dni.trim());
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    Cliente cliente = new Cliente();
                    cliente.setDniCliente(rs.getString("dni_cliente"));
                    cliente.setNombre(rs.getString("nombre"));
                    cliente.setApellidos(rs.getString("apellidos"));
                    cliente.setDireccion(rs.getString("direccion"));
                    cliente.setTelefono(rs.getString("telefono"));
                    cliente.setNumeroTarjetaCredito(rs.getString("n_tarjeta_credito"));
                    return Optional.of(cliente);
                }
            }
        }
        return Optional.empty();
    }
}
