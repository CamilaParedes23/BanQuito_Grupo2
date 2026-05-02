package com.banquito.core.repository;

import com.banquito.core.entity.CredencialWeb;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CredencialWebRepository extends JpaRepository<CredencialWeb, Integer> {
}
