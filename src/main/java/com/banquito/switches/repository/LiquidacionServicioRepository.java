package com.banquito.switches.repository;

import com.banquito.switches.entity.LiquidacionServicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LiquidacionServicioRepository extends JpaRepository<LiquidacionServicio, Long> {

    Optional<LiquidacionServicio> findByIdLote(Long idLote);
}
