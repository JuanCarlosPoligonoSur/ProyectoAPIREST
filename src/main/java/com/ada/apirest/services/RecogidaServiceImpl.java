package com.ada.apirest.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ada.apirest.entities.Recogida;
import com.ada.apirest.repositories.RecogidaRepository;

@Service
public class RecogidaServiceImpl implements RecogidaService {


    @Autowired
    RecogidaRepository recogidaRepository;



    @Override
    public Iterable<Recogida> findAll() {

        return recogidaRepository.findAll();

    }

    @Override
    public Optional<Recogida> findById(int recogida_id) {

        return recogidaRepository.findById(recogida_id);
    }

    @Override
    public Recogida save(Recogida recogida) {
        
        return recogidaRepository.save(recogida);
    }

    @Override
    public void deleteById(int recogida_id) {
        recogidaRepository.deleteById(recogida_id);
    }

}
