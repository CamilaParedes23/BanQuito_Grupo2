package com.banquito.core.repository;

import com.banquito.core.entity.TransaccionInstitucional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransaccionInstitucionalRepository extends JpaRepository<TransaccionInstitucional, Long> {
}
