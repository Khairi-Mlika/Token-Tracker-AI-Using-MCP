package com.novastack.promptpulse.mcpserver.repository;

import com.novastack.promptpulse.mcpserver.model.Engineer;
import com.novastack.promptpulse.mcpserver.model.Usage_log;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UsageLogRepository extends JpaRepository<Usage_log,Long> {
    @Query("select COALESCE(sum(u.input_tokens + u.output_tokens)) from Usage_log u where u.engineer = :engineer")
    Long getTotalTokensByUserId(@Param("engineer") Engineer engineer);
}
