package com.banquito.switches.repository;

import com.banquito.switches.entity.ColaProcesamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ColaProcesamientoRepository extends JpaRepository<ColaProcesamiento, Long> {

    Optional<ColaProcesamiento> findByIdLoteId(Long idLote);

    List<ColaProcesamiento> findByEstadoCola(String estadoCola);

    @Query("SELECT c FROM ColaProcesamiento c WHERE c.estadoCola IN ('PENDIENTE', 'REINTENTO') AND c.fechaProgramadaProceso <= :fecha ORDER BY c.prioridad DESC, c.fechaProgramadaProceso ASC")
    List<ColaProcesamiento> findProcesables(@Param("fecha") LocalDateTime fecha);

    @Query("SELECT c FROM ColaProcesamiento c WHERE c.estadoCola = 'TOMADO' AND c.tomadoEn < :fechaLimite")
    List<ColaProcesamiento> findProcesosExpirados(@Param("fechaLimite") LocalDateTime fechaLimite);

    List<ColaProcesamiento> findByTomadoPor(String tomadoPor);
}
