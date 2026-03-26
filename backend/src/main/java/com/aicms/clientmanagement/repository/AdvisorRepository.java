package com.aicms.clientmanagement.repository;

import com.aicms.clientmanagement.entity.Advisor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdvisorRepository extends JpaRepository<Advisor, Long> {
    Optional<Advisor> findByEmail(String email);

    boolean existsByEmail(String email);
}
