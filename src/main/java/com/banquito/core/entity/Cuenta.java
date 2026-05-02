package com.banquito.core.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "CUENTA")
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CLIENTE_ID", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SUCURSAL_ID", nullable = false)
    private Sucursal sucursal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SUBTIPO_CUENTA_ID", nullable = false)
    private SubtipoCuenta subtipoCuenta;

    @Column(name = "NUMERO_CUENTA", nullable = false, length = 20)
    private String numeroCuenta;

    @Column(name = "ESTADO", nullable = false, length = 15)
    private String estado;

    @Column(name = "SALDO_CONTABLE", nullable = false, precision = 19, scale = 4)
    private BigDecimal saldoContable;

    @Column(name = "SALDO_DISPONIBLE", nullable = false, precision = 19, scale = 4)
    private BigDecimal saldoDisponible;

    @Column(name = "PERMITE_SOBREGIRO", nullable = false)
    private Boolean permiteSobregiro;

    @Column(name = "LIMITE_SOBREGIRO", nullable = false, precision = 19, scale = 4)
    private BigDecimal limiteSobregiro;

    @Column(name = "ES_FAVORITA_PAGOS", nullable = false)
    private Boolean esFavoritaPagos;

    @Column(name = "FECHA_APERTURA", nullable = false, updatable = false)
    private LocalDateTime fechaApertura;

    @Column(name = "FECHA_ULTIMO_MOVIMIENTO")
    private LocalDateTime fechaUltimoMovimiento;

    @Column(name = "FECHA_ACTUALIZACION", nullable = false)
    private LocalDateTime fechaActualizacion;

    public Cuenta() {
    }

    public Cuenta(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Sucursal getSucursal() {
        return sucursal;
    }

    public void setSucursal(Sucursal sucursal) {
        this.sucursal = sucursal;
    }

    public SubtipoCuenta getSubtipoCuenta() {
        return subtipoCuenta;
    }

    public void setSubtipoCuenta(SubtipoCuenta subtipoCuenta) {
        this.subtipoCuenta = subtipoCuenta;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public BigDecimal getSaldoContable() {
        return saldoContable;
    }

    public void setSaldoContable(BigDecimal saldoContable) {
        this.saldoContable = saldoContable;
    }

    public BigDecimal getSaldoDisponible() {
        return saldoDisponible;
    }

    public void setSaldoDisponible(BigDecimal saldoDisponible) {
        this.saldoDisponible = saldoDisponible;
    }

    public Boolean getPermiteSobregiro() {
        return permiteSobregiro;
    }

    public void setPermiteSobregiro(Boolean permiteSobregiro) {
        this.permiteSobregiro = permiteSobregiro;
    }

    public BigDecimal getLimiteSobregiro() {
        return limiteSobregiro;
    }

    public void setLimiteSobregiro(BigDecimal limiteSobregiro) {
        this.limiteSobregiro = limiteSobregiro;
    }

    public Boolean getEsFavoritaPagos() {
        return esFavoritaPagos;
    }

    public void setEsFavoritaPagos(Boolean esFavoritaPagos) {
        this.esFavoritaPagos = esFavoritaPagos;
    }

    public LocalDateTime getFechaApertura() {
        return fechaApertura;
    }

    public void setFechaApertura(LocalDateTime fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public LocalDateTime getFechaUltimoMovimiento() {
        return fechaUltimoMovimiento;
    }

    public void setFechaUltimoMovimiento(LocalDateTime fechaUltimoMovimiento) {
        this.fechaUltimoMovimiento = fechaUltimoMovimiento;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cuenta cuenta = (Cuenta) o;
        return id != null && id.equals(cuenta.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "Cuenta{" +
                "id=" + id +
                ", numeroCuenta='" + numeroCuenta + '\'' +
                ", estado='" + estado + '\'' +
                ", saldoContable=" + saldoContable +
                ", saldoDisponible=" + saldoDisponible +
                '}';
    }
}
