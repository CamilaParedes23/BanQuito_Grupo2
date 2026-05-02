package com.banquito.core.repository;

import com.banquito.core.entity.TransaccionCuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransaccionCuentaRepository extends JpaRepository<TransaccionCuenta, Long> {
}
