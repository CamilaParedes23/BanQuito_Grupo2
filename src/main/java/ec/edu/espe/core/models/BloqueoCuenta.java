package ec.edu.espe.core.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "BLOQUEO_CUENTA")
public class BloqueoCuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CUENTA_ID", nullable = false)
    private Cuenta cuenta;

    @Column(name = "MONTO_BLOQUEADO", nullable = false, precision = 19, scale = 4)
    private BigDecimal montoBloqueado;

    @Column(name = "MOTIVO", nullable = false, length = 100)
    private String motivo;

    @Column(name = "AUTORIDAD_ORDENANTE", length = 200)
    private String autoridadOrdenante;

    @Column(name = "ESTADO", nullable = false, length = 15)
    private String estado;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "USUARIO_CORE_ID", nullable = false)
    private UsuarioCore usuarioCore;

    @Column(name = "FECHA_BLOQUEO", nullable = false)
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

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Cuenta getCuenta() { return cuenta; }
    public void setCuenta(Cuenta cuenta) { this.cuenta = cuenta; }
    public BigDecimal getMontoBloqueado() { return montoBloqueado; }
    public void setMontoBloqueado(BigDecimal montoBloqueado) { this.montoBloqueado = montoBloqueado; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public String getAutoridadOrdenante() { return autoridadOrdenante; }
    public void setAutoridadOrdenante(String autoridadOrdenante) { this.autoridadOrdenante = autoridadOrdenante; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public UsuarioCore getUsuarioCore() { return usuarioCore; }
    public void setUsuarioCore(UsuarioCore usuarioCore) { this.usuarioCore = usuarioCore; }
    public LocalDateTime getFechaBloqueo() { return fechaBloqueo; }
    public void setFechaBloqueo(LocalDateTime fechaBloqueo) { this.fechaBloqueo = fechaBloqueo; }
    public LocalDateTime getFechaLiberacion() { return fechaLiberacion; }
    public void setFechaLiberacion(LocalDateTime fechaLiberacion) { this.fechaLiberacion = fechaLiberacion; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof BloqueoCuenta bloqueoCuenta)) {
            return false;
        }
        return id != null && Objects.equals(id, bloqueoCuenta.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "BloqueoCuenta{id=" + id + ", motivo='" + motivo + "'}";
    }
}
