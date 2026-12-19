package com.novastack.promptpulse.mcpserver.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "engineers")
public class Engineer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column
    private String full_name;
    @Column
    private String team;

    @Column
    private int monthly_token_limit;

    @Column
    private boolean active;

    @OneToMany(mappedBy = "engineer")
    private List<Usage_log> usage_logs =  new ArrayList<Usage_log>();

    @ManyToMany
    @JoinTable(name="engineer_models",
            joinColumns = @JoinColumn(name="engineer_id"),
            inverseJoinColumns = @JoinColumn(name="model_id")
    )
    private List<Llm_model> models =new ArrayList<>();

    public Engineer(){}
    public Engineer(long id ,String full_name, String team, int monthly_token_limit, boolean active){
        this.id = id;
        this.full_name = full_name;
        this.team = team;
        this.monthly_token_limit = monthly_token_limit;
        this.active = active;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public int getMonthly_token_limit() {
        return monthly_token_limit;
    }

    public void setMonthly_token_limit(int monthly_token_limit) {
        this.monthly_token_limit = monthly_token_limit;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
