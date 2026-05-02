package com.banquito.switches.repository;

import com.banquito.switches.entity.IntentoProcesamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IntentoProcesamientoRepository extends JpaRepository<IntentoProcesamiento, Long> {

    List<IntentoProcesamiento> findByIdColaId(Long idCola);

    @Query("SELECT i FROM IntentoProcesamiento i WHERE i.colaProcesamiento.id = :idCola ORDER BY i.numeroIntento DESC")
    List<IntentoProcesamiento> findByIdColaOrderByNumeroIntentoDesc(@Param("idCola") Long idCola);

    @Query("SELECT i FROM IntentoProcesamiento i WHERE i.colaProcesamiento.id = :idCola AND i.numeroIntento = :numeroIntento")
    IntentoProcesamiento findByIdColaAndNumeroIntento(@Param("idCola") Long idCola, @Param("numeroIntento") Integer numeroIntento);

    List<IntentoProcesamiento> findByEstado(String estado);
}
