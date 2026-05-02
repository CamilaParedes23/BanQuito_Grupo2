package com.banquito.switches.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "intento_procesamiento", schema = "switch_banquito")
public class IntentoProcesamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_intento", nullable = false)
    private Long idIntento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cola", nullable = false)
    private ColaProcesamiento colaProcesamiento;

    @Column(name = "numero_intento", nullable = false)
    private Integer numeroIntento;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDateTime fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDateTime fechaFin;

    @Column(name = "estado", nullable = false, length = 20)
    private String estado;

    @Column(name = "codigo_error", length = 50)
    private String codigoError;

    @Column(name = "mensaje_error", length = 500)
    private String mensajeError;

    @Column(name = "solicitud_core", columnDefinition = "JSONB")
    private String solicitudCore;

    @Column(name = "respuesta_core", columnDefinition = "JSONB")
    private String respuestaCore;

    public IntentoProcesamiento() {
    }

    public IntentoProcesamiento(Long idIntento) {
        this.idIntento = idIntento;
    }

    public Long getIdIntento() {
        return idIntento;
    }

    public void setIdIntento(Long idIntento) {
        this.idIntento = idIntento;
    }

    public ColaProcesamiento getColaProcesamiento() {
        return colaProcesamiento;
    }

    public void setColaProcesamiento(ColaProcesamiento colaProcesamiento) {
        this.colaProcesamiento = colaProcesamiento;
    }

    public Integer getNumeroIntento() {
        return numeroIntento;
    }

    public void setNumeroIntento(Integer numeroIntento) {
        this.numeroIntento = numeroIntento;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCodigoError() {
        return codigoError;
    }

    public void setCodigoError(String codigoError) {
        this.codigoError = codigoError;
    }

    public String getMensajeError() {
        return mensajeError;
    }

    public void setMensajeError(String mensajeError) {
        this.mensajeError = mensajeError;
    }

    public String getSolicitudCore() {
        return solicitudCore;
    }

    public void setSolicitudCore(String solicitudCore) {
        this.solicitudCore = solicitudCore;
    }

    public String getRespuestaCore() {
        return respuestaCore;
    }

    public void setRespuestaCore(String respuestaCore) {
        this.respuestaCore = respuestaCore;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IntentoProcesamiento that = (IntentoProcesamiento) o;
        return idIntento != null && idIntento.equals(that.idIntento);
    }

    @Override
    public int hashCode() {
        return idIntento != null ? idIntento.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "IntentoProcesamiento{" +
                "idIntento=" + idIntento +
                ", numeroIntento=" + numeroIntento +
                ", estado='" + estado + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                '}';
    }
}
