package com.bhavik.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bhavik.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
