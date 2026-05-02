package com.banquito.switches.repository;

import com.banquito.switches.entity.TarifaServicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TarifaServicioRepository extends JpaRepository<TarifaServicio, Integer> {

    List<TarifaServicio> findByTipoServicioCodigoAndEstado(String tipoServicio, String estado);

    @Query("SELECT t FROM TarifaServicio t WHERE t.tipoServicio.codigo = :tipoServicio AND :cantidad BETWEEN t.rangoDesde AND COALESCE(t.rangoHasta, :cantidad) AND :fecha BETWEEN t.vigenteDesde AND COALESCE(t.vigenteHasta, :fecha) AND t.estado = 'ACTIVA'")
    List<TarifaServicio> findTarifaAplicable(@Param("tipoServicio") String tipoServicio, @Param("cantidad") Integer cantidad, @Param("fecha") LocalDate fecha);
}
