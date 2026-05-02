package ec.edu.espe.core.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "FERIADO")
public class Feriado {

    @Id
    @Column(name = "FECHA_FERIADO")
    private LocalDate fechaFeriado;

    @Column(name = "NOMBRE", nullable = false, length = 100)
    private String nombre;

    @Column(name = "ES_FIN_SEMANA", nullable = false)
    private Boolean esFinSemana;

    @Column(name = "ESTADO", nullable = false, length = 15)
    private String estado;

    @Column(name = "FECHA_CREACION", nullable = false)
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
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Feriado feriado)) {
            return false;
        }
        return fechaFeriado != null && Objects.equals(fechaFeriado, feriado.fechaFeriado);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(fechaFeriado);
    }

    @Override
    public String toString() {
        return "Feriado{fechaFeriado=" + fechaFeriado + ", nombre='" + nombre + "'}";
    }
}
