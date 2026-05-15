package com.visualware.estudianteProgramacion.services;

import com.visualware.estudianteProgramacion.entities.Tema;

import java.util.List;

public interface TemaServiceImpl {

    //metodo para traer todos los temas

    List<Tema> getTema();

    //metodo para crear un tema
    void saveTema(Tema tema);

    //metodo para editar un tema
    void editTema(Tema tema);

    //metodo para eliminar un tema
    void deleteTema(Long id);

    //metodo para buscar un tema
    Tema findTema(Long id);


}
