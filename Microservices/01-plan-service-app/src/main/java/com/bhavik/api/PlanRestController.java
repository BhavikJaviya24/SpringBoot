package com.bhavik.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.bhavik.entity.Plan;
import com.bhavik.service.PlanService;

@RestController
public class PlanRestController {

	@Autowired
	private PlanService planService;
	
	@GetMapping("/plan/getAll")
	public ResponseEntity<List<Plan>> fetchAll(){
		return new ResponseEntity<>(planService.getAllPlan(), HttpStatus.OK);
	}
	
	@GetMapping("/plan/{id}")
	public ResponseEntity<Plan> fetchById(@PathVariable String id){
		Plan plan = planService.getPlanById(id);
		return plan == null ? new ResponseEntity<>(HttpStatus.NOT_FOUND) : new ResponseEntity<>(plan, HttpStatus.OK);
	}
}
