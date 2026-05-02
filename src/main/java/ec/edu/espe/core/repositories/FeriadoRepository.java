package ec.edu.espe.core.repositories;

import ec.edu.espe.core.models.Feriado;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeriadoRepository extends JpaRepository<Feriado, LocalDate> {
}
