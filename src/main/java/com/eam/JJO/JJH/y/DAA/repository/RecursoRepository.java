package com.eam.JJO.JJH.y.DAA.repository;

import com.eam.JJO.JJH.y.DAA.models.Recurso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecursoRepository extends JpaRepository<Recurso, Long> {
    List<Recurso> findByEspacioId(Long idEspacio);
    long countByEspacioId(Long idEspacio);
}