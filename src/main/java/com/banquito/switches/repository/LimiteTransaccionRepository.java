package com.banquito.switches.repository;

import com.banquito.switches.entity.LimiteTransaccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LimiteTransaccionRepository extends JpaRepository<LimiteTransaccion, Integer> {

    List<LimiteTransaccion> findByTipoServicioCodigoAndEstado(String tipoServicio, String estado);

    @Query("SELECT l FROM LimiteTransaccion l WHERE l.tipoServicio.codigo = :tipoServicio AND :fecha BETWEEN l.vigenteDesde AND COALESCE(l.vigenteHasta, :fecha) AND l.estado = 'ACTIVO'")
    List<LimiteTransaccion> findVigentesByTipoServicioAndFecha(@Param("tipoServicio") String tipoServicio, @Param("fecha") LocalDate fecha);
}
