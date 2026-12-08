package com.bhavik.service;

import java.util.List;
import java.util.Map;

import com.bhavik.entity.Employee;

public interface EmployeeService {
	public Employee fetchEmployeeById(Integer id);
	public List<Employee> fetchAllEmployee();
	public Employee saveEmployee(Employee emp);
	public boolean deleteEmployee(Integer id);
	public Employee updateEmployee(Employee emp);
	public Employee updateEmployeeById(Integer id, Map<String, Object> input);
}
