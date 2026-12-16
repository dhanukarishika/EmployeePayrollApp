package com.bridgelabz.employeepayrollapp.services;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.exceptions.EmployeePayrollNotFoundException;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EmployeePayrollServiceTest {

    private EmployeePayrollService service;

    @BeforeEach
    void setUp() {
        // A new service (with a new empty ArrayList) for every test
        service = new EmployeePayrollService();
    }

    private EmployeePayrollDTO validDto() {
        return new EmployeePayrollDTO("Asha", 50000L);
    }

    private EmployeePayrollDTO validDto2() {
        return new EmployeePayrollDTO("Asha Rao", 65000L);
    }

    // ---------------- positive scenarios ----------------

    @Test
    void getAll_whenNothingCreated_returnsEmptyList() {
        assertTrue(service.getAll().isEmpty());
    }

    @Test
    void create_firstRecordGetsIdOne() {
        EmployeePayrollData model = service.create(validDto());

        assertEquals(1, model.getEmployeeId());
        assertEquals("Asha", model.getName());
    }

    @Test
    void create_eachRecordGetsNewId() {
        EmployeePayrollData first = service.create(validDto());
        EmployeePayrollData second = service.create(validDto2());

        assertEquals(1, first.getEmployeeId());
        assertEquals(2, second.getEmployeeId());
    }

    @Test
    void getAll_returnsAllCreatedRecords() {
        service.create(validDto());
        service.create(validDto2());

        assertEquals(2, service.getAll().size());
    }

    @Test
    void getById_existingId_returnsRecord() {
        service.create(validDto());

        EmployeePayrollData found = service.getById(1);

        assertEquals(1, found.getEmployeeId());
        assertEquals("Asha", found.getName());
    }

    @Test
    void update_existingId_changesValuesAndKeepsId() {
        service.create(validDto());

        EmployeePayrollData updated = service.update(1, validDto2());

        assertEquals(1, updated.getEmployeeId());
        assertEquals("Asha Rao", updated.getName());
        assertEquals("Asha Rao", service.getById(1).getName());
    }

    @Test
    void delete_existingId_removesRecord() {
        service.create(validDto());

        service.delete(1);

        assertTrue(service.getAll().isEmpty());
    }

    @Test
    void create_afterDelete_doesNotReuseOldId() {
        service.create(validDto());
        service.delete(1);

        EmployeePayrollData model = service.create(validDto2());

        assertEquals(2, model.getEmployeeId());
    }

    // ---------------- negative scenarios ----------------

    @Test
    void getById_missingId_throwsNotFound() {
        assertThrows(EmployeePayrollNotFoundException.class, () -> service.getById(99));
    }

    @Test
    void update_missingId_throwsNotFound() {
        assertThrows(EmployeePayrollNotFoundException.class, () -> service.update(99, validDto()));
    }

    @Test
    void delete_missingId_throwsNotFound() {
        assertThrows(EmployeePayrollNotFoundException.class, () -> service.delete(99));
    }

    @Test
    void getById_afterDelete_throwsNotFound() {
        service.create(validDto());
        service.delete(1);

        assertThrows(EmployeePayrollNotFoundException.class, () -> service.getById(1));
    }

    @Test
    void notFoundException_carriesTheMessage() {
        EmployeePayrollNotFoundException ex = assertThrows(EmployeePayrollNotFoundException.class, () -> service.getById(5));
        assertEquals("EmployeePayroll not found with id: 5", ex.getMessage());
    }
}
