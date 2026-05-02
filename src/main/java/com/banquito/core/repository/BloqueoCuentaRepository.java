package com.banquito.core.repository;

import com.banquito.core.entity.BloqueoCuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BloqueoCuentaRepository extends JpaRepository<BloqueoCuenta, Integer> {
}
