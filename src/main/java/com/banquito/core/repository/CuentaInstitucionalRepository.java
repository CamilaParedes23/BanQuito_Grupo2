package com.banquito.core.repository;

import com.banquito.core.entity.CuentaInstitucional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CuentaInstitucionalRepository extends JpaRepository<CuentaInstitucional, Integer> {
}
