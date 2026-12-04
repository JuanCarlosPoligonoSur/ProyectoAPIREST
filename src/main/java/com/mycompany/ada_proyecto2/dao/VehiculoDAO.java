package com.mycompany.ada_proyecto2.dao;

import com.mycompany.ada_proyecto2.database.DatabaseConnection;
import com.mycompany.ada_proyecto2.model.Vehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class VehiculoDAO {

    public Optional<Vehiculo> findByVinOrMatricula(String texto) throws SQLException {
        String sql = "SELECT v.vin, v.matricula, v.color, v.id_modelo, v.km, v.tipo_carnet, m.marca, m.nombre AS modelo " +
                "FROM VEHICULO v JOIN MODELO m ON v.id_modelo = m.id_modelo " +
                "WHERE v.vin = ? OR v.matricula = ? LIMIT 1";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            String value = texto == null ? "" : texto.trim();
            statement.setString(1, value);
            statement.setString(2, value);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    Vehiculo vehiculo = new Vehiculo();
                    vehiculo.setVin(rs.getString("vin"));
                    vehiculo.setMatricula(rs.getString("matricula"));
                    vehiculo.setColor(rs.getString("color"));
                    vehiculo.setIdModelo(rs.getInt("id_modelo"));
                    vehiculo.setKilometraje(rs.getInt("km"));
                    vehiculo.setTipoCarnet(rs.getString("tipo_carnet"));
                    vehiculo.setMarca(rs.getString("marca"));
                    vehiculo.setModelo(rs.getString("modelo"));
                    return Optional.of(vehiculo);
                }
            }
        }
        return Optional.empty();
    }

    public boolean existsByVin(String vin) throws SQLException {
        String sql = "SELECT 1 FROM VEHICULO WHERE vin = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, vin.trim());
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();
            }
        }
    }

    public Optional<String> findTipoCarnetByVin(String vin) throws SQLException {
        String sql = "SELECT tipo_carnet FROM VEHICULO WHERE vin = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, vin.trim());
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    String tipoCarnet = rs.getString("tipo_carnet");
                    if (tipoCarnet != null && !tipoCarnet.isBlank()) {
                        return Optional.of(tipoCarnet.trim());
                    }
                }
            }
        }
        return Optional.empty();
    }

    public void updateKilometraje(String vin, int nuevoKilometraje) throws SQLException {
        String sql = "UPDATE VEHICULO SET km = ? WHERE vin = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, nuevoKilometraje);
            statement.setString(2, vin.trim());
            statement.executeUpdate();
        }
    }

    public Map<String, Object> buscarLocalizacion(String texto) throws SQLException {
        String sql = "SELECT v.vin, v.matricula, m.marca, m.nombre AS modelo, " +
                "(SELECT MAX(r.fecha_recogida) FROM RECOGIDA r JOIN CONTRATO c ON r.id_contrato = c.id_contrato WHERE c.vin = v.vin) AS ultima_recogida, " +
                "(SELECT MAX(e.fecha_entrega) FROM ENTREGA e JOIN CONTRATO c2 ON e.id_contrato = c2.id_contrato WHERE c2.vin = v.vin) AS ultima_entrega " +
                "FROM VEHICULO v JOIN MODELO m ON v.id_modelo = m.id_modelo WHERE v.vin = ? OR v.matricula = ? LIMIT 1";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            String value = texto == null ? "" : texto.trim();
            statement.setString(1, value);
            statement.setString(2, value);
            try (ResultSet rs = statement.executeQuery()) {
                if (!rs.next()) {
                    return new HashMap<>();
                }

                Map<String, Object> result = new HashMap<>();
                result.put("vin", rs.getString("vin"));
                result.put("matricula", rs.getString("matricula"));
                result.put("marca", rs.getString("marca"));
                result.put("modelo", rs.getString("modelo"));
                result.put("ultima_recogida", rs.getTimestamp("ultima_recogida"));
                result.put("ultima_entrega", rs.getTimestamp("ultima_entrega"));
                return result;
            }
        }
    }
}
