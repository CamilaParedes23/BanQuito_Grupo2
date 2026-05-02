package ec.edu.espe.core.repositories;

import ec.edu.espe.core.models.TransaccionInstitucional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransaccionInstitucionalRepository extends JpaRepository<TransaccionInstitucional, Long> {
}
