package com.bridgelabz.employeepayrollapp.services;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;

import java.util.List;

public interface IEmployeePayrollService {

    List<EmployeePayrollData> getAll();

    EmployeePayrollData getById(int id);

    EmployeePayrollData create(EmployeePayrollDTO dto);

    EmployeePayrollData update(int id, EmployeePayrollDTO dto);

    EmployeePayrollData delete(int id);
}
