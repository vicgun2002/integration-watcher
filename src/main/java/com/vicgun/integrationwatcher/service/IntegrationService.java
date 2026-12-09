package com.vicgun.integrationwatcher.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.vicgun.integrationwatcher.dto.CreateIntegrationRequest;
import com.vicgun.integrationwatcher.entity.Integration;
import com.vicgun.integrationwatcher.repository.IntegrationRepository;

@Service
public class IntegrationService {
	
	private final IntegrationRepository integrationRepository;
	
	public IntegrationService(IntegrationRepository integrationRepository) {
		
		this.integrationRepository = integrationRepository;
	}
	
	public List<Integration> findAll(){
		
		return integrationRepository.findAll();
		
	}
	
	public Integration createIntegration(CreateIntegrationRequest request) {
		
		Integration integration = new Integration();
		
		integration.setName(request.getName());
		integration.setSourceSystem(request.getSourceSystem());
		integration.setTargetSystem(request.getTargetSystem());
		
		integration.setActive(true);
		integration.setCreatedAt(LocalDateTime.now());
		
		return integrationRepository.save(integration);
		
	}

}
