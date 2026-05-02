package com.banquito.switches.repository;

import com.banquito.switches.entity.LineaPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LineaPagoRepository extends JpaRepository<LineaPago, Long> {

    Optional<LineaPago> findByUuidOperacionSwitch(String uuidOperacionSwitch);

    List<LineaPago> findByIdLote(Long idLote);

    List<LineaPago> findByIdLoteAndEstado(Long idLote, String estado);

    List<LineaPago> findByCuentaDestino(String cuentaDestino);

    @Query("SELECT l FROM LineaPago l WHERE l.idLote = :idLote AND l.secuencial = :secuencial")
    Optional<LineaPago> findByIdLoteAndSecuencial(@Param("idLote") Long idLote, @Param("secuencial") Integer secuencial);

    List<LineaPago> findByUuidDebitoCore(String uuidDebitoCore);

    List<LineaPago> findByUuidCreditoCore(String uuidCreditoCore);
}
