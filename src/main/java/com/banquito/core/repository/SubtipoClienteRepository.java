package com.banquito.core.repository;

import com.banquito.core.entity.SubtipoCliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubtipoClienteRepository extends JpaRepository<SubtipoCliente, Integer> {
}
