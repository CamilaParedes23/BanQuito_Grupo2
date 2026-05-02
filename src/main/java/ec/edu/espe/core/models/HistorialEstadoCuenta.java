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
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "HISTORIAL_ESTADO_CUENTA")
public class HistorialEstadoCuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CUENTA_ID", nullable = false)
    private Cuenta cuenta;

    @Column(name = "ESTADO_ANTERIOR", length = 15)
    private String estadoAnterior;

    @Column(name = "ESTADO_NUEVO", nullable = false, length = 15)
    private String estadoNuevo;

    @Column(name = "MOTIVO_CAMBIO", length = 300)
    private String motivoCambio;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "USUARIO_CORE_ID", nullable = false)
    private UsuarioCore usuarioCore;

    @Column(name = "FECHA_CAMBIO", nullable = false)
    private LocalDateTime fechaCambio;

    public HistorialEstadoCuenta() {
    }

    public HistorialEstadoCuenta(Long id) {
        this.id = id;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Cuenta getCuenta() { return cuenta; }
    public void setCuenta(Cuenta cuenta) { this.cuenta = cuenta; }
    public String getEstadoAnterior() { return estadoAnterior; }
    public void setEstadoAnterior(String estadoAnterior) { this.estadoAnterior = estadoAnterior; }
    public String getEstadoNuevo() { return estadoNuevo; }
    public void setEstadoNuevo(String estadoNuevo) { this.estadoNuevo = estadoNuevo; }
    public String getMotivoCambio() { return motivoCambio; }
    public void setMotivoCambio(String motivoCambio) { this.motivoCambio = motivoCambio; }
    public UsuarioCore getUsuarioCore() { return usuarioCore; }
    public void setUsuarioCore(UsuarioCore usuarioCore) { this.usuarioCore = usuarioCore; }
    public LocalDateTime getFechaCambio() { return fechaCambio; }
    public void setFechaCambio(LocalDateTime fechaCambio) { this.fechaCambio = fechaCambio; }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof HistorialEstadoCuenta historialEstadoCuenta)) {
            return false;
        }
        return id != null && Objects.equals(id, historialEstadoCuenta.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "HistorialEstadoCuenta{id=" + id + ", estadoNuevo='" + estadoNuevo + "'}";
    }
}
