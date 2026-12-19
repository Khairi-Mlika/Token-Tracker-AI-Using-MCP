package com.novastack.promptpulse.repository;

import com.novastack.promptpulse.model.Engineer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface EngineerRepository extends JpaRepository<Engineer, Long> {
}
