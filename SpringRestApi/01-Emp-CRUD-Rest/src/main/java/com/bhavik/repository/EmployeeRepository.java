package com.bhavik.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.bhavik.entity.Employee;

import jakarta.transaction.Transactional;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	@Query(value="update emp set salary=?1, deptno=?2 where empno=?3", nativeQuery = true)
	@Modifying
	@Transactional
	int partialUpdateEmployee(double salary, int deptno, int empno);
}
