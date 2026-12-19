package com.novastack.promptpulse.mcpserver.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="usage_logs")
public class Usage_log {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="engineer_id")
    private Engineer engineer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "model_id")
    private Llm_model model;

    @Column
    private int input_tokens;

    @Column
    private int output_tokens;

    @Column
    private String purpose;

    @Column
    private LocalDate used_at;

    public Usage_log(){}

    public LocalDate getUsed_at() {
        return used_at;
    }

    public void setUsed_at(LocalDate used_at) {
        this.used_at = used_at;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public int getOutput_tokens() {
        return output_tokens;
    }

    public void setOutput_tokens(int output_tokens) {
        this.output_tokens = output_tokens;
    }

    public int getInput_tokens() {
        return input_tokens;
    }

    public void setInput_tokens(int input_tokens) {
        this.input_tokens = input_tokens;
    }

    public Llm_model getModel() {
        return model;
    }

    public void setModel(Llm_model model) {
        this.model = model;
    }

    public Engineer getEngineer() {
        return engineer;
    }
    public void setEngineer(Engineer engineer) {
        this.engineer = engineer;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
