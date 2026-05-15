package com.visualware.estudianteProgramacion.services;

import com.visualware.estudianteProgramacion.entities.Tema;
import com.visualware.estudianteProgramacion.repository.TemaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemaService implements TemaServiceImpl {

    @Autowired
    private TemaRepository temaRepo;


    @Override
    public List<Tema> getTema() {
        List<Tema> listaDeTemas=temaRepo.findAll();
        return listaDeTemas;
    }

    @Override
    public void saveTema(Tema tema) {
        temaRepo.save(tema);
    }

    @Override
    public void editTema(Tema tema) {
        this.saveTema(tema);
    }

    @Override
    public void deleteTema(Long id) {
        temaRepo.deleteById(id);
    }

    @Override
    public Tema findTema(Long id) {
        Tema tema=temaRepo.findById(id).orElse(null);
        return tema;
    }
}
