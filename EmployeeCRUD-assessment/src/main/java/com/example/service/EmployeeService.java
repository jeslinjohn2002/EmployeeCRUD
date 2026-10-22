
package com.example.service;

import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.dto.EmployeeRequest;
import com.example.dto.EmployeeResponse;
import com.example.entity.Employee;
import com.example.exception.DuplicateResourceException;
import com.example.exception.ResourceNotFoundException;
import com.example.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    // Create an employee using validated DTO data
    @Transactional
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        validateEmployeeData(
                request.getName(),
                request.getEmail(),
                request.getDepartment(),
                request.getSalary()
        );

        String email = normalizeEmail(request.getEmail());
        checkDuplicateEmail(email, null);

        Employee employee = new Employee();
        employee.setName(request.getName().trim());
        employee.setEmail(email);
        employee.setDepartment(request.getDepartment().trim());
        employee.setSalary(request.getSalary());
        employee.setStatus("ACTIVE");

        return toResponse(repo.save(employee));
    }

    // Retrieve one employee as a DTO
    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeResponseById(Long id) {
        return toResponse(findEmployeeById(id));
    }

    // Retrieve all employees, optionally filtered by status
    @Transactional(readOnly = true)
    public List<EmployeeResponse> getEmployeeResponses(String status) {
        List<Employee> employees;

        if (status == null || status.isBlank()) {
            employees = repo.findAll();
        } else {
            String normalizedStatus =
                    status.trim().toUpperCase(Locale.ROOT);

            if (!normalizedStatus.equals("ACTIVE")
                    && !normalizedStatus.equals("INACTIVE")) {
                throw new IllegalArgumentException(
                        "Status must be ACTIVE or INACTIVE"
                );
            }

            employees = repo.findByStatus(normalizedStatus);
        }

        return employees.stream()
                .map(this::toResponse)
                .toList();
    }

    // Update an employee without changing their status
    @Transactional
    public EmployeeResponse updateEmployeeDetails(
            Long id, EmployeeRequest request) {

        validateEmployeeData(
                request.getName(),
                request.getEmail(),
                request.getDepartment(),
                request.getSalary()
        );

        Employee employee = findEmployeeById(id);

        String email = normalizeEmail(request.getEmail());
        checkDuplicateEmail(email, id);

        employee.setName(request.getName().trim());
        employee.setEmail(email);
        employee.setDepartment(request.getDepartment().trim());
        employee.setSalary(request.getSalary());

        return toResponse(repo.save(employee));
    }

    // Soft delete: mark the employee as INACTIVE
    @Transactional
    public void deleteEmployeeById(Long id) {
        Employee employee = findEmployeeById(id);
        employee.setStatus("INACTIVE");
        repo.save(employee);
    }

    private Employee findEmployeeById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Employee ID must be a positive number"
            );
        }

        return repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with ID: " + id
                        )
                );
    }

    private void checkDuplicateEmail(String email, Long currentId) {
        repo.findByEmailIgnoreCase(email).ifPresent(existing -> {
            if (currentId == null
                    || !existing.getId().equals(currentId)) {
                throw new DuplicateResourceException(
                        "An employee with this email already exists"
                );
            }
        });
    }

    private String normalizeEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "Email is required"
            );
        }

        return email.trim().toLowerCase(Locale.ROOT);
    }

    private void validateEmployeeData(
            String name,
            String email,
            String department,
            Double salary) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Employee name is required"
            );
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "Employee email is required"
            );
        }

        if (!email.trim().matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException(
                    "Please provide a valid email address"
            );
        }

        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException(
                    "Department is required"
            );
        }

        if (salary == null || !Double.isFinite(salary)
                || salary < 0) {
            throw new IllegalArgumentException(
                    "Salary must be a valid non-negative number"
            );
        }
    }

    private EmployeeResponse toResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getSalary(),
                employee.getStatus()
        );
    }

    // Existing methods used by Thymeleaf pages

    @Transactional
    public Employee addEmployee(Employee emp) {
        validateEmployeeData(
                emp.getName(),
                emp.getEmail(),
                emp.getDepartment(),
                emp.getSalary()
        );

        String email = normalizeEmail(emp.getEmail());
        checkDuplicateEmail(email, null);

        emp.setName(emp.getName().trim());
        emp.setEmail(email);
        emp.setDepartment(emp.getDepartment().trim());
        emp.setStatus("ACTIVE");

        return repo.save(emp);
    }

    @Transactional(readOnly = true)
    public Employee getEmployeeById(Long id) {
        return findEmployeeById(id);
    }

    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public List<Employee> getActiveEmployees() {
        return repo.findByStatus("ACTIVE");
    }

    @Transactional(readOnly = true)
    public List<Employee> getInActiveEmployees() {
        return repo.findByStatus("INACTIVE");
    }

    @Transactional
    public Employee updateEmployee(Long id, Employee updated) {
        validateEmployeeData(
                updated.getName(),
                updated.getEmail(),
                updated.getDepartment(),
                updated.getSalary()
        );

        Employee employee = findEmployeeById(id);

        String email = normalizeEmail(updated.getEmail());
        checkDuplicateEmail(email, id);

        employee.setName(updated.getName().trim());
        employee.setEmail(email);
        employee.setDepartment(updated.getDepartment().trim());
        employee.setSalary(updated.getSalary());

        return repo.save(employee);
    }

    @Transactional
    public void deleteEmployee(Long id) {
        deleteEmployeeById(id);
    }
}
