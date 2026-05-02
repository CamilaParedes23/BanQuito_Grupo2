package com.banquito.core.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "FERIADO")
public class Feriado {

    @Id
    @Column(name = "FECHA_FERIADO", nullable = false)
    private LocalDate fechaFeriado;

    @Column(name = "NOMBRE", nullable = false, length = 100)
    private String nombre;

    @Column(name = "ES_FIN_SEMANA", nullable = false)
    private Boolean esFinSemana;

    @Column(name = "ESTADO", nullable = false, length = 15)
    private String estado;

    @Column(name = "FECHA_CREACION", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    public Feriado() {
    }

    public Feriado(LocalDate fechaFeriado) {
        this.fechaFeriado = fechaFeriado;
    }

    public LocalDate getFechaFeriado() {
        return fechaFeriado;
    }

    public void setFechaFeriado(LocalDate fechaFeriado) {
        this.fechaFeriado = fechaFeriado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getEsFinSemana() {
        return esFinSemana;
    }

    public void setEsFinSemana(Boolean esFinSemana) {
        this.esFinSemana = esFinSemana;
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
        Feriado feriado = (Feriado) o;
        return fechaFeriado != null && fechaFeriado.equals(feriado.fechaFeriado);
    }

    @Override
    public int hashCode() {
        return fechaFeriado != null ? fechaFeriado.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "Feriado{" +
                "fechaFeriado=" + fechaFeriado +
                ", nombre='" + nombre + '\'' +
                ", esFinSemana=" + esFinSemana +
                ", estado='" + estado + '\'' +
                '}';
    }
}
