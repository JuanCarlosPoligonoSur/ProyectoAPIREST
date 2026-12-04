package com.mycompany.ada_proyecto2.dao;

import com.mycompany.ada_proyecto2.database.DatabaseConnection;
import com.mycompany.ada_proyecto2.model.Contrato;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ContratoDAO {

    public void insertar(Contrato contrato) throws SQLException {
        String sql = "INSERT INTO CONTRATO(id_contrato, fecha_recogida_propuesta, fecha_entrega_propuesta, firma, dni_cliente, vin) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, contrato.getIdContrato());
            statement.setTimestamp(2, Timestamp.valueOf(contrato.getFechaRecogidaPropuesta()));
            statement.setTimestamp(3, Timestamp.valueOf(contrato.getFechaEntregaPropuesta()));
            if (contrato.getFirma() != null) {
                statement.setTimestamp(4, Timestamp.valueOf(contrato.getFirma()));
            } else {
                statement.setNull(4, java.sql.Types.TIMESTAMP);
            }
            statement.setString(5, contrato.getDniCliente());
            statement.setString(6, contrato.getVin());
            statement.executeUpdate();
        }
    }

    public void actualizar(Contrato contrato) throws SQLException {
        String sql = "UPDATE CONTRATO SET fecha_recogida_propuesta = ?, fecha_entrega_propuesta = ?, dni_cliente = ?, vin = ? WHERE id_contrato = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setTimestamp(1, Timestamp.valueOf(contrato.getFechaRecogidaPropuesta()));
            statement.setTimestamp(2, Timestamp.valueOf(contrato.getFechaEntregaPropuesta()));
            statement.setString(3, contrato.getDniCliente());
            statement.setString(4, contrato.getVin());
            statement.setInt(5, contrato.getIdContrato());
            statement.executeUpdate();
        }
    }

    public void firmarSiNoFirmado(Integer idContrato) throws SQLException {
        String sql = "UPDATE CONTRATO SET firma = CURRENT_TIMESTAMP WHERE id_contrato = ? AND firma IS NULL";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, idContrato);
            if (statement.executeUpdate() == 0) {
                try (PreparedStatement checkStatement = connection.prepareStatement(
                        "SELECT firma FROM CONTRATO WHERE id_contrato = ?")) {
                    checkStatement.setInt(1, idContrato);
                    try (ResultSet rs = checkStatement.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException("El contrato no existe.");
                        }
                        throw new SQLException("El contrato ya está firmado.");
                    }
                }
            }
        }
    }

    public Optional<Contrato> buscarPorId(Integer idContrato) throws SQLException {
        String sql = "SELECT c.id_contrato, c.fecha_recogida_propuesta, c.fecha_entrega_propuesta, c.firma, c.dni_cliente, c.vin, " +
                "cl.nombre AS nombre_cliente, cl.apellidos AS apellidos_cliente, v.matricula, m.marca, m.nombre AS modelo " +
                "FROM CONTRATO c JOIN CLIENTE cl ON c.dni_cliente = cl.dni_cliente " +
                "JOIN VEHICULO v ON c.vin = v.vin JOIN MODELO m ON v.id_modelo = m.id_modelo WHERE c.id_contrato = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, idContrato);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    Contrato contrato = new Contrato();
                    contrato.setIdContrato(rs.getInt("id_contrato"));
                    contrato.setFechaRecogidaPropuesta(rs.getTimestamp("fecha_recogida_propuesta").toLocalDateTime());
                    contrato.setFechaEntregaPropuesta(rs.getTimestamp("fecha_entrega_propuesta").toLocalDateTime());
                    Timestamp firma = rs.getTimestamp("firma");
                    contrato.setFirma(firma != null ? firma.toLocalDateTime() : null);
                    contrato.setDniCliente(rs.getString("dni_cliente"));
                    contrato.setVin(rs.getString("vin"));
                    contrato.setNombreCliente(rs.getString("nombre_cliente"));
                    contrato.setApellidosCliente(rs.getString("apellidos_cliente"));
                    contrato.setMatricula(rs.getString("matricula"));
                    contrato.setMarca(rs.getString("marca"));
                    contrato.setModelo(rs.getString("modelo"));
                    return Optional.of(contrato);
                }
            }
        }
        return Optional.empty();
    }

    public List<Contrato> listarTodos() throws SQLException {
        String sql = "SELECT c.id_contrato, c.fecha_recogida_propuesta, c.fecha_entrega_propuesta, c.firma, c.dni_cliente, c.vin, " +
                "cl.nombre AS nombre_cliente, cl.apellidos AS apellidos_cliente, v.matricula, m.marca, m.nombre AS modelo " +
                "FROM CONTRATO c JOIN CLIENTE cl ON c.dni_cliente = cl.dni_cliente " +
                "JOIN VEHICULO v ON c.vin = v.vin JOIN MODELO m ON v.id_modelo = m.id_modelo ORDER BY c.id_contrato";

        List<Contrato> contratos = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                Contrato contrato = new Contrato();
                contrato.setIdContrato(rs.getInt("id_contrato"));
                contrato.setFechaRecogidaPropuesta(rs.getTimestamp("fecha_recogida_propuesta").toLocalDateTime());
                contrato.setFechaEntregaPropuesta(rs.getTimestamp("fecha_entrega_propuesta").toLocalDateTime());
                Timestamp firma = rs.getTimestamp("firma");
                contrato.setFirma(firma != null ? firma.toLocalDateTime() : null);
                contrato.setDniCliente(rs.getString("dni_cliente"));
                contrato.setVin(rs.getString("vin"));
                contrato.setNombreCliente(rs.getString("nombre_cliente"));
                contrato.setApellidosCliente(rs.getString("apellidos_cliente"));
                contrato.setMatricula(rs.getString("matricula"));
                contrato.setMarca(rs.getString("marca"));
                contrato.setModelo(rs.getString("modelo"));
                contratos.add(contrato);
            }
        }
        return contratos;
    }

    public boolean existePorId(Integer idContrato) throws SQLException {
        String sql = "SELECT 1 FROM CONTRATO WHERE id_contrato = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, idContrato);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean existeSolapamiento(String vin, LocalDateTime fechaRecogida, LocalDateTime fechaEntrega, Integer idExcluir) throws SQLException {
        String sql = "SELECT 1 FROM CONTRATO WHERE vin = ? AND id_contrato <> ? " +
                "AND fecha_recogida_propuesta < ? AND fecha_entrega_propuesta > ? LIMIT 1";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, vin.trim());
            if (idExcluir == null) {
                statement.setNull(2, java.sql.Types.INTEGER);
            } else {
                statement.setInt(2, idExcluir);
            }
            statement.setTimestamp(3, Timestamp.valueOf(fechaEntrega));
            statement.setTimestamp(4, Timestamp.valueOf(fechaRecogida));
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void eliminarSiNoFirmado(Integer idContrato) throws SQLException {
        String sqlFirma = "SELECT firma FROM CONTRATO WHERE id_contrato = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement checkStatement = connection.prepareStatement(sqlFirma)) {
            checkStatement.setInt(1, idContrato);
            try (ResultSet rs = checkStatement.executeQuery()) {
                if (!rs.next()) {
                    throw new SQLException("El contrato no existe.");
                }
                Timestamp firma = rs.getTimestamp("firma");
                if (firma != null) {
                    throw new SQLException("Solo se pueden eliminar contratos cuya fecha de firma sea NULL.");
                }
            }
        }

        String sqlDelete = "DELETE FROM CONTRATO WHERE id_contrato = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement deleteStatement = connection.prepareStatement(sqlDelete)) {
            deleteStatement.setInt(1, idContrato);
            int rows = deleteStatement.executeUpdate();
            if (rows == 0) {
                throw new SQLException("No se pudo borrar el contrato");
            }
        }
    }
}
