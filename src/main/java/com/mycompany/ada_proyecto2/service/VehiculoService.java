package com.mycompany.ada_proyecto2.service;

import com.mycompany.ada_proyecto2.dao.VehiculoDAO;
import com.mycompany.ada_proyecto2.model.Vehiculo;

import java.sql.SQLException;
import java.util.Map;
import java.util.Optional;

public class VehiculoService {
    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();

    public Vehiculo buscarVehiculo(String texto) throws SQLException {
        Optional<Vehiculo> vehiculo = vehiculoDAO.findByVinOrMatricula(texto);
        if (vehiculo.isEmpty()) {
            throw new IllegalArgumentException("No se encontró ningún vehículo con ese VIN o matrícula.");
        }
        return vehiculo.get();
    }

    public void actualizarKilometraje(String vin, Integer nuevoKilometraje, Integer kilometrajeActual) {
        if (vin == null || vin.isBlank()) {
            throw new IllegalArgumentException("Debes introducir un VIN o matrícula válido.");
        }
        if (nuevoKilometraje == null) {
            throw new IllegalArgumentException("El nuevo kilometraje no puede estar vacío.");
        }
        if (nuevoKilometraje < 0) {
            throw new IllegalArgumentException("El kilometraje no puede ser negativo.");
        }
        if (kilometrajeActual != null && nuevoKilometraje < kilometrajeActual) {
            throw new IllegalArgumentException("El nuevo kilometraje no puede ser inferior al kilometraje actual.");
        }
    }

    public Map<String, Object> localizarVehiculo(String texto) throws SQLException {
        Map<String, Object> result = vehiculoDAO.buscarLocalizacion(texto);
        if (result.isEmpty()) {
            throw new IllegalArgumentException("No se encontró el vehículo.");
        }
        return result;
    }
}
