package com.bhavik.api;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bhavik.entity.Employee;
import com.bhavik.service.EmployeeService;

@RestController
public class EmployeeRestController {
	@Autowired
	private EmployeeService empService;
	
	@GetMapping("/employee/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id){
		Employee emp = empService.fetchEmployeeById(id);
		
		/*
		 * if(emp==null) { 
		 * 		return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
		 * } 
		 * else return new ResponseEntity<>(emp, HttpStatus.OK);
		 */
		return emp==null
				? new ResponseEntity<>(HttpStatus.NO_CONTENT)
			    : new ResponseEntity<>(emp, HttpStatus.OK);
	}
	
	@GetMapping("/employees")
	public ResponseEntity<List<Employee>> getAllEmployee(){
		List<Employee> list = empService.fetchAllEmployee();
		
		return list.isEmpty()
				? new ResponseEntity<>(HttpStatus.NO_CONTENT)
			    : new ResponseEntity<>(list, HttpStatus.OK);
	}
	
	@PostMapping("/employee/add")
	public ResponseEntity<Employee> addEmployee(@RequestBody Employee emp){
		Employee updatedEmp = empService.saveEmployee(emp);
				
		return updatedEmp==null
				? new ResponseEntity<>(HttpStatus.CONFLICT)
				: new ResponseEntity<>(updatedEmp, HttpStatus.CREATED);
	}
	
	@DeleteMapping("/remove/{id}")
	public ResponseEntity<String> removeEmployee(@PathVariable Integer id){
				
		return empService.deleteEmployee(id) 
				? new ResponseEntity<>("Employee Deleted !!!", HttpStatus.OK) 
				: new ResponseEntity<>("Employee NOT Found !!!", HttpStatus.NOT_FOUND);
	}
	
	@PutMapping("/update")
	public ResponseEntity<Employee> updateEmployee(@RequestBody Employee emp){
		Employee updatedEmp = empService.updateEmployee(emp);
		
		return updatedEmp==null
				? new ResponseEntity<>(HttpStatus.NOT_FOUND)
				: new ResponseEntity<>(updatedEmp, HttpStatus.OK);
	}
	
	@PatchMapping("/update/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Integer id, @RequestBody Map<String, Object> input){
		Employee updatedEmp = empService.updateEmployeeById(id, input);
		
		return updatedEmp==null
				? new ResponseEntity<>(HttpStatus.NOT_FOUND)
				: new ResponseEntity<>(updatedEmp, HttpStatus.OK);
	}
}
