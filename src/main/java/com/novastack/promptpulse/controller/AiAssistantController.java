package com.novastack.promptpulse.controller;

import com.novastack.promptpulse.dto.AskRequest;
import com.novastack.promptpulse.dto.AskResponse;
import com.novastack.promptpulse.service.AiAssitantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class AiAssistantController {
    private AiAssitantService aiAssitantService;

    public AiAssistantController(AiAssitantService aiAssitantService) {
        this.aiAssitantService = aiAssitantService;
    }

    @PostMapping("/api/ai/ask")
    public ResponseEntity<AskResponse> ask(@RequestBody AskRequest request){
        String response = aiAssitantService.ask(request.message,request.sessionId);

        return new ResponseEntity<>(new AskResponse(request.message,response), HttpStatus.OK);
    }

    @PostMapping(value = "/api/ai/stream",produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(@RequestBody AskRequest request){
        return aiAssitantService.stream(request.message,request.sessionId);
    }

}
