package com.banquito.core.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "HISTORIAL_ESTADO_CUENTA")
public class HistorialEstadoCuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUENTA_ID", nullable = false)
    private Cuenta cuenta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USUARIO_CORE_ID", nullable = false)
    private UsuarioCore usuarioCore;

    @Column(name = "ESTADO_ANTERIOR", length = 15)
    private String estadoAnterior;

    @Column(name = "ESTADO_NUEVO", nullable = false, length = 15)
    private String estadoNuevo;

    @Column(name = "MOTIVO_CAMBIO", length = 300)
    private String motivoCambio;

    @Column(name = "FECHA_CAMBIO", nullable = false, updatable = false)
    private LocalDateTime fechaCambio;

    public HistorialEstadoCuenta() {
    }

    public HistorialEstadoCuenta(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public String getMotivoCambio() {
        return motivoCambio;
    }

    public void setMotivoCambio(String motivoCambio) {
        this.motivoCambio = motivoCambio;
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
        HistorialEstadoCuenta that = (HistorialEstadoCuenta) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "HistorialEstadoCuenta{" +
                "id=" + id +
                ", estadoAnterior='" + estadoAnterior + '\'' +
                ", estadoNuevo='" + estadoNuevo + '\'' +
                ", fechaCambio=" + fechaCambio +
                '}';
    }
}
