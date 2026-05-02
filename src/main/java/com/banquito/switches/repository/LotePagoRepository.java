package com.banquito.switches.repository;

import com.banquito.switches.entity.LotePago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface LotePagoRepository extends JpaRepository<LotePago, Long> {

    Optional<LotePago> findByUuidLote(String uuidLote);

    Optional<LotePago> findByClaveIdempotencia(String claveIdempotencia);

    List<LotePago> findByRucEmpresaAndEstado(String rucEmpresa, String estado);

    List<LotePago> findByEstado(String estado);

    @Query("SELECT l FROM LotePago l WHERE l.rucEmpresa = :rucEmpresa AND l.nombreArchivo = :nombreArchivo AND l.hashArchivo = :hashArchivo AND l.fechaRecepcion >= :fechaDesde")
    List<LotePago> findPossibleDuplicates(@Param("rucEmpresa") String rucEmpresa, 
                                         @Param("nombreArchivo") String nombreArchivo, 
                                         @Param("hashArchivo") String hashArchivo, 
                                         @Param("fechaDesde") LocalDateTime fechaDesde);

    List<LotePago> findByCanalIngresoAndEstado(String canalIngreso, String estado);
}
