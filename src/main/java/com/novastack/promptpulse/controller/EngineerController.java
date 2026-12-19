package com.novastack.promptpulse.controller;

import com.novastack.promptpulse.dto.EngineerResponse;
import com.novastack.promptpulse.dto.QuotaResponse;
import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.service.EngineerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EngineerController {
    private EngineerService engineerService;

    public EngineerController(EngineerService engineerService) {
        this.engineerService = engineerService;
    }

    @GetMapping("/api/engineers")
    public List<EngineerResponse> getAllEngineers(){
        return engineerService.findAll();
    }

    @GetMapping("api/engineers/{id}/quota")
    public ResponseEntity<QuotaResponse> getQuotas(@PathVariable long id){
        return new ResponseEntity<>(engineerService.getQuota(id),HttpStatus.OK);
    }

}
