package com.banquito.switches.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "linea_pago", schema = "switch_banquito")
public class LineaPago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_linea", nullable = false)
    private Long idLinea;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_lote", nullable = false)
    private LotePago lotePago;

    @Column(name = "secuencial", nullable = false)
    private Integer secuencial;

    @Column(name = "identificacion_beneficiario", nullable = false, length = 20)
    private String identificacionBeneficiario;

    @Column(name = "nombre_beneficiario", nullable = false, length = 200)
    private String nombreBeneficiario;

    @Column(name = "cuenta_destino", nullable = false, length = 20)
    private String cuentaDestino;

    @Column(name = "monto", nullable = false, precision = 19, scale = 4)
    private BigDecimal monto;

    @Column(name = "concepto_referencia", length = 300)
    private String conceptoReferencia;

    @Column(name = "correo_notificacion", length = 200)
    private String correoNotificacion;

    @Column(name = "estado", nullable = false, length = 25)
    private String estado;

    @Column(name = "codigo_error", length = 50)
    private String codigoError;

    @Column(name = "mensaje_error", length = 300)
    private String mensajeError;

    @Column(name = "uuid_operacion_switch", nullable = false, unique = true)
    private String uuidOperacionSwitch;

    @Column(name = "uuid_debito_core")
    private String uuidDebitoCore;

    @Column(name = "uuid_credito_core")
    private String uuidCreditoCore;

    @Column(name = "uuid_grupo_core")
    private String uuidGrupoCore;

    @Column(name = "fecha_validacion")
    private LocalDateTime fechaValidacion;

    @Column(name = "fecha_envio_core")
    private LocalDateTime fechaEnvioCore;

    @Column(name = "fecha_respuesta_core")
    private LocalDateTime fechaRespuestaCore;

    @Column(name = "fecha_proceso")
    private LocalDateTime fechaProceso;

    public LineaPago() {
    }

    public LineaPago(Long idLinea) {
        this.idLinea = idLinea;
    }

    public Long getIdLinea() {
        return idLinea;
    }

    public void setIdLinea(Long idLinea) {
        this.idLinea = idLinea;
    }

    public LotePago getLotePago() {
        return lotePago;
    }

    public void setLotePago(LotePago lotePago) {
        this.lotePago = lotePago;
    }

    public Integer getSecuencial() {
        return secuencial;
    }

    public void setSecuencial(Integer secuencial) {
        this.secuencial = secuencial;
    }

    public String getIdentificacionBeneficiario() {
        return identificacionBeneficiario;
    }

    public void setIdentificacionBeneficiario(String identificacionBeneficiario) {
        this.identificacionBeneficiario = identificacionBeneficiario;
    }

    public String getNombreBeneficiario() {
        return nombreBeneficiario;
    }

    public void setNombreBeneficiario(String nombreBeneficiario) {
        this.nombreBeneficiario = nombreBeneficiario;
    }

    public String getCuentaDestino() {
        return cuentaDestino;
    }

    public void setCuentaDestino(String cuentaDestino) {
        this.cuentaDestino = cuentaDestino;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getConceptoReferencia() {
        return conceptoReferencia;
    }

    public void setConceptoReferencia(String conceptoReferencia) {
        this.conceptoReferencia = conceptoReferencia;
    }

    public String getCorreoNotificacion() {
        return correoNotificacion;
    }

    public void setCorreoNotificacion(String correoNotificacion) {
        this.correoNotificacion = correoNotificacion;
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

    public String getUuidOperacionSwitch() {
        return uuidOperacionSwitch;
    }

    public void setUuidOperacionSwitch(String uuidOperacionSwitch) {
        this.uuidOperacionSwitch = uuidOperacionSwitch;
    }

    public String getUuidDebitoCore() {
        return uuidDebitoCore;
    }

    public void setUuidDebitoCore(String uuidDebitoCore) {
        this.uuidDebitoCore = uuidDebitoCore;
    }

    public String getUuidCreditoCore() {
        return uuidCreditoCore;
    }

    public void setUuidCreditoCore(String uuidCreditoCore) {
        this.uuidCreditoCore = uuidCreditoCore;
    }

    public String getUuidGrupoCore() {
        return uuidGrupoCore;
    }

    public void setUuidGrupoCore(String uuidGrupoCore) {
        this.uuidGrupoCore = uuidGrupoCore;
    }

    public LocalDateTime getFechaValidacion() {
        return fechaValidacion;
    }

    public void setFechaValidacion(LocalDateTime fechaValidacion) {
        this.fechaValidacion = fechaValidacion;
    }

    public LocalDateTime getFechaEnvioCore() {
        return fechaEnvioCore;
    }

    public void setFechaEnvioCore(LocalDateTime fechaEnvioCore) {
        this.fechaEnvioCore = fechaEnvioCore;
    }

    public LocalDateTime getFechaRespuestaCore() {
        return fechaRespuestaCore;
    }

    public void setFechaRespuestaCore(LocalDateTime fechaRespuestaCore) {
        this.fechaRespuestaCore = fechaRespuestaCore;
    }

    public LocalDateTime getFechaProceso() {
        return fechaProceso;
    }

    public void setFechaProceso(LocalDateTime fechaProceso) {
        this.fechaProceso = fechaProceso;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LineaPago lineaPago = (LineaPago) o;
        return idLinea != null && idLinea.equals(lineaPago.idLinea);
    }

    @Override
    public int hashCode() {
        return idLinea != null ? idLinea.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "LineaPago{" +
                "idLinea=" + idLinea +
                ", secuencial=" + secuencial +
                ", identificacionBeneficiario='" + identificacionBeneficiario + '\'' +
                ", nombreBeneficiario='" + nombreBeneficiario + '\'' +
                ", cuentaDestino='" + cuentaDestino + '\'' +
                ", monto=" + monto +
                ", estado='" + estado + '\'' +
                '}';
    }
}
