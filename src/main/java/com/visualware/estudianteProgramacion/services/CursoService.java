package com.visualware.estudianteProgramacion.services;

import com.visualware.estudianteProgramacion.entities.Cursos;
import com.visualware.estudianteProgramacion.repository.CursosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService implements CursoServiceImpl {

    @Autowired
     private CursosRepository cursosRepo;


    @Override
    public List<Cursos> getCursos() {
        List<Cursos> listaCursos=cursosRepo.findAll();
        return listaCursos;
    }

    @Override
    public void saveCurso(Cursos cursos) {
        cursosRepo.save(cursos);
    }

    @Override
    public void deleteCurso(Long id) {
        cursosRepo.deleteById(id);
    }

    @Override
    public Cursos findCursos(Long id) {
        Cursos cursos= cursosRepo.findById(id).orElse(null);
        return cursos;
    }

    @Override
    public void editarCurso(Cursos cursos) {
        this.saveCurso(cursos);
    }
}
