package com.example.office_management.service;

import com.example.office_management.entity.Department;
import com.example.office_management.entity.Employee;
import com.example.office_management.repository.DepartmentRepository;
import com.example.office_management.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public DepartmentService(DepartmentRepository departmentRepository, EmployeeRepository employeeRepository){
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    public List<Department> getAllDepartments(){
        return departmentRepository.findAll();
    }

    public Optional<Department> getDepartmentById(Long id){
        return departmentRepository.findById(id);
    }

    public Department createDepartment(Department department){
        return departmentRepository.save(department);
    }

    public Department updateDepartment( Long id, Department department){
        Department updateDepartment = departmentRepository.findById(id).orElseThrow(()->  new RuntimeException("Department does not exists."));

        updateDepartment.setName(department.getName());

        return departmentRepository.save(updateDepartment);
    }

    public String deleteDepartment(Long id){
        if(!departmentRepository.existsById(id)){
            throw new RuntimeException(("Department does not exists."));
        }

        departmentRepository.deleteById(id);
        return "Department Deleted";
    }

    public List<Employee> getEmployeesByDepartmentId(Long departmentId){
        departmentRepository.findById(departmentId).orElseThrow(()-> new RuntimeException("Department not found."));
        return employeeRepository.findByDepartmentId(departmentId);
    }
}
