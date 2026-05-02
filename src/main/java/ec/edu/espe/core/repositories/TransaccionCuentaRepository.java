package ec.edu.espe.core.repositories;

import ec.edu.espe.core.models.TransaccionCuenta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransaccionCuentaRepository extends JpaRepository<TransaccionCuenta, Long> {
}
