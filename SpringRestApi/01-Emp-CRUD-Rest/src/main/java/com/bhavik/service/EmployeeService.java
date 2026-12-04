package com.bhavik.service;

import java.util.List;

import com.bhavik.entity.Employee;

public interface EmployeeService {
	public Employee fetchEmployeeById(Integer id);
	public List<Employee> fetchAllEmployee();
	public Employee saveEmployee(Employee emp);
}
