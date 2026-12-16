package com.bridgelabz.employeepayrollapp.services;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;
import org.springframework.stereotype.Service;

@Service
public class EmployeePayrollService
        implements IEmployeePayrollService {

    @Override
    public EmployeePayrollData getEmployeePayrollData() {
        return new EmployeePayrollData(
                1, new EmployeePayrollDTO("Lisa", 2000));
    }

    @Override
    public EmployeePayrollData getEmployeePayrollDataById(int empId) {
        return new EmployeePayrollData(
                empId, new EmployeePayrollDTO("Lisa", 2000));
    }

    @Override
    public EmployeePayrollData createEmployeePayrollData(
            EmployeePayrollDTO dto) {
        return new EmployeePayrollData(1, dto);
    }

    @Override
    public EmployeePayrollData updateEmployeePayrollData(
            EmployeePayrollDTO dto) {
        return new EmployeePayrollData(1, dto);
    }

    @Override
    public void deleteEmployeePayrollData(int empId) {
        // Actual deletion will be implemented in UC5.
    }
}