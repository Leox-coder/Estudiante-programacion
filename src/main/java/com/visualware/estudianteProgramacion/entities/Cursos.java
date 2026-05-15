package com.visualware.estudianteProgramacion.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;



@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
@Entity
public class Cursos {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long idCurso;

    private String nombre;
    private String modalidad;
    private String fechaFinalizacion;

    @OneToMany
    private List<Tema> listDeTemas;

}
