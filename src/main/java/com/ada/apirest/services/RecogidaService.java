package com.ada.apirest.services;

import java.util.Optional;

import com.ada.apirest.entities.Recogida;

public interface RecogidaService {

    public Iterable<Recogida> findAll();

    public Optional<Recogida> findById(int Recogida_id);

    public Recogida save(Recogida recogida);

    public void deleteById(int Recogida_id);



}
