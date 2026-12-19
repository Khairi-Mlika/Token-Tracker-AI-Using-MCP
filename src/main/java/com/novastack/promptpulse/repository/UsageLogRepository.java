package com.novastack.promptpulse.repository;

import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.model.Usage_log;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UsageLogRepository extends JpaRepository<Usage_log,Long> {
    @Query("select COALESCE(sum(u.input_tokens + u.output_tokens)) from Usage_log u where u.engineer = :engineer")
    Long getTotalTokensByUserId(@Param("engineer") Engineer engineer);
}
