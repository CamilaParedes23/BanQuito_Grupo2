package com.banquito.core.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "BLOQUEO_CUENTA")
public class BloqueoCuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUENTA_ID", nullable = false)
    private Cuenta cuenta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USUARIO_CORE_ID", nullable = false)
    private UsuarioCore usuarioCore;

    @Column(name = "MONTO_BLOQUEADO", nullable = false, precision = 19, scale = 4)
    private BigDecimal montoBloqueado;

    @Column(name = "MOTIVO", nullable = false, length = 100)
    private String motivo;

    @Column(name = "AUTORIDAD_ORDENANTE", length = 200)
    private String autoridadOrdenante;

    @Column(name = "ESTADO", nullable = false, length = 15)
    private String estado;

    @Column(name = "FECHA_BLOQUEO", nullable = false, updatable = false)
    private LocalDateTime fechaBloqueo;

    @Column(name = "FECHA_LIBERACION")
    private LocalDateTime fechaLiberacion;

    @Column(name = "OBSERVACIONES", length = 300)
    private String observaciones;

    public BloqueoCuenta() {
    }

    public BloqueoCuenta(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Cuenta getCuenta() {
        return cuenta;
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public UsuarioCore getUsuarioCore() {
        return usuarioCore;
    }

    public void setUsuarioCore(UsuarioCore usuarioCore) {
        this.usuarioCore = usuarioCore;
    }

    public BigDecimal getMontoBloqueado() {
        return montoBloqueado;
    }

    public void setMontoBloqueado(BigDecimal montoBloqueado) {
        this.montoBloqueado = montoBloqueado;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getAutoridadOrdenante() {
        return autoridadOrdenante;
    }

    public void setAutoridadOrdenante(String autoridadOrdenante) {
        this.autoridadOrdenante = autoridadOrdenante;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaBloqueo() {
        return fechaBloqueo;
    }

    public void setFechaBloqueo(LocalDateTime fechaBloqueo) {
        this.fechaBloqueo = fechaBloqueo;
    }

    public LocalDateTime getFechaLiberacion() {
        return fechaLiberacion;
    }

    public void setFechaLiberacion(LocalDateTime fechaLiberacion) {
        this.fechaLiberacion = fechaLiberacion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BloqueoCuenta that = (BloqueoCuenta) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "BloqueoCuenta{" +
                "id=" + id +
                ", montoBloqueado=" + montoBloqueado +
                ", motivo='" + motivo + '\'' +
                ", estado='" + estado + '\'' +
                ", fechaBloqueo=" + fechaBloqueo +
                '}';
    }
}
