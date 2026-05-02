package com.banquito.switches.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "lote_pago", schema = "switch_banquito")
public class LotePago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_lote", nullable = false)
    private Long idLote;

    @Column(name = "uuid_lote", nullable = false, unique = true)
    private String uuidLote;

    @Column(name = "clave_idempotencia", nullable = false, unique = true)
    private String claveIdempotencia;

    @Column(name = "ruc_empresa", nullable = false, length = 13)
    private String rucEmpresa;

    @Column(name = "id_credencial_web_core")
    private Integer idCredencialWebCore;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_servicio", nullable = false, referencedColumnName = "codigo")
    private TipoServicio tipoServicio;

    @Column(name = "cuenta_matriz_cargo", nullable = false, length = 20)
    private String cuentaMatrizCargo;

    @Column(name = "fecha_hora_generacion", nullable = false)
    private LocalDateTime fechaHoraGeneracion;

    @Column(name = "total_registros_declarado", nullable = false)
    private Integer totalRegistrosDeclarado;

    @Column(name = "monto_total_declarado", nullable = false, precision = 19, scale = 4)
    private BigDecimal montoTotalDeclarado;

    @Column(name = "total_registros_pie")
    private Integer totalRegistrosPie;

    @Column(name = "monto_total_pie", precision = 19, scale = 4)
    private BigDecimal montoTotalPie;

    @Column(name = "total_registros_validados")
    private Integer totalRegistrosValidados;

    @Column(name = "total_registros_rechazados")
    private Integer totalRegistrosRechazados;

    @Column(name = "monto_total_validado", precision = 19, scale = 4)
    private BigDecimal montoTotalValidado;

    @Column(name = "nombre_archivo", nullable = false, length = 255)
    private String nombreArchivo;

    @Column(name = "hash_archivo", nullable = false, length = 128)
    private String hashArchivo;

    @Column(name = "hash_pie_control", length = 128)
    private String hashPieControl;

    @Column(name = "tamano_bytes")
    private Long tamanoBytes;

    @Column(name = "formato_archivo", nullable = false, length = 10)
    private String formatoArchivo;

    @Column(name = "ruta_almacenamiento", length = 500)
    private String rutaAlmacenamiento;

    @Column(name = "canal_ingreso", nullable = false, length = 15)
    private String canalIngreso;

    @Column(name = "estado", nullable = false, length = 25)
    private String estado;

    @Column(name = "motivo_rechazo_global", length = 500)
    private String motivoRechazoGlobal;

    @Column(name = "fecha_recepcion", nullable = false)
    private LocalDateTime fechaRecepcion;

    @Column(name = "fecha_inicio_validacion")
    private LocalDateTime fechaInicioValidacion;

    @Column(name = "fecha_fin_validacion")
    private LocalDateTime fechaFinValidacion;

    @Column(name = "fecha_inicio_proceso")
    private LocalDateTime fechaInicioProceso;

    @Column(name = "fecha_fin_proceso")
    private LocalDateTime fechaFinProceso;

    @Column(name = "fecha_cierre")
    private LocalDateTime fechaCierre;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    public LotePago() {
    }

    public LotePago(Long idLote) {
        this.idLote = idLote;
    }

    public Long getIdLote() {
        return idLote;
    }

    public void setIdLote(Long idLote) {
        this.idLote = idLote;
    }

    public String getUuidLote() {
        return uuidLote;
    }

    public void setUuidLote(String uuidLote) {
        this.uuidLote = uuidLote;
    }

    public String getClaveIdempotencia() {
        return claveIdempotencia;
    }

    public void setClaveIdempotencia(String claveIdempotencia) {
        this.claveIdempotencia = claveIdempotencia;
    }

    public String getRucEmpresa() {
        return rucEmpresa;
    }

    public void setRucEmpresa(String rucEmpresa) {
        this.rucEmpresa = rucEmpresa;
    }

    public Integer getIdCredencialWebCore() {
        return idCredencialWebCore;
    }

    public void setIdCredencialWebCore(Integer idCredencialWebCore) {
        this.idCredencialWebCore = idCredencialWebCore;
    }

    public TipoServicio getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(TipoServicio tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public String getCuentaMatrizCargo() {
        return cuentaMatrizCargo;
    }

    public void setCuentaMatrizCargo(String cuentaMatrizCargo) {
        this.cuentaMatrizCargo = cuentaMatrizCargo;
    }

    public LocalDateTime getFechaHoraGeneracion() {
        return fechaHoraGeneracion;
    }

    public void setFechaHoraGeneracion(LocalDateTime fechaHoraGeneracion) {
        this.fechaHoraGeneracion = fechaHoraGeneracion;
    }

    public Integer getTotalRegistrosDeclarado() {
        return totalRegistrosDeclarado;
    }

    public void setTotalRegistrosDeclarado(Integer totalRegistrosDeclarado) {
        this.totalRegistrosDeclarado = totalRegistrosDeclarado;
    }

    public BigDecimal getMontoTotalDeclarado() {
        return montoTotalDeclarado;
    }

    public void setMontoTotalDeclarado(BigDecimal montoTotalDeclarado) {
        this.montoTotalDeclarado = montoTotalDeclarado;
    }

    public Integer getTotalRegistrosPie() {
        return totalRegistrosPie;
    }

    public void setTotalRegistrosPie(Integer totalRegistrosPie) {
        this.totalRegistrosPie = totalRegistrosPie;
    }

    public BigDecimal getMontoTotalPie() {
        return montoTotalPie;
    }

    public void setMontoTotalPie(BigDecimal montoTotalPie) {
        this.montoTotalPie = montoTotalPie;
    }

    public Integer getTotalRegistrosValidados() {
        return totalRegistrosValidados;
    }

    public void setTotalRegistrosValidados(Integer totalRegistrosValidados) {
        this.totalRegistrosValidados = totalRegistrosValidados;
    }

    public Integer getTotalRegistrosRechazados() {
        return totalRegistrosRechazados;
    }

    public void setTotalRegistrosRechazados(Integer totalRegistrosRechazados) {
        this.totalRegistrosRechazados = totalRegistrosRechazados;
    }

    public BigDecimal getMontoTotalValidado() {
        return montoTotalValidado;
    }

    public void setMontoTotalValidado(BigDecimal montoTotalValidado) {
        this.montoTotalValidado = montoTotalValidado;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getHashArchivo() {
        return hashArchivo;
    }

    public void setHashArchivo(String hashArchivo) {
        this.hashArchivo = hashArchivo;
    }

    public String getHashPieControl() {
        return hashPieControl;
    }

    public void setHashPieControl(String hashPieControl) {
        this.hashPieControl = hashPieControl;
    }

    public Long getTamanoBytes() {
        return tamanoBytes;
    }

    public void setTamanoBytes(Long tamanoBytes) {
        this.tamanoBytes = tamanoBytes;
    }

    public String getFormatoArchivo() {
        return formatoArchivo;
    }

    public void setFormatoArchivo(String formatoArchivo) {
        this.formatoArchivo = formatoArchivo;
    }

    public String getRutaAlmacenamiento() {
        return rutaAlmacenamiento;
    }

    public void setRutaAlmacenamiento(String rutaAlmacenamiento) {
        this.rutaAlmacenamiento = rutaAlmacenamiento;
    }

    public String getCanalIngreso() {
        return canalIngreso;
    }

    public void setCanalIngreso(String canalIngreso) {
        this.canalIngreso = canalIngreso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getMotivoRechazoGlobal() {
        return motivoRechazoGlobal;
    }

    public void setMotivoRechazoGlobal(String motivoRechazoGlobal) {
        this.motivoRechazoGlobal = motivoRechazoGlobal;
    }

    public LocalDateTime getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(LocalDateTime fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public LocalDateTime getFechaInicioValidacion() {
        return fechaInicioValidacion;
    }

    public void setFechaInicioValidacion(LocalDateTime fechaInicioValidacion) {
        this.fechaInicioValidacion = fechaInicioValidacion;
    }

    public LocalDateTime getFechaFinValidacion() {
        return fechaFinValidacion;
    }

    public void setFechaFinValidacion(LocalDateTime fechaFinValidacion) {
        this.fechaFinValidacion = fechaFinValidacion;
    }

    public LocalDateTime getFechaInicioProceso() {
        return fechaInicioProceso;
    }

    public void setFechaInicioProceso(LocalDateTime fechaInicioProceso) {
        this.fechaInicioProceso = fechaInicioProceso;
    }

    public LocalDateTime getFechaFinProceso() {
        return fechaFinProceso;
    }

    public void setFechaFinProceso(LocalDateTime fechaFinProceso) {
        this.fechaFinProceso = fechaFinProceso;
    }

    public LocalDateTime getFechaCierre() {
        return fechaCierre;
    }

    public void setFechaCierre(LocalDateTime fechaCierre) {
        this.fechaCierre = fechaCierre;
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
        LotePago lotePago = (LotePago) o;
        return idLote != null && idLote.equals(lotePago.idLote);
    }

    @Override
    public int hashCode() {
        return idLote != null ? idLote.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "LotePago{" +
                "idLote=" + idLote +
                ", uuidLote='" + uuidLote + '\'' +
                ", rucEmpresa='" + rucEmpresa + '\'' +
                ", estado='" + estado + '\'' +
                ", totalRegistrosDeclarado=" + totalRegistrosDeclarado +
                ", montoTotalDeclarado=" + montoTotalDeclarado +
                '}';
    }
}
