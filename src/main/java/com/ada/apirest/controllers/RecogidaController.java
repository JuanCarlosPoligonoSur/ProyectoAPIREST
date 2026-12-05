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

import com.ada.apirest.entities.Recogida;
import com.ada.apirest.services.ContratoService;
import com.ada.apirest.services.RecogidaService;

@RestController
@RequestMapping("/apirest/recogidas")
public class RecogidaController {

    // Inyección de dependencias
    @Autowired
    public RecogidaService recogidaService;

    @Autowired
    public ContratoService contratoService;

    @GetMapping("/{id}")
    public ResponseEntity<?> read(@PathVariable(value = "id") Integer recogidaId) {

        Optional<Recogida> oRecogida = recogidaService.findById(recogidaId);

        // Si no hay resultados
        if (!oRecogida.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        // Si sí hay
        return ResponseEntity.ok(oRecogida.get());
    }

    @GetMapping
    public ResponseEntity<?> readAll() {
        // Convertimos las recogidas en una lista
        List<Recogida> recogidas = StreamSupport
                .stream(recogidaService.findAll().spliterator(), false)
                .collect(Collectors.toList());

        // Verificamos si la lista está vacía
        if (recogidas.isEmpty()) {
            return ResponseEntity.noContent().build(); // Devuelve 204 No Content
        }

        // Devolvemos la lista con 200 OK
        return ResponseEntity.ok(recogidas);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Recogida recogida) {

        if (datosObligatoriosInvalidos(recogida) || recogida.getId_recogida() <= 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("La recogida debe incluir un id positivo, fecha, contrato y tienda.");
        }
        if (!contratoExiste(recogida.getId_contrato())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("El contrato indicado no existe.");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(recogidaService.save(recogida));
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @RequestBody Recogida recogidaNueva,
            @PathVariable(value = "id") Integer recogidaId) {

        // Buscamos la recogida que nos han pasado
        Optional<Recogida> oRecogida = recogidaService.findById(recogidaId);

        // No existe la recogida que nos han pasado
        if (!oRecogida.isPresent()) {
            // Salimos devolviendo un 404
            return ResponseEntity.notFound().build();
        }
        if (datosObligatoriosInvalidos(recogidaNueva)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("La recogida debe incluir fecha, contrato y tienda.");
        }
        if (!contratoExiste(recogidaNueva.getId_contrato())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("El contrato indicado no existe.");
        }

        // Modificamos los datos de la recogida a partir de los que nos han pasado en el body
        Recogida recogida = oRecogida.get();
        recogida.setFecha_recogida(recogidaNueva.getFecha_recogida());
        recogida.setId_contrato(recogidaNueva.getId_contrato());
        recogida.setNombre_tienda(recogidaNueva.getNombre_tienda());

        // Devolvemos la recogida actualizada
        return ResponseEntity.ok(recogidaService.save(recogida));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable(value = "id") Integer recogidaId) {

        // Buscamos la recogida que nos han pasado
        Optional<Recogida> oRecogida = recogidaService.findById(recogidaId);

        // No existe la recogida a borrar
        if (!oRecogida.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        // Sí existe
        recogidaService.deleteById(recogidaId); // La borramos
        return ResponseEntity.noContent().build(); // Devolvemos 204 No Content
    }

    private boolean datosObligatoriosInvalidos(Recogida recogida) {
        return recogida == null
                || recogida.getFecha_recogida() == null
                || recogida.getId_contrato() <= 0
                || recogida.getNombre_tienda() == null
                || recogida.getNombre_tienda().isBlank();
    }

    private boolean contratoExiste(int contratoId) {
        return contratoService.findById(contratoId).isPresent();
    }
}
