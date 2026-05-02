package com.banquito.switches.repository;

import com.banquito.switches.entity.ParametroSwitch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParametroSwitchRepository extends JpaRepository<ParametroSwitch, String> {
}
