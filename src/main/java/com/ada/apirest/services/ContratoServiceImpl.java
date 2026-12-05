package com.ada.apirest.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ada.apirest.entities.Contrato;
import com.ada.apirest.repositories.ContratoRepository;

@Service
public class ContratoServiceImpl implements ContratoService {


    @Autowired
    ContratoRepository contratoRepository;



    @Override
    public Iterable<Contrato> findAll() {

        return contratoRepository.findAll();

    }

    @Override
    public Optional<Contrato> findById(int id) {

        return contratoRepository.findById(id);
    }

    @Override
    public Contrato save(Contrato contrato) {
        
        return contratoRepository.save(contrato);
    }

    @Override
    public void deleteById(int id) {
        contratoRepository.deleteById(id);
    }

}
