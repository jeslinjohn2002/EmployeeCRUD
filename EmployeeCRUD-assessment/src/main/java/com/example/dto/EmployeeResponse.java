package com.example.dto;

/**
 * Data returned by the employee API. Keeps API output separate from JPA entity.
 */
public class EmployeeResponse {

    private Long id;
    private String name;
    private String email;
    private String department;
    private Double salary;
    private String status;

    public EmployeeResponse() {
    }

    public EmployeeResponse(Long id, String name, String email, String department,
                            Double salary, String status) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
