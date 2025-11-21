package com.eam.JJO.JJH.y.DAA.repository;

import com.eam.JJO.JJH.y.DAA.models.Espacio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EspacioRepository extends JpaRepository<Espacio, Long> {
    Optional<Espacio> findByCodigo(String codigo);
}