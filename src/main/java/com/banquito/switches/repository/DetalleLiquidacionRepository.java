package com.banquito.switches.repository;

import com.banquito.switches.entity.DetalleLiquidacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetalleLiquidacionRepository extends JpaRepository<DetalleLiquidacion, Long> {

    List<DetalleLiquidacion> findByIdLiquidacionId(Long idLiquidacion);

    @Query("SELECT d FROM DetalleLiquidacion d WHERE d.uuidTransaccionCore = :uuid")
    List<DetalleLiquidacion> findByUuidTransaccionCore(@Param("uuid") String uuid);

    List<DetalleLiquidacion> findByConcepto(String concepto);

    List<DetalleLiquidacion> findByIdLiquidacionIdOrderByConcepto(Long idLiquidacion);
}
