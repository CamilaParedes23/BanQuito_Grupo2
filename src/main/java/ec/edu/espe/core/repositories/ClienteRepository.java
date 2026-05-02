package ec.edu.espe.core.repositories;

import ec.edu.espe.core.models.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
