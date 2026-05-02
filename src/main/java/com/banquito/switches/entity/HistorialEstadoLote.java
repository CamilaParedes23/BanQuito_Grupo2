package com.banquito.switches.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "historial_estado_lote", schema = "switch_banquito")
public class HistorialEstadoLote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_historial", nullable = false)
    private Long idHistorial;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_lote", nullable = false)
    private LotePago lotePago;

    @Column(name = "estado_anterior", length = 25)
    private String estadoAnterior;

    @Column(name = "estado_nuevo", nullable = false, length = 25)
    private String estadoNuevo;

    @Column(name = "motivo", length = 500)
    private String motivo;

    @Column(name = "cambiado_por", length = 100)
    private String cambiadoPor;

    @Column(name = "fecha_cambio", nullable = false)
    private LocalDateTime fechaCambio;

    public HistorialEstadoLote() {
    }

    public HistorialEstadoLote(Long idHistorial) {
        this.idHistorial = idHistorial;
    }

    public Long getIdHistorial() {
        return idHistorial;
    }

    public void setIdHistorial(Long idHistorial) {
        this.idHistorial = idHistorial;
    }

    public LotePago getLotePago() {
        return lotePago;
    }

    public void setLotePago(LotePago lotePago) {
        this.lotePago = lotePago;
    }

    public String getEstadoAnterior() {
        return estadoAnterior;
    }

    public void setEstadoAnterior(String estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
    }

    public String getEstadoNuevo() {
        return estadoNuevo;
    }

    public void setEstadoNuevo(String estadoNuevo) {
        this.estadoNuevo = estadoNuevo;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getCambiadoPor() {
        return cambiadoPor;
    }

    public void setCambiadoPor(String cambiadoPor) {
        this.cambiadoPor = cambiadoPor;
    }

    public LocalDateTime getFechaCambio() {
        return fechaCambio;
    }

    public void setFechaCambio(LocalDateTime fechaCambio) {
        this.fechaCambio = fechaCambio;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        HistorialEstadoLote that = (HistorialEstadoLote) o;
        return idHistorial != null && idHistorial.equals(that.idHistorial);
    }

    @Override
    public int hashCode() {
        return idHistorial != null ? idHistorial.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "HistorialEstadoLote{" +
                "idHistorial=" + idHistorial +
                ", estadoAnterior='" + estadoAnterior + '\'' +
                ", estadoNuevo='" + estadoNuevo + '\'' +
                ", fechaCambio=" + fechaCambio +
                '}';
    }
}
