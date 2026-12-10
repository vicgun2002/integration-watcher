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
	
}
