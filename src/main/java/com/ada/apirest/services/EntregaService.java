package com.ada.apirest.services;

import java.util.Optional;

import com.ada.apirest.entities.Entrega;

public interface EntregaService {

    public Iterable<Entrega> findAll();

    public Optional<Entrega> findById(int id_entrega);

    public Entrega save(Entrega entrega);

    public void deleteById(int id_entrega);



}
