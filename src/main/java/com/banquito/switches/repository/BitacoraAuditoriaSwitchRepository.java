package com.banquito.switches.repository;

import com.banquito.switches.entity.BitacoraAuditoriaSwitch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BitacoraAuditoriaSwitchRepository extends JpaRepository<BitacoraAuditoriaSwitch, Long> {

    List<BitacoraAuditoriaSwitch> findByRucEmpresa(String rucEmpresa);

    List<BitacoraAuditoriaSwitch> findByEntidadAndIdEntidad(String entidad, String idEntidad);

    List<BitacoraAuditoriaSwitch> findByTipoActor(String tipoActor);

    List<BitacoraAuditoriaSwitch> findByAccion(String accion);

    @Query("SELECT b FROM BitacoraAuditoriaSwitch b WHERE b.rucEmpresa = :rucEmpresa AND b.fechaCreacion BETWEEN :fechaInicio AND :fechaFin ORDER BY b.fechaCreacion DESC")
    List<BitacoraAuditoriaSwitch> findByRucEmpresaAndFechaCreacionBetween(@Param("rucEmpresa") String rucEmpresa, @Param("fechaInicio") LocalDateTime fechaInicio, @Param("fechaFin") LocalDateTime fechaFin);

    @Query("SELECT b FROM BitacoraAuditoriaSwitch b WHERE b.fechaCreacion BETWEEN :fechaInicio AND :fechaFin ORDER BY b.fechaCreacion DESC")
    List<BitacoraAuditoriaSwitch> findByFechaCreacionBetween(@Param("fechaInicio") LocalDateTime fechaInicio, @Param("fechaFin") LocalDateTime fechaFin);
}
