package com.vicgun.integrationwatcher.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vicgun.integrationwatcher.entity.Integration;
import com.vicgun.integrationwatcher.service.IntegrationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.vicgun.integrationwatcher.dto.CreateIntegrationRequest;

@RestController
@RequestMapping("/api/integrations")
public class IntegrationController {

    private final IntegrationService integrationService;

    public IntegrationController(
    		IntegrationService integrationService) {

        this.integrationService = integrationService;
    }

    @GetMapping
    public List<Integration> getAllIntegrations() {

        return integrationService.findAll();
    }
    
    @PostMapping
    public Integration createIntegration(
            @RequestBody CreateIntegrationRequest request) {

        return integrationService.createIntegration(request);
    }
    
}