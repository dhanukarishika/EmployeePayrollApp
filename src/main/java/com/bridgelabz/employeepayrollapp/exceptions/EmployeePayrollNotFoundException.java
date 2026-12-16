package com.bridgelabz.employeepayrollapp.exceptions;

// Our own exception. The service throws it when an id does not exist.
public class EmployeePayrollNotFoundException extends RuntimeException {

    public EmployeePayrollNotFoundException(String message) {
        super(message);
    }
}
