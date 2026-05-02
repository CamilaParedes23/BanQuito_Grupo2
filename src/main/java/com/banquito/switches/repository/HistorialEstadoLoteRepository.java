package com.banquito.switches.repository;

import com.banquito.switches.entity.HistorialEstadoLote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface HistorialEstadoLoteRepository extends JpaRepository<HistorialEstadoLote, Long> {

    List<HistorialEstadoLote> findByIdLoteId(Long idLote);

    @Query("SELECT h FROM HistorialEstadoLote h WHERE h.lotePago.id = :idLote ORDER BY h.fechaCambio DESC")
    List<HistorialEstadoLote> findByIdLoteOrderByFechaCambioDesc(@Param("idLote") Long idLote);

    List<HistorialEstadoLote> findByFechaCambioBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin);
}
