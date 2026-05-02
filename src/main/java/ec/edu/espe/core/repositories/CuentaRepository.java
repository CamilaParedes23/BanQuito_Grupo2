package ec.edu.espe.core.repositories;

import ec.edu.espe.core.models.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CuentaRepository extends JpaRepository<Cuenta, Integer> {
}
