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

import com.ada.apirest.entities.Entrega;
import com.ada.apirest.services.ContratoService;
import com.ada.apirest.services.EntregaService;

@RestController
@RequestMapping("/apirest/entregas")
public class EntregaController {

    // Inyección de dependencias
    @Autowired
    public EntregaService entregaService;

    @Autowired
    public ContratoService contratoService;

    @GetMapping("/{id}")
    public ResponseEntity<?> read(@PathVariable(value = "id") Integer entregaId) {

        Optional<Entrega> oEntrega = entregaService.findById(entregaId);

        // Si no hay resultados
        if (!oEntrega.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        // Si sí hay
        return ResponseEntity.ok(oEntrega.get());
    }

    @GetMapping
    public ResponseEntity<?> readAll() {
        // Convertimos las entregas en una lista
        List<Entrega> entregas = StreamSupport
                .stream(entregaService.findAll().spliterator(), false)
                .collect(Collectors.toList());

        // Verificamos si la lista está vacía
        if (entregas.isEmpty()) {
            return ResponseEntity.noContent().build(); // Devuelve 204 No Content
        }

        // Devolvemos la lista con 200 OK
        return ResponseEntity.ok(entregas);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Entrega entrega) {

        if (datosObligatoriosInvalidos(entrega) || entrega.getId_entrega() <= 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("La entrega debe incluir un id positivo, fecha, contrato y tienda.");
        }
        if (!contratoExiste(entrega.getId_contrato())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("El contrato indicado no existe.");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(entregaService.save(entrega));
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @RequestBody Entrega entregaNueva,
            @PathVariable(value = "id") Integer entregaId) {

        // Buscamos la entrega que nos han pasado
        Optional<Entrega> oEntrega = entregaService.findById(entregaId);

        // No existe la entrega que nos han pasado
        if (!oEntrega.isPresent()) {
            // Salimos devolviendo un 404
            return ResponseEntity.notFound().build();
        }
        if (datosObligatoriosInvalidos(entregaNueva)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("La entrega debe incluir fecha, contrato y tienda.");
        }
        if (!contratoExiste(entregaNueva.getId_contrato())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("El contrato indicado no existe.");
        }

        // Modificamos los datos de la entrega a partir de los que nos han pasado en el body
        Entrega entrega = oEntrega.get();
        entrega.setFecha_entrega(entregaNueva.getFecha_entrega());
        entrega.setId_contrato(entregaNueva.getId_contrato());
        entrega.setNombre_tienda(entregaNueva.getNombre_tienda());

        // Devolvemos la entrega actualizada
        return ResponseEntity.ok(entregaService.save(entrega));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable(value = "id") Integer entregaId) {

        // Buscamos la entrega que nos han pasado
        Optional<Entrega> oEntrega = entregaService.findById(entregaId);

        // No existe la entrega a borrar
        if (!oEntrega.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        // Sí existe
        entregaService.deleteById(entregaId); // La borramos
        return ResponseEntity.noContent().build(); // Devolvemos 204 No Content
    }

    private boolean datosObligatoriosInvalidos(Entrega entrega) {
        return entrega == null
                || entrega.getFecha_entrega() == null
                || entrega.getId_contrato() <= 0
                || entrega.getNombre_tienda() == null
                || entrega.getNombre_tienda().isBlank();
    }

    private boolean contratoExiste(int contratoId) {
        return contratoService.findById(contratoId).isPresent();
    }
}
