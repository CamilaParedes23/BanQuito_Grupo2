package com.banquito.switches.repository;

import com.banquito.switches.entity.ReporteCierre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReporteCierreRepository extends JpaRepository<ReporteCierre, Long> {

    Optional<ReporteCierre> findByIdLoteId(Long idLote);

    @Query("SELECT r FROM ReporteCierre r WHERE r.lotePago.id = :idLote AND r.tipoReporte = :tipoReporte")
    Optional<ReporteCierre> findByIdLoteAndTipoReporte(@Param("idLote") Long idLote, @Param("tipoReporte") String tipoReporte);

    @Query("SELECT r FROM ReporteCierre r WHERE r.descargadoEmpresa = false ORDER BY r.fechaGeneracion DESC")
    java.util.List<ReporteCierre> findNoDescargados();
}
