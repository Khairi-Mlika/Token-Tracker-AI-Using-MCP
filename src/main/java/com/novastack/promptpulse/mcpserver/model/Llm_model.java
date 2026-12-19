package com.novastack.promptpulse.mcpserver.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "llm_models")
public class Llm_model {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column
    private String provider;
    @Column
    private String model_name;
    @Column
    private Boolean active;

    @OneToMany(mappedBy = "model")
    private List<Usage_log> usage_logs =  new ArrayList<Usage_log>();

    @ManyToMany(mappedBy = "models")
    private List<Engineer> engineers = new ArrayList<>();

    public Llm_model() {
        this.id =  0;
        this.provider = "";
        this.model_name = "";
        this.active = true;
    }
    public Llm_model(long id,String provider, String model_name, Boolean active) {
        this.id =  id;
        this.provider = provider;
        this.model_name = model_name;
        this.active = active;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getModel_name() {
        return model_name;
    }

    public void setModel_name(String model_name) {
        this.model_name = model_name;
    }

    public Boolean isActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
