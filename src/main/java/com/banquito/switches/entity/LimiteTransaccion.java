package com.banquito.switches.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "limite_transaccion", schema = "switch_banquito")
public class LimiteTransaccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_limite", nullable = false)
    private Integer idLimite;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_servicio", nullable = false, referencedColumnName = "codigo")
    private TipoServicio tipoServicio;

    @Column(name = "monto_minimo", nullable = false, precision = 19, scale = 4)
    private BigDecimal montoMinimo;

    @Column(name = "monto_maximo", nullable = false, precision = 19, scale = 4)
    private BigDecimal montoMaximo;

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

    public LimiteTransaccion() {
    }

    public LimiteTransaccion(Integer idLimite) {
        this.idLimite = idLimite;
    }

    public Integer getIdLimite() {
        return idLimite;
    }

    public void setIdLimite(Integer idLimite) {
        this.idLimite = idLimite;
    }

    public TipoServicio getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(TipoServicio tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public BigDecimal getMontoMinimo() {
        return montoMinimo;
    }

    public void setMontoMinimo(BigDecimal montoMinimo) {
        this.montoMinimo = montoMinimo;
    }

    public BigDecimal getMontoMaximo() {
        return montoMaximo;
    }

    public void setMontoMaximo(BigDecimal montoMaximo) {
        this.montoMaximo = montoMaximo;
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
        LimiteTransaccion that = (LimiteTransaccion) o;
        return idLimite != null && idLimite.equals(that.idLimite);
    }

    @Override
    public int hashCode() {
        return idLimite != null ? idLimite.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "LimiteTransaccion{" +
                "idLimite=" + idLimite +
                ", montoMinimo=" + montoMinimo +
                ", montoMaximo=" + montoMaximo +
                ", moneda='" + moneda + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
