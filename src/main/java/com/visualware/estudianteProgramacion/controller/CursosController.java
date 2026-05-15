package com.visualware.estudianteProgramacion.controller;

import com.visualware.estudianteProgramacion.entities.Cursos;
import com.visualware.estudianteProgramacion.services.CursoServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CursosController {

    @Autowired
    private CursoServiceImpl cursoImpl;

    @GetMapping("/cursos/traer")
    public List<Cursos> getCursos(){
        return cursoImpl.getCursos();
    }

    @PostMapping("/cursos/crear")
    public String saveCursos(@RequestBody Cursos cursos){
        cursoImpl.saveCurso(cursos);
        return "El curso ha sido creado correctamente";
    }

    @DeleteMapping("/cursos/borrar/{id}")
    public String deleteCursos (@PathVariable Long id){
        cursoImpl.deleteCurso(id);
        return "El curso ha sido eliminado correctamente";
    }


    @PutMapping("/cursos/editar")
    public Cursos editCursos(@RequestBody Cursos cursos){
        cursoImpl.editarCurso(cursos);
        return cursoImpl.findCursos(cursos.getIdCurso());
    }

}
