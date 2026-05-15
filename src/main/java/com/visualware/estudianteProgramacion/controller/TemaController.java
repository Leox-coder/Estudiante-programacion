package com.visualware.estudianteProgramacion.controller;

import com.visualware.estudianteProgramacion.entities.Tema;
import com.visualware.estudianteProgramacion.services.TemaServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TemaController {

    @Autowired
    private TemaServiceImpl temaImpl;

    @GetMapping("/tema/traer")
    public List<Tema> getTema(){
        return temaImpl.getTema();
    }

    @PostMapping("/tema/crear")
    public String saveTema(@RequestBody Tema tema){
        temaImpl.saveTema(tema);
        return "El tema ha sido creado correctamente";
    }

    @DeleteMapping("/tema/borrar/{id}")
    public String deleteTema(@PathVariable Long id){
        temaImpl.deleteTema(id);
        return "El tema ha sido eliminado correctamente";
    }

    @PutMapping("/tema/editar")
    public Tema editTema(Tema tema){
        temaImpl.editTema(tema);
        return temaImpl.findTema(tema.getIdTema());
    }
}
