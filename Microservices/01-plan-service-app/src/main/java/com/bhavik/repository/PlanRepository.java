package com.bhavik.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bhavik.entity.Plan;

public interface PlanRepository extends JpaRepository<Plan, String> {

}
