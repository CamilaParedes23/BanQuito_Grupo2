package com.banquito.core.repository;

import com.banquito.core.entity.HistorialEstadoCuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistorialEstadoCuentaRepository extends JpaRepository<HistorialEstadoCuenta, Long> {
}
