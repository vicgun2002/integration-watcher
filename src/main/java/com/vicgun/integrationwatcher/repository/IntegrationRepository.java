package com.vicgun.integrationwatcher.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vicgun.integrationwatcher.entity.Integration;

public interface IntegrationRepository
        extends JpaRepository<Integration, Long> {

}