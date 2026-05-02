package com.banquito.core.repository;

import com.banquito.core.entity.ParametroCore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParametroCoreRepository extends JpaRepository<ParametroCore, String> {
}
