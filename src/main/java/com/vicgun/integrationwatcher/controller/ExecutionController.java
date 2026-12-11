package com.vicgun.integrationwatcher.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vicgun.integrationwatcher.dto.CreateExecutionRequest;
import com.vicgun.integrationwatcher.dto.ExecutionStatsResponse;
import com.vicgun.integrationwatcher.entity.Execution;
import com.vicgun.integrationwatcher.service.ExecutionService;



@RestController
@RequestMapping("/api/executions")
public class ExecutionController {

	private final ExecutionService executionService;
	
	public ExecutionController(ExecutionService executionService) {
		
		this.executionService = executionService;
		
	}
	
	@GetMapping("errors")
	public List<Execution> getErrors(){
		
		return executionService.findErrors();
		
	}
	
	@PostMapping
	public Execution createExecution(
			@RequestBody
			CreateExecutionRequest request) {
		
		return executionService.createExecution(request);
		
	}
	
	@GetMapping("/stats")
	public ExecutionStatsResponse getStats() {
		
		return executionService.getStats();
		
	}
	
}
