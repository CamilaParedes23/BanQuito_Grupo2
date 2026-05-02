package com.banquito.switches.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "cola_procesamiento", schema = "switch_banquito")
public class ColaProcesamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cola", nullable = false)
    private Long idCola;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_lote", nullable = false, unique = true)
    private LotePago lotePago;

    @Column(name = "fecha_habil_programada", nullable = false)
    private LocalDate fechaHabilProgramada;

    @Column(name = "fecha_encolado", nullable = false)
    private LocalDateTime fechaEncolado;

    @Column(name = "fecha_programada_proceso", nullable = false)
    private LocalDateTime fechaProgramadaProceso;

    @Column(name = "estado_cola", nullable = false, length = 20)
    private String estadoCola;

    @Column(name = "prioridad", nullable = false)
    private Integer prioridad;

    @Column(name = "intentos", nullable = false)
    private Integer intentos;

    @Column(name = "max_intentos", nullable = false)
    private Integer maxIntentos;

    @Column(name = "tomado_por", length = 100)
    private String tomadoPor;

    @Column(name = "tomado_en")
    private LocalDateTime tomadoEn;

    @Column(name = "proximo_reintento_en")
    private LocalDateTime proximoReintentoEn;

    @Column(name = "ultimo_error", length = 500)
    private String ultimoError;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    public ColaProcesamiento() {
    }

    public ColaProcesamiento(Long idCola) {
        this.idCola = idCola;
    }

    public Long getIdCola() {
        return idCola;
    }

    public void setIdCola(Long idCola) {
        this.idCola = idCola;
    }

    public LotePago getLotePago() {
        return lotePago;
    }

    public void setLotePago(LotePago lotePago) {
        this.lotePago = lotePago;
    }

    public LocalDate getFechaHabilProgramada() {
        return fechaHabilProgramada;
    }

    public void setFechaHabilProgramada(LocalDate fechaHabilProgramada) {
        this.fechaHabilProgramada = fechaHabilProgramada;
    }

    public LocalDateTime getFechaEncolado() {
        return fechaEncolado;
    }

    public void setFechaEncolado(LocalDateTime fechaEncolado) {
        this.fechaEncolado = fechaEncolado;
    }

    public LocalDateTime getFechaProgramadaProceso() {
        return fechaProgramadaProceso;
    }

    public void setFechaProgramadaProceso(LocalDateTime fechaProgramadaProceso) {
        this.fechaProgramadaProceso = fechaProgramadaProceso;
    }

    public String getEstadoCola() {
        return estadoCola;
    }

    public void setEstadoCola(String estadoCola) {
        this.estadoCola = estadoCola;
    }

    public Integer getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(Integer prioridad) {
        this.prioridad = prioridad;
    }

    public Integer getIntentos() {
        return intentos;
    }

    public void setIntentos(Integer intentos) {
        this.intentos = intentos;
    }

    public Integer getMaxIntentos() {
        return maxIntentos;
    }

    public void setMaxIntentos(Integer maxIntentos) {
        this.maxIntentos = maxIntentos;
    }

    public String getTomadoPor() {
        return tomadoPor;
    }

    public void setTomadoPor(String tomadoPor) {
        this.tomadoPor = tomadoPor;
    }

    public LocalDateTime getTomadoEn() {
        return tomadoEn;
    }

    public void setTomadoEn(LocalDateTime tomadoEn) {
        this.tomadoEn = tomadoEn;
    }

    public LocalDateTime getProximoReintentoEn() {
        return proximoReintentoEn;
    }

    public void setProximoReintentoEn(LocalDateTime proximoReintentoEn) {
        this.proximoReintentoEn = proximoReintentoEn;
    }

    public String getUltimoError() {
        return ultimoError;
    }

    public void setUltimoError(String ultimoError) {
        this.ultimoError = ultimoError;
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
        ColaProcesamiento that = (ColaProcesamiento) o;
        return idCola != null && idCola.equals(that.idCola);
    }

    @Override
    public int hashCode() {
        return idCola != null ? idCola.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "ColaProcesamiento{" +
                "idCola=" + idCola +
                ", estadoCola='" + estadoCola + '\'' +
                ", prioridad=" + prioridad +
                ", intentos=" + intentos +
                ", fechaProgramadaProceso=" + fechaProgramadaProceso +
                '}';
    }
}
