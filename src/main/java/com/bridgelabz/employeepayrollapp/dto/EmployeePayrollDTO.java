
package com.bridgelabz.employeepayrollapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class EmployeePayrollDTO {

    @NotBlank(message = "Name must not be empty")
    @Size(min = 3, message = "Name must have at least 3 characters")
    private String name;

    @Positive(message = "Salary must be greater than 0")
    private long salary;

    public EmployeePayrollDTO() {
    }

    public EmployeePayrollDTO(String name, long salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getSalary() {
        return salary;
    }

    public void setSalary(long salary) {
        this.salary = salary;
    }
}

