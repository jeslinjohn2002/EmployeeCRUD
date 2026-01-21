package com.example.service;

import org.springframework.stereotype.Service;

import com.example.entity.Employee;
import com.example.repository.EmployeeRepository;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

   
    public Employee addEmployee(Employee emp) {
        if (repo.existsByEmail(emp.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        emp.setStatus("ACTIVE");
        return repo.save(emp);
    }


    public Employee getEmployeeById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }
    
    
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }


    
    public List<Employee> getActiveEmployees() {
        return repo.findByStatus("ACTIVE");
    }
    


    public List<Employee> getInActiveEmployees() {
        return repo.findByStatus("INACTIVE");
    }
    
    
   
    public Employee updateEmployee(Long id, Employee updated) {
        Employee emp = getEmployeeById(id);

        emp.setName(updated.getName());
        emp.setDepartment(updated.getDepartment());
        emp.setSalary(updated.getSalary());

        return repo.save(emp);
    }

    
    public void deleteEmployee(Long id) {
        Employee emp = getEmployeeById(id);
        emp.setStatus("INACTIVE");
        repo.save(emp);
    }
}