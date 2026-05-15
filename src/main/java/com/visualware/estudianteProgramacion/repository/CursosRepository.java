package com.visualware.estudianteProgramacion.repository;

import com.visualware.estudianteProgramacion.entities.Cursos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CursosRepository extends JpaRepository<Cursos, Long> {
}
