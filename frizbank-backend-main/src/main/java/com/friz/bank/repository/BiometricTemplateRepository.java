package com.friz.bank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.friz.bank.models.BiometricTemplate;

public interface BiometricTemplateRepository extends JpaRepository<BiometricTemplate, Long> {
    List<BiometricTemplate> findByUserId(Long userId);
}
