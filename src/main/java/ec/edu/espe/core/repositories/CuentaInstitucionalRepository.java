package ec.edu.espe.core.repositories;

import ec.edu.espe.core.models.CuentaInstitucional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CuentaInstitucionalRepository extends JpaRepository<CuentaInstitucional, Integer> {
}
