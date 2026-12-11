package com.vicgun.integrationwatcher.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.vicgun.integrationwatcher.dto.CreateExecutionRequest;
import com.vicgun.integrationwatcher.dto.ExecutionStatsResponse;
import com.vicgun.integrationwatcher.entity.Execution;
import com.vicgun.integrationwatcher.entity.ExecutionStatus;
import com.vicgun.integrationwatcher.entity.Integration;
import com.vicgun.integrationwatcher.repository.ExecutionRepository;
import com.vicgun.integrationwatcher.repository.IntegrationRepository;

@Service
public class ExecutionService {
	
	private final ExecutionRepository executionRepository;
	
	private final IntegrationRepository integrationRepository;
	
	public ExecutionService(ExecutionRepository executionRepository, IntegrationRepository integrationRepository) {
		
		this.executionRepository = executionRepository;
		this.integrationRepository = integrationRepository;
		
	}
	
	public List<Execution> findErrors(){
		
		return executionRepository.findByStatus(ExecutionStatus.ERROR);
		
	}
	
	public Execution createExecution(CreateExecutionRequest request) {
		
		Integration integration = integrationRepository.findById(request.getIntegrationId()).orElseThrow();
		
		Execution execution = new Execution();
		
		execution.setIntegration(integration);
		
		execution.setReferenceId(request.getReferenceId());

		execution.setStatus(ExecutionStatus.valueOf(request.getStatus()));
		
		execution.setErrorMessage(request.getErrorMessage());
		
		execution.setStartedAt(LocalDateTime.now());
		
		return executionRepository.save(execution);
		
		
	}
	
	public ExecutionStatsResponse getStats() {
		
		ExecutionStatsResponse response = new ExecutionStatsResponse();
		
		response.setSuccess(executionRepository.countByStatus(ExecutionStatus.SUCCESS));
		
		response.setError(executionRepository.countByStatus(ExecutionStatus.ERROR));
		
		response.setRetry(executionRepository.countByStatus(ExecutionStatus.RETRY));
		
		response.setPending(executionRepository.countByStatus(ExecutionStatus.PENDING));
		
		response.setTotal(executionRepository.count());
		
		return response;
		

	}

}
