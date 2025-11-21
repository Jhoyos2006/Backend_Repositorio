package com.eam.JJO.JJH.y.DAA.repository;

import com.eam.JJO.JJH.y.DAA.models.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {
    List<Pago> findByReservaId(Long reservaId);
    List<Pago> findByEstado(String estado);
    @Query("SELECT SUM(p.monto) FROM Pago p WHERE p.estado = 'PAGADO'")
    BigDecimal sumaTotalPagos();

    @Query("SELECT SUM(p.monto) FROM Pago p WHERE p.estado = :estado")
    BigDecimal sumaPorEstado(@Param("estado") String estado);
}