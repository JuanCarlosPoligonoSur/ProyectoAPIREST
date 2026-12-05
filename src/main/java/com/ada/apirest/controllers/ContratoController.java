package com.ada.apirest.controllers;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ada.apirest.entities.Contrato;
import com.ada.apirest.services.ContratoService;

@RestController
@RequestMapping("/apirest/contratos")
public class ContratoController {

    // Inyección de dependencias
    @Autowired
    public ContratoService contratoService;

    @GetMapping("/{id}")
    public ResponseEntity<?> read(@PathVariable(value = "id") Integer contratoId) {

        Optional<Contrato> oContrato = contratoService.findById(contratoId);

        // Si no hay resultados
        if (!oContrato.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        // Si sí hay
        return ResponseEntity.ok(oContrato.get());
    }

    @GetMapping
    public ResponseEntity<?> readAll() {
        // Convertimos los contratos en una lista
        List<Contrato> contratos = StreamSupport
                .stream(contratoService.findAll().spliterator(), false)
                .collect(Collectors.toList());

        // Verificamos si la lista está vacía
        if (contratos.isEmpty()) {
            return ResponseEntity.noContent().build(); // Devuelve 204 No Content
        }

        // Devolvemos la lista con 200 OK
        return ResponseEntity.ok(contratos);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Contrato contrato) {

        if (datosObligatoriosInvalidos(contrato) || contrato.getId_contrato() <= 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("El contrato debe incluir un id positivo, fechas, DNI y VIN.");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(contratoService.save(contrato));
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @RequestBody Contrato contratoNuevo,
            @PathVariable(value = "id") Integer contratoId) {

        // Buscamos el contrato que nos han pasado
        Optional<Contrato> oContrato = contratoService.findById(contratoId);

        // No existe el contrato que nos han pasado
        if (!oContrato.isPresent()) {
            // Salimos devolviendo un 404
            return ResponseEntity.notFound().build();
        }

        if (datosObligatoriosInvalidos(contratoNuevo)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("El contrato debe incluir fechas, DNI y VIN.");
        }

        // Modificamos los datos del contrato a partir de los que nos han pasado en el body
        Contrato contrato = oContrato.get();
        contrato.setFecha_recogida_propuesta(contratoNuevo.getFecha_recogida_propuesta());
        contrato.setFecha_entrega_propuesta(contratoNuevo.getFecha_entrega_propuesta());
        contrato.setFirma(contratoNuevo.getFirma());
        contrato.setDni_cliente(contratoNuevo.getDni_cliente());
        contrato.setVin(contratoNuevo.getVin());

        // Devolvemos el contrato actualizado
        return ResponseEntity.ok(contratoService.save(contrato));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable(value = "id") Integer contratoId) {

        // Buscamos el contrato que nos han pasado
        Optional<Contrato> oContrato = contratoService.findById(contratoId);

        // No existe el contrato a borrar
        if (!oContrato.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        // Sí existe
        contratoService.deleteById(contratoId); // Lo borramos
        return ResponseEntity.noContent().build(); // Devolvemos 204 No Content
    }

    private boolean datosObligatoriosInvalidos(Contrato contrato) {
        return contrato == null
                || contrato.getFecha_recogida_propuesta() == null
                || contrato.getFecha_recogida_propuesta().isBlank()
                || contrato.getFecha_entrega_propuesta() == null
                || contrato.getFecha_entrega_propuesta().isBlank()
                || contrato.getDni_cliente() == null
                || contrato.getDni_cliente().isBlank()
                || contrato.getVin() == null
                || contrato.getVin().isBlank();
    }
}
