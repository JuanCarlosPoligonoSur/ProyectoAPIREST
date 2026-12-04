package com.mycompany.ada_proyecto2.controller;

import com.mycompany.ada_proyecto2.App;
import javafx.fxml.FXML;

import java.io.IOException;

public class MainController {

    @FXML
    private void abrirGestionContratos() throws IOException {
        App.setRoot("gestion_contratos");
    }

    @FXML
    private void abrirConsultarContratos() throws IOException {
        App.setRoot("consultar_contratos");
    }

    @FXML
    private void abrirEditarVehiculo() throws IOException {
        App.setRoot("editar_vehiculo");
    }

    @FXML
    private void abrirLocalizarVehiculo() throws IOException {
        App.setRoot("localizar_vehiculo");
    }
}
