package com.bhavik.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bhavik.entity.Employee;
import com.bhavik.repository.EmployeeRepository;

@Service("empService")
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override
	public Employee fetchEmployeeById(Integer id) {
		Optional<Employee> opt = employeeRepository.findById(id);
		return opt.isPresent() ? opt.get() : null;
		/*
		 * if(opt.isPresent()) { 
		 * 		return opt.get(); 
		 * } 
		 * else return null;
		 */
	}

	@Override
	public List<Employee> fetchAllEmployee() {
		return employeeRepository.findAll();
	}

	@Override
	public Employee saveEmployee(Employee emp) {
		return employeeRepository.existsById(emp.getEmpno()) ? null : employeeRepository.save(emp);
	}

	@Override
	public boolean deleteEmployee(Integer id) {
		if(employeeRepository.existsById(id)) {
			employeeRepository.deleteById(id);
			return true;
		}
		else return false;
	}

	@Override
	public Employee updateEmployee(Employee emp) {
		if(employeeRepository.existsById(emp.getEmpno())) {
			return employeeRepository.save(emp);
		}
		else return null;
	}

	@Override
	public Employee updateEmployeeById(Integer id, Map<String, Object> input) {
		if(employeeRepository.existsById(id)) {
			Double salary = (Double)input.get("salary");
			Integer deptno = (Integer)input.get("deptno");
			
			int rowsAffected = employeeRepository.partialUpdateEmployee(salary, deptno, id);
			
			if(rowsAffected == 0) return null;
			else {
				return employeeRepository.findById(id).get();
			}
		}
		else return null;		
	}
	
}
