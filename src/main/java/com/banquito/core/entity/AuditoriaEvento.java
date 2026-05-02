package com.banquito.core.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "AUDITORIA_EVENTO")
public class AuditoriaEvento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USUARIO_CORE_ID")
    private UsuarioCore usuarioCore;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CREDENCIAL_WEB_ID")
    private CredencialWeb credencialWeb;

    @Column(name = "MODULO", nullable = false, length = 50)
    private String modulo;

    @Column(name = "ACCION", nullable = false, length = 80)
    private String accion;

    @Column(name = "ENTIDAD", nullable = false, length = 80)
    private String entidad;

    @Column(name = "ENTIDAD_ID", length = 80)
    private String entidadId;

    @Column(name = "RESULTADO", nullable = false, length = 20)
    private String resultado;

    @Column(name = "CANAL_ORIGEN", nullable = false, length = 20)
    private String canalOrigen;

    @Column(name = "IP_ORIGEN", length = 45)
    private String ipOrigen;

    @Column(name = "DETALLE_JSON", columnDefinition = "LONGTEXT")
    private String detalleJson;

    @Column(name = "FECHA_EVENTO", nullable = false, updatable = false)
    private LocalDateTime fechaEvento;

    public AuditoriaEvento() {
    }

    public AuditoriaEvento(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UsuarioCore getUsuarioCore() {
        return usuarioCore;
    }

    public void setUsuarioCore(UsuarioCore usuarioCore) {
        this.usuarioCore = usuarioCore;
    }

    public CredencialWeb getCredencialWeb() {
        return credencialWeb;
    }

    public void setCredencialWeb(CredencialWeb credencialWeb) {
        this.credencialWeb = credencialWeb;
    }

    public String getModulo() {
        return modulo;
    }

    public void setModulo(String modulo) {
        this.modulo = modulo;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public String getEntidad() {
        return entidad;
    }

    public void setEntidad(String entidad) {
        this.entidad = entidad;
    }

    public String getEntidadId() {
        return entidadId;
    }

    public void setEntidadId(String entidadId) {
        this.entidadId = entidadId;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public String getCanalOrigen() {
        return canalOrigen;
    }

    public void setCanalOrigen(String canalOrigen) {
        this.canalOrigen = canalOrigen;
    }

    public String getIpOrigen() {
        return ipOrigen;
    }

    public void setIpOrigen(String ipOrigen) {
        this.ipOrigen = ipOrigen;
    }

    public String getDetalleJson() {
        return detalleJson;
    }

    public void setDetalleJson(String detalleJson) {
        this.detalleJson = detalleJson;
    }

    public LocalDateTime getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(LocalDateTime fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AuditoriaEvento that = (AuditoriaEvento) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "AuditoriaEvento{" +
                "id=" + id +
                ", modulo='" + modulo + '\'' +
                ", accion='" + accion + '\'' +
                ", entidad='" + entidad + '\'' +
                ", resultado='" + resultado + '\'' +
                ", canalOrigen='" + canalOrigen + '\'' +
                ", fechaEvento=" + fechaEvento +
                '}';
    }
}
