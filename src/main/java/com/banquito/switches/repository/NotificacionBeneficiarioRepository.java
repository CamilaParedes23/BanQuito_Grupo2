package com.banquito.switches.repository;

import com.banquito.switches.entity.NotificacionBeneficiario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NotificacionBeneficiarioRepository extends JpaRepository<NotificacionBeneficiario, Long> {

    List<NotificacionBeneficiario> findByIdLineaId(Long idLinea);

    List<NotificacionBeneficiario> findByEstadoEnvio(String estadoEnvio);

    @Query("SELECT n FROM NotificacionBeneficiario n WHERE n.estadoEnvio = 'PENDIENTE' AND n.proximoReintentoEn <= :fecha ORDER BY n.proximoReintentoEn ASC")
    List<NotificacionBeneficiario> findPendientesParaReintento(@Param("fecha") LocalDateTime fecha);

    List<NotificacionBeneficiario> findByCorreoDestino(String correoDestino);

    List<NotificacionBeneficiario> findByTipoNotificacion(String tipoNotificacion);
}
