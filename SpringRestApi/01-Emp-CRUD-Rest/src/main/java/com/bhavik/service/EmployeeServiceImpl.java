package com.bhavik.service;

import java.util.List;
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
		
		if(opt.isPresent()) {
			return opt.get();
		}
		else return null;
	}

	@Override
	public List<Employee> fetchAllEmployee() {
		return employeeRepository.findAll();
	}

	@Override
	public Employee saveEmployee(Employee emp) {
		if(employeeRepository.existsById(emp.getEmpno())) {
			return null;
		}
		else return employeeRepository.save(emp);	
	}
}
