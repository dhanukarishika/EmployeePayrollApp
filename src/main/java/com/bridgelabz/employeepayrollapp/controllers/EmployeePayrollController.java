
package com.bridgelabz.employeepayrollapp.controllers;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.dto.ResponseDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employeepayrollservice")
public class EmployeePayrollController {

    @GetMapping({"", "/", "/get"})
    public ResponseEntity<ResponseDTO> getEmployeePayrollData() {
        EmployeePayrollData employee =
                new EmployeePayrollData(1, new EmployeePayrollDTO("Lisa", 2000));

        return ResponseEntity.ok(
                new ResponseDTO("Get Call Success", employee));
    }

    @GetMapping("/get/{empId}")
    public ResponseEntity<ResponseDTO> getEmployeePayrollData(
            @PathVariable int empId) {

        EmployeePayrollData employee =
                new EmployeePayrollData(empId, new EmployeePayrollDTO("Lisa", 2000));

        return ResponseEntity.ok(
                new ResponseDTO("Get Call Success", employee));
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> addEmployeePayrollData(
            @RequestBody EmployeePayrollDTO dto) {

        EmployeePayrollData employee =new EmployeePayrollData(1, dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDTO(
                        "Created Employee Payroll Data", employee));
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDTO> updateEmployeePayrollData(
            @RequestBody EmployeePayrollDTO dto) {

        EmployeePayrollData employee =new EmployeePayrollData(1, dto);

        return ResponseEntity.ok(
                new ResponseDTO(
                        "Updated Employee Payroll Data", employee));
    }

    @DeleteMapping("/delete/{empId}")
    public ResponseEntity<ResponseDTO> deleteEmployeePayrollData(
            @PathVariable int empId) {

        return ResponseEntity.ok(
                new ResponseDTO("Deleted Employee Payroll Data", empId));
    }
}
