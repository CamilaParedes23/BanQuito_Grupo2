package com.banquito.switches.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "detalle_liquidacion", schema = "switch_banquito")
public class DetalleLiquidacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle", nullable = false)
    private Long idDetalle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_liquidacion", nullable = false)
    private LiquidacionServicio liquidacionServicio;

    @Column(name = "concepto", nullable = false, length = 30)
    private String concepto;

    @Column(name = "monto", nullable = false, precision = 19, scale = 4)
    private BigDecimal monto;

    @Column(name = "uuid_transaccion_core", length = 36)
    private String uuidTransaccionCore;

    @Column(name = "cuenta_origen_core", length = 20)
    private String cuentaOrigenCore;

    @Column(name = "cuenta_destino_core", length = 20)
    private String cuentaDestinoCore;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    public DetalleLiquidacion() {
    }

    public DetalleLiquidacion(Long idDetalle) {
        this.idDetalle = idDetalle;
    }

    public Long getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(Long idDetalle) {
        this.idDetalle = idDetalle;
    }

    public LiquidacionServicio getLiquidacionServicio() {
        return liquidacionServicio;
    }

    public void setLiquidacionServicio(LiquidacionServicio liquidacionServicio) {
        this.liquidacionServicio = liquidacionServicio;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getUuidTransaccionCore() {
        return uuidTransaccionCore;
    }

    public void setUuidTransaccionCore(String uuidTransaccionCore) {
        this.uuidTransaccionCore = uuidTransaccionCore;
    }

    public String getCuentaOrigenCore() {
        return cuentaOrigenCore;
    }

    public void setCuentaOrigenCore(String cuentaOrigenCore) {
        this.cuentaOrigenCore = cuentaOrigenCore;
    }

    public String getCuentaDestinoCore() {
        return cuentaDestinoCore;
    }

    public void setCuentaDestinoCore(String cuentaDestinoCore) {
        this.cuentaDestinoCore = cuentaDestinoCore;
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
        DetalleLiquidacion that = (DetalleLiquidacion) o;
        return idDetalle != null && idDetalle.equals(that.idDetalle);
    }

    @Override
    public int hashCode() {
        return idDetalle != null ? idDetalle.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "DetalleLiquidacion{" +
                "idDetalle=" + idDetalle +
                ", concepto='" + concepto + '\'' +
                ", monto=" + monto +
                ", uuidTransaccionCore='" + uuidTransaccionCore + '\'' +
                '}';
    }
}
