package com.bhavik.service;

import java.util.List;

import com.bhavik.entity.Plan;

public interface PlanService {
	public List<Plan> getAllPlan();
	public Plan getPlanById(String id);
}
