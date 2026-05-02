package com.banquito.switches.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bitacora_auditoria_switch", schema = "switch_banquito")
public class BitacoraAuditoriaSwitch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_auditoria", nullable = false)
    private Long idAuditoria;

    @Column(name = "tipo_actor", nullable = false, length = 20)
    private String tipoActor;

    @Column(name = "id_actor", length = 50)
    private String idActor;

    @Column(name = "ruc_empresa", length = 13)
    private String rucEmpresa;

    @Column(name = "accion", nullable = false, length = 100)
    private String accion;

    @Column(name = "entidad", nullable = false, length = 80)
    private String entidad;

    @Column(name = "id_entidad", length = 80)
    private String idEntidad;

    @Column(name = "datos_antes", columnDefinition = "JSONB")
    private String datosAntes;

    @Column(name = "datos_despues", columnDefinition = "JSONB")
    private String datosDespues;

    @Column(name = "direccion_ip", columnDefinition = "INET")
    private String direccionIp;

    @Column(name = "agente_usuario", length = 300)
    private String agenteUsuario;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    public BitacoraAuditoriaSwitch() {
    }

    public BitacoraAuditoriaSwitch(Long idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public Long getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(Long idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public String getTipoActor() {
        return tipoActor;
    }

    public void setTipoActor(String tipoActor) {
        this.tipoActor = tipoActor;
    }

    public String getIdActor() {
        return idActor;
    }

    public void setIdActor(String idActor) {
        this.idActor = idActor;
    }

    public String getRucEmpresa() {
        return rucEmpresa;
    }

    public void setRucEmpresa(String rucEmpresa) {
        this.rucEmpresa = rucEmpresa;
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

    public String getIdEntidad() {
        return idEntidad;
    }

    public void setIdEntidad(String idEntidad) {
        this.idEntidad = idEntidad;
    }

    public String getDatosAntes() {
        return datosAntes;
    }

    public void setDatosAntes(String datosAntes) {
        this.datosAntes = datosAntes;
    }

    public String getDatosDespues() {
        return datosDespues;
    }

    public void setDatosDespues(String datosDespues) {
        this.datosDespues = datosDespues;
    }

    public String getDireccionIp() {
        return direccionIp;
    }

    public void setDireccionIp(String direccionIp) {
        this.direccionIp = direccionIp;
    }

    public String getAgenteUsuario() {
        return agenteUsuario;
    }

    public void setAgenteUsuario(String agenteUsuario) {
        this.agenteUsuario = agenteUsuario;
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
        BitacoraAuditoriaSwitch that = (BitacoraAuditoriaSwitch) o;
        return idAuditoria != null && idAuditoria.equals(that.idAuditoria);
    }

    @Override
    public int hashCode() {
        return idAuditoria != null ? idAuditoria.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "BitacoraAuditoriaSwitch{" +
                "idAuditoria=" + idAuditoria +
                ", tipoActor='" + tipoActor + '\'' +
                ", idActor='" + idActor + '\'' +
                ", rucEmpresa='" + rucEmpresa + '\'' +
                ", accion='" + accion + '\'' +
                ", entidad='" + entidad + '\'' +
                ", idEntidad='" + idEntidad + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                '}';
    }
}
