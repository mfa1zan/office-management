package com.example.office_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.office_management.entity.Employee;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByDepartmentId(Long departmentId);
}
