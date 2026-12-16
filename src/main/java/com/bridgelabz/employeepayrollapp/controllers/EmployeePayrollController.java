package com.bridgelabz.employeepayrollapp.controllers;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.dto.ResponseDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;
import com.bridgelabz.employeepayrollapp.services.EmployeePayrollService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// The controller only receives the request and sends the response.
// All the real work is done by the service.
@RestController
@RequestMapping("/employeepayrollservice")
public class EmployeePayrollController {

    private final EmployeePayrollService service;

    // Constructor injection: Spring automatically gives us the EmployeePayrollService object
    public EmployeePayrollController(EmployeePayrollService service) {
        this.service = service;
    }

    // GET all records -> 200 OK
    @GetMapping({"", "/", "/get"})
    public ResponseEntity<ResponseDTO> getAll() {
        List<EmployeePayrollData> records = service.getAll();
        ResponseDTO response = new ResponseDTO("Get call success", records);
        return ResponseEntity.ok(response);
    }

    // GET one record by id -> 200 OK (or 404 if the id does not exist)
    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseDTO> getById(@PathVariable int id) {
        EmployeePayrollData model = service.getById(id);
        ResponseDTO response = new ResponseDTO("Get call success for id: " + id, model);
        return ResponseEntity.ok(response);
    }

    // POST = create a new record -> 201 CREATED. @Valid checks the DTO rules (invalid -> 400)
    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> create(@Valid @RequestBody EmployeePayrollDTO dto) {
        EmployeePayrollData model = service.create(dto);
        ResponseDTO response = new ResponseDTO("Created successfully", model);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // PUT = update an existing record -> 200 OK (or 404 if the id does not exist)
    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> update(@PathVariable int id, @Valid @RequestBody EmployeePayrollDTO dto) {
        EmployeePayrollData model = service.update(id, dto);
        ResponseDTO response = new ResponseDTO("Updated successfully for id: " + id, model);
        return ResponseEntity.ok(response);
    }

    // DELETE a record -> 200 OK (or 404 if the id does not exist)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDTO> delete(@PathVariable int id) {
        service.delete(id);
        ResponseDTO response = new ResponseDTO("Deleted successfully for id: " + id, null);
        return ResponseEntity.ok(response);
    }
}
