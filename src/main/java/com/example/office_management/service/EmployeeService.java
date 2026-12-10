package com.example.office_management.service;

import com.example.office_management.entity.Department;
import com.example.office_management.entity.Employee;
import com.example.office_management.repository.EmployeeRepository;
import com.example.office_management.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository){
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public Employee createEmployee(Employee employee){
        Long departmentId = employee.getDepartment().getId();
        Department department = departmentRepository.findById(departmentId).orElseThrow(()->new RuntimeException("Department not found."));
        employee.setDepartment(department);
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long Id){
        return employeeRepository.findById(Id);
    }
    public Employee updateEmployee(Long Id, Employee updateEmployee){
        Employee employee = employeeRepository.findById(Id).orElseThrow(() -> new RuntimeException("User Does Not Exists"));
        employee.setName(updateEmployee.getName());
        employee.setEmail(updateEmployee.getEmail());
        employee.setSalary(updateEmployee.getSalary());

        return employeeRepository.save(employee);
    }

    public void deleteEmployee(Long Id){
        if(!employeeRepository.existsById(Id)){
            throw new RuntimeException("Employee not found");
        }
        employeeRepository.deleteById(Id);
    }


    public Employee assignDepartment(Long employeeId, Long departmentId){
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(()-> new RuntimeException("Employee not found."));
        Department department = departmentRepository.findById(departmentId).orElseThrow(()->new RuntimeException("Department not found."));

        employee.setDepartment(department);
        return employeeRepository.save(employee);
    }
}