package com.banquito.core.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "TRANSACCION_INSTITUCIONAL")
public class TransaccionInstitucional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUENTA_INSTITUCIONAL_ID", nullable = false)
    private CuentaInstitucional cuentaInstitucional;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SUBTIPO_TRANSACCION_ID", nullable = false)
    private SubtipoTransaccion subtipoTransaccion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USUARIO_CORE_ID")
    private UsuarioCore usuarioCore;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CREDENCIAL_WEB_ID")
    private CredencialWeb credencialWeb;

    @Column(name = "UUID_TRANSACCION", nullable = false, length = 36)
    private String uuidTransaccion;

    @Column(name = "UUID_GRUPO_OPERACION", length = 36)
    private String uuidGrupoOperacion;

    @Column(name = "FECHA_NEGOCIO", nullable = false)
    private LocalDate fechaNegocio;

    @Column(name = "TIPO_MOVIMIENTO", nullable = false, length = 15)
    private String tipoMovimiento;

    @Column(name = "MONTO", nullable = false, precision = 19, scale = 4)
    private BigDecimal monto;

    @Column(name = "SALDO_RESULTANTE", nullable = false, precision = 19, scale = 4)
    private BigDecimal saldoResultante;

    @Column(name = "ESTADO", nullable = false, length = 15)
    private String estado;

    @Column(name = "CANAL_ORIGEN", nullable = false, length = 20)
    private String canalOrigen;

    @Column(name = "REFERENCIA_EXTERNA", length = 100)
    private String referenciaExterna;

    @Column(name = "DESCRIPCION", length = 500)
    private String descripcion;

    @Column(name = "FECHA_TRANSACCION", nullable = false)
    private LocalDateTime fechaTransaccion;

    public TransaccionInstitucional() {
    }

    public TransaccionInstitucional(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CuentaInstitucional getCuentaInstitucional() {
        return cuentaInstitucional;
    }

    public void setCuentaInstitucional(CuentaInstitucional cuentaInstitucional) {
        this.cuentaInstitucional = cuentaInstitucional;
    }

    public SubtipoTransaccion getSubtipoTransaccion() {
        return subtipoTransaccion;
    }

    public void setSubtipoTransaccion(SubtipoTransaccion subtipoTransaccion) {
        this.subtipoTransaccion = subtipoTransaccion;
    }

    public UsuarioCore getUsuarioCore() {
        return usuarioCore;
    }

    public void setUsuarioCore(UsuarioCore usuarioCore) {
        this.usuarioCore = usuarioCore;
    }

    public CredencialWeb getCredencialWeb() {
        return credencialWeb;
    }

    public void setCredencialWeb(CredencialWeb credencialWeb) {
        this.credencialWeb = credencialWeb;
    }

    public String getUuidTransaccion() {
        return uuidTransaccion;
    }

    public void setUuidTransaccion(String uuidTransaccion) {
        this.uuidTransaccion = uuidTransaccion;
    }

    public String getUuidGrupoOperacion() {
        return uuidGrupoOperacion;
    }

    public void setUuidGrupoOperacion(String uuidGrupoOperacion) {
        this.uuidGrupoOperacion = uuidGrupoOperacion;
    }

    public LocalDate getFechaNegocio() {
        return fechaNegocio;
    }

    public void setFechaNegocio(LocalDate fechaNegocio) {
        this.fechaNegocio = fechaNegocio;
    }

    public String getTipoMovimiento() {
        return tipoMovimiento;
    }

    public void setTipoMovimiento(String tipoMovimiento) {
        this.tipoMovimiento = tipoMovimiento;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public BigDecimal getSaldoResultante() {
        return saldoResultante;
    }

    public void setSaldoResultante(BigDecimal saldoResultante) {
        this.saldoResultante = saldoResultante;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCanalOrigen() {
        return canalOrigen;
    }

    public void setCanalOrigen(String canalOrigen) {
        this.canalOrigen = canalOrigen;
    }

    public String getReferenciaExterna() {
        return referenciaExterna;
    }

    public void setReferenciaExterna(String referenciaExterna) {
        this.referenciaExterna = referenciaExterna;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDateTime getFechaTransaccion() {
        return fechaTransaccion;
    }

    public void setFechaTransaccion(LocalDateTime fechaTransaccion) {
        this.fechaTransaccion = fechaTransaccion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TransaccionInstitucional that = (TransaccionInstitucional) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "TransaccionInstitucional{" +
                "id=" + id +
                ", uuidTransaccion='" + uuidTransaccion + '\'' +
                ", fechaNegocio=" + fechaNegocio +
                ", tipoMovimiento='" + tipoMovimiento + '\'' +
                ", monto=" + monto +
                ", estado='" + estado + '\'' +
                ", canalOrigen='" + canalOrigen + '\'' +
                '}';
    }
}
