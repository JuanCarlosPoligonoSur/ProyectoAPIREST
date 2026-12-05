package com.ada.apirest.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ada.apirest.entities.Entrega;
import com.ada.apirest.repositories.EntregaRepository;

@Service
public class EntregaServiceImpl implements EntregaService {


    @Autowired
    EntregaRepository entregaRepository;



    @Override
    public Iterable<Entrega> findAll() {

        return entregaRepository.findAll();

    }

    @Override
    public Optional<Entrega> findById(int id_entrega) {

        return entregaRepository.findById(id_entrega);
    }

    @Override
    public Entrega save(Entrega entrega) {
        
        return entregaRepository.save(entrega);
    }

    @Override
    public void deleteById(int id_entrega) {
        entregaRepository.deleteById(id_entrega);
    }

}
