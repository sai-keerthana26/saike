package com.aicms.clientmanagement.repository;

import com.aicms.clientmanagement.entity.Client;
import com.aicms.clientmanagement.enums.RiskLevel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {
    List<Client> findByNameContainingIgnoreCase(String name);

    List<Client> findByRiskLevel(RiskLevel riskLevel);

    List<Client> findByNameContainingIgnoreCaseAndRiskLevel(String name, RiskLevel riskLevel);
}
