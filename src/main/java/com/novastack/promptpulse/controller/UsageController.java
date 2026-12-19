package com.novastack.promptpulse.controller;

import com.novastack.promptpulse.dto.UsageRequest;
import com.novastack.promptpulse.dto.UsageResponse;
import com.novastack.promptpulse.service.UsageService;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UsageController {
    private UsageService usageService;

    public UsageController(UsageService usageService) {
        this.usageService = usageService;
    }

    @GetMapping("/api/usages")
    public List<UsageResponse> getAllUsages(){
        return usageService.findAll();
    }

    @PostMapping("/api/usages")
    public ResponseEntity<UsageResponse> addUsage(@RequestBody UsageRequest usageRequest){
        UsageResponse response = usageService.saveUsage(usageRequest);
        return  new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}
