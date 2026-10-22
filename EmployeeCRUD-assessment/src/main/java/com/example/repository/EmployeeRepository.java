
package com.example.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Find employees by status: ACTIVE or INACTIVE
    List<Employee> findByStatus(String status);

    // Check whether an email already exists
    boolean existsByEmail(String email);

    boolean existsByEmailIgnoreCase(String email);

    // Find an employee by email, ignoring uppercase/lowercase
    Optional<Employee> findByEmailIgnoreCase(String email);

    // Search employees by name, ignoring uppercase/lowercase
    List<Employee> findByNameContainingIgnoreCase(String name);

    // Retrieve employees with pagination
    Page<Employee> findByStatus(String status, Pageable pageable);
}
