
package com.bridgelabz.employeepayrollapp.model;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EmployeePayrollDataTest {

    @Test
    void constructor_copiesEmployeeIdAndDtoValues() {
        EmployeePayrollDTO dto = new EmployeePayrollDTO("Asha", 50000L);

        EmployeePayrollData model = new EmployeePayrollData(5, dto);

        assertEquals(5, model.getEmployeeId());
        assertEquals("Asha", model.getName());
        assertEquals(50000L, model.getSalary());
    }

    @Test
    void setters_updateTheValues() {
        EmployeePayrollData model = new EmployeePayrollData();

        model.setEmployeeId(2);
        model.setName("Asha Rao");
        model.setSalary(65000L);

        assertEquals(2, model.getEmployeeId());
        assertEquals("Asha Rao", model.getName());
        assertEquals(65000L, model.getSalary());
    }

    @Test
    void defaultConstructor_startsWithEmployeeIdZero() {
        EmployeePayrollData model = new EmployeePayrollData();
        assertEquals(0, model.getEmployeeId());
    }
}

