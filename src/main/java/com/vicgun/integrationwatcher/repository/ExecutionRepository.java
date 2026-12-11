package com.vicgun.integrationwatcher.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vicgun.integrationwatcher.entity.Execution;
import com.vicgun.integrationwatcher.entity.ExecutionStatus;

public interface ExecutionRepository extends JpaRepository<Execution, Long> {

    List<Execution> findByStatus( ExecutionStatus status);
    
    long countByStatus(ExecutionStatus status);

}