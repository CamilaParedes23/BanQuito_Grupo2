package com.banquito.switches.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tarifa_servicio", schema = "switch_banquito")
public class TarifaServicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tarifa", nullable = false)
    private Integer idTarifa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_servicio", nullable = false, referencedColumnName = "codigo")
    private TipoServicio tipoServicio;

    @Column(name = "rango_desde", nullable = false)
    private Integer rangoDesde;

    @Column(name = "rango_hasta")
    private Integer rangoHasta;

    @Column(name = "tarifa_unitaria", nullable = false, precision = 10, scale = 4)
    private BigDecimal tarifaUnitaria;

    @Column(name = "moneda", nullable = false, length = 3)
    private String moneda;

    @Column(name = "vigente_desde", nullable = false)
    private LocalDate vigenteDesde;

    @Column(name = "vigente_hasta")
    private LocalDate vigenteHasta;

    @Column(name = "estado", nullable = false, length = 15)
    private String estado;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    public TarifaServicio() {
    }

    public TarifaServicio(Integer idTarifa) {
        this.idTarifa = idTarifa;
    }

    public Integer getIdTarifa() {
        return idTarifa;
    }

    public void setIdTarifa(Integer idTarifa) {
        this.idTarifa = idTarifa;
    }

    public TipoServicio getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(TipoServicio tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public Integer getRangoDesde() {
        return rangoDesde;
    }

    public void setRangoDesde(Integer rangoDesde) {
        this.rangoDesde = rangoDesde;
    }

    public Integer getRangoHasta() {
        return rangoHasta;
    }

    public void setRangoHasta(Integer rangoHasta) {
        this.rangoHasta = rangoHasta;
    }

    public BigDecimal getTarifaUnitaria() {
        return tarifaUnitaria;
    }

    public void setTarifaUnitaria(BigDecimal tarifaUnitaria) {
        this.tarifaUnitaria = tarifaUnitaria;
    }

    public String getMoneda() {
        return moneda;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }

    public LocalDate getVigenteDesde() {
        return vigenteDesde;
    }

    public void setVigenteDesde(LocalDate vigenteDesde) {
        this.vigenteDesde = vigenteDesde;
    }

    public LocalDate getVigenteHasta() {
        return vigenteHasta;
    }

    public void setVigenteHasta(LocalDate vigenteHasta) {
        this.vigenteHasta = vigenteHasta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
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
        TarifaServicio that = (TarifaServicio) o;
        return idTarifa != null && idTarifa.equals(that.idTarifa);
    }

    @Override
    public int hashCode() {
        return idTarifa != null ? idTarifa.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "TarifaServicio{" +
                "idTarifa=" + idTarifa +
                ", rangoDesde=" + rangoDesde +
                ", rangoHasta=" + rangoHasta +
                ", tarifaUnitaria=" + tarifaUnitaria +
                ", moneda='" + moneda + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
