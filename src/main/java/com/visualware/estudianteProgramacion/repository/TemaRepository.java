package com.visualware.estudianteProgramacion.repository;

import com.visualware.estudianteProgramacion.entities.Tema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TemaRepository extends JpaRepository<Tema,Long> {
}
