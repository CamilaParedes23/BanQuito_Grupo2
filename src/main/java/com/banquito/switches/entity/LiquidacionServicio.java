package com.banquito.switches.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "liquidacion_servicio", schema = "switch_banquito")
public class LiquidacionServicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_liquidacion", nullable = false)
    private Long idLiquidacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_lote", nullable = false)
    private LotePago lotePago;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tarifa_aplicada", nullable = false)
    private TarifaServicio tarifaServicio;

    @Column(name = "transacciones_exitosas", nullable = false)
    private Integer transaccionesExitosas;

    @Column(name = "transacciones_fallidas", nullable = false)
    private Integer transaccionesFallidas;

    @Column(name = "tarifa_unitaria_aplicada", nullable = false, precision = 10, scale = 4)
    private BigDecimal tarifaUnitariaAplicada;

    @Column(name = "iva_porcentaje_aplicado", nullable = false, precision = 5, scale = 4)
    private BigDecimal ivaPorcentajeAplicado;

    @Column(name = "subtotal_comision", nullable = false, precision = 19, scale = 4)
    private BigDecimal subtotalComision;

    @Column(name = "monto_iva", nullable = false, precision = 19, scale = 4)
    private BigDecimal montoIva;

    @Column(name = "total_debitado", nullable = false, precision = 19, scale = 4)
    private BigDecimal totalDebitado;

    @Column(name = "estado_debito", nullable = false, length = 20)
    private String estadoDebito;

    @Column(name = "permite_sobregiro", nullable = false)
    private Boolean permiteSobregiro;

    @Column(name = "fecha_liquidacion")
    private LocalDateTime fechaLiquidacion;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    public LiquidacionServicio() {
    }

    public LiquidacionServicio(Long idLiquidacion) {
        this.idLiquidacion = idLiquidacion;
    }

    public Long getIdLiquidacion() {
        return idLiquidacion;
    }

    public void setIdLiquidacion(Long idLiquidacion) {
        this.idLiquidacion = idLiquidacion;
    }

    public LotePago getLotePago() {
        return lotePago;
    }

    public void setLotePago(LotePago lotePago) {
        this.lotePago = lotePago;
    }

    public TarifaServicio getTarifaServicio() {
        return tarifaServicio;
    }

    public void setTarifaServicio(TarifaServicio tarifaServicio) {
        this.tarifaServicio = tarifaServicio;
    }

    public Integer getTransaccionesExitosas() {
        return transaccionesExitosas;
    }

    public void setTransaccionesExitosas(Integer transaccionesExitosas) {
        this.transaccionesExitosas = transaccionesExitosas;
    }

    public Integer getTransaccionesFallidas() {
        return transaccionesFallidas;
    }

    public void setTransaccionesFallidas(Integer transaccionesFallidas) {
        this.transaccionesFallidas = transaccionesFallidas;
    }

    public BigDecimal getTarifaUnitariaAplicada() {
        return tarifaUnitariaAplicada;
    }

    public void setTarifaUnitariaAplicada(BigDecimal tarifaUnitariaAplicada) {
        this.tarifaUnitariaAplicada = tarifaUnitariaAplicada;
    }

    public BigDecimal getIvaPorcentajeAplicado() {
        return ivaPorcentajeAplicado;
    }

    public void setIvaPorcentajeAplicado(BigDecimal ivaPorcentajeAplicado) {
        this.ivaPorcentajeAplicado = ivaPorcentajeAplicado;
    }

    public BigDecimal getSubtotalComision() {
        return subtotalComision;
    }

    public void setSubtotalComision(BigDecimal subtotalComision) {
        this.subtotalComision = subtotalComision;
    }

    public BigDecimal getMontoIva() {
        return montoIva;
    }

    public void setMontoIva(BigDecimal montoIva) {
        this.montoIva = montoIva;
    }

    public BigDecimal getTotalDebitado() {
        return totalDebitado;
    }

    public void setTotalDebitado(BigDecimal totalDebitado) {
        this.totalDebitado = totalDebitado;
    }

    public String getEstadoDebito() {
        return estadoDebito;
    }

    public void setEstadoDebito(String estadoDebito) {
        this.estadoDebito = estadoDebito;
    }

    public Boolean getPermiteSobregiro() {
        return permiteSobregiro;
    }

    public void setPermiteSobregiro(Boolean permiteSobregiro) {
        this.permiteSobregiro = permiteSobregiro;
    }

    public LocalDateTime getFechaLiquidacion() {
        return fechaLiquidacion;
    }

    public void setFechaLiquidacion(LocalDateTime fechaLiquidacion) {
        this.fechaLiquidacion = fechaLiquidacion;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LiquidacionServicio that = (LiquidacionServicio) o;
        return idLiquidacion != null && idLiquidacion.equals(that.idLiquidacion);
    }

    @Override
    public int hashCode() {
        return idLiquidacion != null ? idLiquidacion.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "LiquidacionServicio{" +
                "idLiquidacion=" + idLiquidacion +
                ", transaccionesExitosas=" + transaccionesExitosas +
                ", transaccionesFallidas=" + transaccionesFallidas +
                ", tarifaUnitariaAplicada=" + tarifaUnitariaAplicada +
                ", subtotalComision=" + subtotalComision +
                ", totalDebitado=" + totalDebitado +
                ", estadoDebito='" + estadoDebito + '\'' +
                '}';
    }
}
