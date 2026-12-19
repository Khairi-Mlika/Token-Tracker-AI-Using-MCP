package com.novastack.promptpulse.dto;

import com.novastack.promptpulse.model.Engineer;

public class EngineerResponse {
    public String full_name;
    public String team;
    public int monthly_token_limit;
    public boolean Active;
    public EngineerResponse(Engineer engineer)
    {
        this.full_name = engineer.getFull_name();
        this.team = engineer.getTeam();
        this.monthly_token_limit = engineer.getMonthly_token_limit();
        this.Active = engineer.isActive();
    }
}