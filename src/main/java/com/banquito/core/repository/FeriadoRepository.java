package com.banquito.core.repository;

import com.banquito.core.entity.Feriado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface FeriadoRepository extends JpaRepository<Feriado, LocalDate> {
}
