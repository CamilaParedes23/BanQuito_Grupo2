package com.banquito.switches.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reporte_cierre", schema = "switch_banquito")
public class ReporteCierre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reporte", nullable = false)
    private Long idReporte;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_lote", nullable = false)
    private LotePago lotePago;

    @Column(name = "tipo_reporte", nullable = false, length = 35)
    private String tipoReporte;

    @Column(name = "contenido_json", nullable = false, columnDefinition = "JSONB")
    private String contenidoJson;

    @Column(name = "nombre_archivo", length = 255)
    private String nombreArchivo;

    @Column(name = "formato_archivo", length = 10)
    private String formatoArchivo;

    @Column(name = "url_archivo", length = 500)
    private String urlArchivo;

    @Column(name = "hash_reporte", length = 128)
    private String hashReporte;

    @Column(name = "fecha_generacion", nullable = false)
    private LocalDateTime fechaGeneracion;

    @Column(name = "descargado_empresa", nullable = false)
    private Boolean descargadoEmpresa;

    @Column(name = "fecha_descarga")
    private LocalDateTime fechaDescarga;

    public ReporteCierre() {
    }

    public ReporteCierre(Long idReporte) {
        this.idReporte = idReporte;
    }

    public Long getIdReporte() {
        return idReporte;
    }

    public void setIdReporte(Long idReporte) {
        this.idReporte = idReporte;
    }

    public LotePago getLotePago() {
        return lotePago;
    }

    public void setLotePago(LotePago lotePago) {
        this.lotePago = lotePago;
    }

    public String getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(String tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public String getContenidoJson() {
        return contenidoJson;
    }

    public void setContenidoJson(String contenidoJson) {
        this.contenidoJson = contenidoJson;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getFormatoArchivo() {
        return formatoArchivo;
    }

    public void setFormatoArchivo(String formatoArchivo) {
        this.formatoArchivo = formatoArchivo;
    }

    public String getUrlArchivo() {
        return urlArchivo;
    }

    public void setUrlArchivo(String urlArchivo) {
        this.urlArchivo = urlArchivo;
    }

    public String getHashReporte() {
        return hashReporte;
    }

    public void setHashReporte(String hashReporte) {
        this.hashReporte = hashReporte;
    }

    public LocalDateTime getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(LocalDateTime fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public Boolean getDescargadoEmpresa() {
        return descargadoEmpresa;
    }

    public void setDescargadoEmpresa(Boolean descargadoEmpresa) {
        this.descargadoEmpresa = descargadoEmpresa;
    }

    public LocalDateTime getFechaDescarga() {
        return fechaDescarga;
    }

    public void setFechaDescarga(LocalDateTime fechaDescarga) {
        this.fechaDescarga = fechaDescarga;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReporteCierre that = (ReporteCierre) o;
        return idReporte != null && idReporte.equals(that.idReporte);
    }

    @Override
    public int hashCode() {
        return idReporte != null ? idReporte.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "ReporteCierre{" +
                "idReporte=" + idReporte +
                ", tipoReporte='" + tipoReporte + '\'' +
                ", nombreArchivo='" + nombreArchivo + '\'' +
                ", formatoArchivo='" + formatoArchivo + '\'' +
                ", fechaGeneracion=" + fechaGeneracion +
                ", descargadoEmpresa=" + descargadoEmpresa +
                '}';
    }
}
