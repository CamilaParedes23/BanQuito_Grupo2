package com.banquito.core.repository;

import com.banquito.core.entity.UsuarioCore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioCoreRepository extends JpaRepository<UsuarioCore, Integer> {
}
