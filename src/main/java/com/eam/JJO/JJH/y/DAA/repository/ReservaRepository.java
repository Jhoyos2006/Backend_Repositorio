package com.eam.JJO.JJH.y.DAA.repository;

import com.eam.JJO.JJH.y.DAA.models.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findByUsuarioId(Long idUsuario);
    List<Reserva> findByEspacioId(Long idEspacio);
    long countByEspacioId(Long idEspacio);
}