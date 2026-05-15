package com.visualware.estudianteProgramacion.services;

import com.visualware.estudianteProgramacion.entities.Cursos;

import java.util.List;

public interface CursoServiceImpl {

    //metodo para traer y leer todos los cursos
    List<Cursos> getCursos();

    //metodo para guardar nuevo curso
    void saveCurso (Cursos cursos);

    //editar un curso
    /*void editCurso (Long idOriginal, Long id_nueva,
                    String nuevoNombre, String nuevModalidad,
                    String nuevaFecha_finalizacion);*/


    //eliminar un curso
    void deleteCurso(Long id);

    //encontrar un solo curso
    Cursos findCursos (Long id);

    //editar un curso

    void editarCurso (Cursos cursos);



}
