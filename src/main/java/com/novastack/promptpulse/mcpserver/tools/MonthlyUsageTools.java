package com.novastack.promptpulse.mcpserver.tools;

import com.novastack.promptpulse.mcpserver.DTO.QuotaResponse;
import com.novastack.promptpulse.mcpserver.service.EngineerService;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class MonthlyUsageTools {
    private EngineerService engineerService;
    public MonthlyUsageTools(EngineerService engineerService) {
        this.engineerService = engineerService;
    }

    @McpTool(
            name = "getMonthlyUsage",
            description = "Get the real monthly usage ,quota ,remaining tokens and status for an engineer from the promptpulse database"
    )
    public QuotaResponse getMonthlyUsage(@McpToolParam(description = "engineer's full name" , required = true) String full_name){
        long id = engineerService.findByName(full_name).getId();
        return engineerService.getQuota(id);
    }
}