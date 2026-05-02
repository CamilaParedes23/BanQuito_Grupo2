package com.banquito.switches.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notificacion_beneficiario", schema = "switch_banquito")
public class NotificacionBeneficiario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_notificacion", nullable = false)
    private Long idNotificacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_linea", nullable = false)
    private LineaPago lineaPago;

    @Column(name = "correo_destino", nullable = false, length = 200)
    private String correoDestino;

    @Column(name = "tipo_notificacion", nullable = false, length = 25)
    private String tipoNotificacion;

    @Column(name = "asunto", length = 200)
    private String asunto;

    @Column(name = "contenido", columnDefinition = "JSONB")
    private String contenido;

    @Column(name = "estado_envio", nullable = false, length = 15)
    private String estadoEnvio;

    @Column(name = "fecha_envio")
    private LocalDateTime fechaEnvio;

    @Column(name = "error_envio", length = 300)
    private String errorEnvio;

    @Column(name = "reintentos", nullable = false)
    private Integer reintentos;

    @Column(name = "proximo_reintento_en")
    private LocalDateTime proximoReintentoEn;

    public NotificacionBeneficiario() {
    }

    public NotificacionBeneficiario(Long idNotificacion) {
        this.idNotificacion = idNotificacion;
    }

    public Long getIdNotificacion() {
        return idNotificacion;
    }

    public void setIdNotificacion(Long idNotificacion) {
        this.idNotificacion = idNotificacion;
    }

    public LineaPago getLineaPago() {
        return lineaPago;
    }

    public void setLineaPago(LineaPago lineaPago) {
        this.lineaPago = lineaPago;
    }

    public String getCorreoDestino() {
        return correoDestino;
    }

    public void setCorreoDestino(String correoDestino) {
        this.correoDestino = correoDestino;
    }

    public String getTipoNotificacion() {
        return tipoNotificacion;
    }

    public void setTipoNotificacion(String tipoNotificacion) {
        this.tipoNotificacion = tipoNotificacion;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getEstadoEnvio() {
        return estadoEnvio;
    }

    public void setEstadoEnvio(String estadoEnvio) {
        this.estadoEnvio = estadoEnvio;
    }

    public LocalDateTime getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(LocalDateTime fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public String getErrorEnvio() {
        return errorEnvio;
    }

    public void setErrorEnvio(String errorEnvio) {
        this.errorEnvio = errorEnvio;
    }

    public Integer getReintentos() {
        return reintentos;
    }

    public void setReintentos(Integer reintentos) {
        this.reintentos = reintentos;
    }

    public LocalDateTime getProximoReintentoEn() {
        return proximoReintentoEn;
    }

    public void setProximoReintentoEn(LocalDateTime proximoReintentoEn) {
        this.proximoReintentoEn = proximoReintentoEn;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NotificacionBeneficiario that = (NotificacionBeneficiario) o;
        return idNotificacion != null && idNotificacion.equals(that.idNotificacion);
    }

    @Override
    public int hashCode() {
        return idNotificacion != null ? idNotificacion.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "NotificacionBeneficiario{" +
                "idNotificacion=" + idNotificacion +
                ", correoDestino='" + correoDestino + '\'' +
                ", tipoNotificacion='" + tipoNotificacion + '\'' +
                ", estadoEnvio='" + estadoEnvio + '\'' +
                ", reintentos=" + reintentos +
                '}';
    }
}
