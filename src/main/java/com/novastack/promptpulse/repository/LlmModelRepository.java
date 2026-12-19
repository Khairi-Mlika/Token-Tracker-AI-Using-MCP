package com.novastack.promptpulse.repository;

import com.novastack.promptpulse.model.Llm_model;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LlmModelRepository extends JpaRepository<Llm_model, Long> {
}
