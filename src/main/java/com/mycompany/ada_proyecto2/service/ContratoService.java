package com.mycompany.ada_proyecto2.service;

import com.mycompany.ada_proyecto2.dao.ClienteDAO;
import com.mycompany.ada_proyecto2.dao.ContratoDAO;
import com.mycompany.ada_proyecto2.dao.VehiculoDAO;
import com.mycompany.ada_proyecto2.model.Contrato;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class ContratoService {
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private final ContratoDAO contratoDAO = new ContratoDAO();

    public void validarAntesDeGuardar(Contrato contrato) throws SQLException {
        if (contrato == null) {
            throw new IllegalArgumentException("El contrato no puede ser nulo.");
        }

        if (contrato.getIdContrato() == null || contrato.getDniCliente() == null || contrato.getDniCliente().isBlank()
                || contrato.getVin() == null || contrato.getVin().isBlank()
                || contrato.getFechaRecogidaPropuesta() == null || contrato.getFechaEntregaPropuesta() == null) {
            throw new IllegalArgumentException("Debes completar todos los campos obligatorios.");
        }

        validarCarnetParaVehiculo(contrato.getDniCliente(), contrato.getVin());

        LocalDateTime fechaRecogida = contrato.getFechaRecogidaPropuesta();
        LocalDateTime fechaEntrega = contrato.getFechaEntregaPropuesta();
        if (!fechaEntrega.isAfter(fechaRecogida)) {
            throw new IllegalArgumentException("La fecha de entrega debe ser posterior a la de recogida.");
        }

        if (contratoDAO.existeSolapamiento(contrato.getVin(), fechaRecogida, fechaEntrega, contrato.getIdContrato())) {
            throw new IllegalArgumentException("El vehículo ya tiene un contrato activo en ese periodo.");
        }
    }

    public void guardar(Contrato contrato) throws SQLException {
        validarAntesDeGuardar(contrato);
        contratoDAO.insertar(contrato);
    }

    public void actualizar(Contrato contrato) throws SQLException {
        if (contrato == null) {
            throw new IllegalArgumentException("Debes seleccionar un contrato.");
        }
        if (contrato.getIdContrato() == null || contrato.getDniCliente() == null || contrato.getDniCliente().isBlank() || contrato.getVin() == null || contrato.getVin().isBlank()) {
            throw new IllegalArgumentException("Completa todos los campos antes de guardar.");
        }
        validarCarnetParaVehiculo(contrato.getDniCliente(), contrato.getVin());
        if (!contrato.getFechaEntregaPropuesta().isAfter(contrato.getFechaRecogidaPropuesta())) {
            throw new IllegalArgumentException("La fecha de entrega debe ser posterior a la recogida.");
        }
        if (contratoDAO.existeSolapamiento(contrato.getVin(), contrato.getFechaRecogidaPropuesta(), contrato.getFechaEntregaPropuesta(), contrato.getIdContrato())) {
            throw new IllegalArgumentException("No se puede guardar: el vehículo tiene un contrato solapado.");
        }
        contratoDAO.actualizar(contrato);
    }

    public List<Contrato> listarContratos() throws SQLException {
        return contratoDAO.listarTodos();
    }

    public Optional<Contrato> consultarPorId(Integer idContrato) throws SQLException {
        return contratoDAO.buscarPorId(idContrato);
    }

    public void eliminarContrato(Integer idContrato) throws SQLException {
        contratoDAO.eliminarSiNoFirmado(idContrato);
    }

    public void firmarContrato(Integer idContrato) throws SQLException {
        if (idContrato == null) {
            throw new IllegalArgumentException("Debes indicar el contrato que quieres firmar.");
        }
        Optional<Contrato> contrato = contratoDAO.buscarPorId(idContrato);
        if (contrato.isEmpty()) {
            throw new IllegalArgumentException("El contrato no existe.");
        }
        if (contrato.get().getFirma() != null) {
            throw new IllegalArgumentException("El contrato ya está firmado.");
        }
        validarCarnetParaVehiculo(contrato.get().getDniCliente(), contrato.get().getVin());
        contratoDAO.firmarSiNoFirmado(idContrato);
    }

    private void validarCarnetParaVehiculo(String dniCliente, String vin) throws SQLException {
        if (!clienteDAO.existsByDni(dniCliente)) {
            throw new IllegalArgumentException("El cliente indicado no existe.");
        }
        if (!vehiculoDAO.existsByVin(vin)) {
            throw new IllegalArgumentException("El vehículo indicado no existe.");
        }
        String tipoCarnet = vehiculoDAO.findTipoCarnetByVin(vin)
                .orElseThrow(() -> new IllegalArgumentException(
                        "El vehículo no tiene configurado el tipo de carnet requerido."
                ));
        if (!clienteDAO.hasCarnetType(dniCliente, tipoCarnet)) {
            throw new IllegalArgumentException(
                    "El cliente no tiene un carnet del tipo requerido por el vehículo."
            );
        }
    }
}
