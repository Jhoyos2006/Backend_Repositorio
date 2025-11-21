package com.eam.JJO.JJH.y.DAA.repository;

import com.eam.JJO.JJH.y.DAA.models.ReservaRecursos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservaRecursoRepository extends JpaRepository<ReservaRecursos, Long> {



    List<ReservaRecursos> findByReserva_Id(Long idReserva);


    List<ReservaRecursos> findByRecurso_Id(Long idRecurso);
}
