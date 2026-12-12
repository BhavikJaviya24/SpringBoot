package com.bhavik.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bhavik.entity.Plan;
import com.bhavik.repository.PlanRepository;

@Service("planService")
public class PlanServiceImpl implements PlanService {

	@Autowired
	private PlanRepository planRepository;
	
	@Override
	public List<Plan> getAllPlan() {
		// TODO Auto-generated method stub
		return planRepository.findAll();
	}

	@Override
	public Plan getPlanById(String id) {
		// TODO Auto-generated method stub
		Optional<Plan> opt = planRepository.findById(id);
		return opt.isPresent() ? opt.get() : null;
	}

}
