package com.bridgelabz.employeepayrollapp.services;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.exceptions.EmployeePayrollNotFoundException;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeePayrollService implements IEmployeePayrollService {

    // In-memory storage. Data is lost when the application stops (no database yet).
    private final List<EmployeePayrollData> records = new ArrayList<>();

    // Next id to give. It only goes up, so a deleted id is never reused.
    private int nextId = 1;

    // READ all: return a copy so outside code cannot change our list by mistake
    @Override
    public List<EmployeePayrollData> getAll() {
        return new ArrayList<>(records);
    }

    // READ one: search the list, or throw our exception if the id is not there
    @Override
    public EmployeePayrollData getById(int id) {
        for (EmployeePayrollData record : records) {
            if (record.getEmployeeId() == id) {
                return record;
            }
        }
        throw new EmployeePayrollNotFoundException("EmployeePayroll not found with id: " + id);
    }

    // CREATE: give a new id, add to the list
    @Override
    public EmployeePayrollData create(EmployeePayrollDTO dto) {
        EmployeePayrollData model = new EmployeePayrollData(nextId, dto);
        nextId++;
        records.add(model);
        return model;
    }

    // UPDATE: find the record (404 if missing) and copy the new values into it
    @Override
    public EmployeePayrollData update(int id, EmployeePayrollDTO dto) {
        EmployeePayrollData existing = getById(id);
        existing.setName(dto.getName());
        existing.setSalary(dto.getSalary());
        return existing;
    }

    // DELETE: find the record (404 if missing) and remove it from the list
    @Override
    public EmployeePayrollData delete(int id) {
        EmployeePayrollData existing = getById(id);
        records.remove(existing);
        return existing;
    }
}
