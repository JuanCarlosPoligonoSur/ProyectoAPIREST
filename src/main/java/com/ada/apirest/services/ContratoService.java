package com.ada.apirest.services;

import java.util.Optional;

import com.ada.apirest.entities.Contrato;

public interface ContratoService {

    public Iterable<Contrato> findAll();

    public Optional<Contrato> findById(int Contrato_id);

    public Contrato save(Contrato contrato);

    public void deleteById(int Contrato_id);



}
