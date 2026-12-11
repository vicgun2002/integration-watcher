package com.vicgun.integrationwatcher.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "executions")
public class Execution {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;

	String referenceId;

	String errorMessage;

	LocalDateTime startedAt;

	LocalDateTime completedAt;

	@ManyToOne
	@JoinColumn(name = "integration_id")
	private Integration integration;
	
	
	@Enumerated(EnumType.STRING)
	private ExecutionStatus status;

	
	

	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public LocalDateTime getCompletedAt() {
		return completedAt;
	}


	public void setCompletedAt(LocalDateTime completedAt) {
		this.completedAt = completedAt;
	}


	public Integration getIntegration() {
		return integration;
	}


	public void setIntegration(Integration integration) {
		this.integration = integration;
	}


	public ExecutionStatus getStatus() {
		return status;
	}


	public void setStatus(ExecutionStatus status) {
		this.status = status;
	}


	public String getReferenceId() {
		return referenceId;
	}


	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}


	public String getErrorMessage() {
		return errorMessage;
	}


	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}


	public LocalDateTime getStartedAt() {
		return startedAt;
	}


	public void setStartedAt(LocalDateTime startedAt) {
		this.startedAt = startedAt;
	}
	
	
	
}
