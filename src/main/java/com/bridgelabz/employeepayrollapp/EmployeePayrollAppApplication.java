package com.bridgelabz.employeepayrollapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
// It starts Spring Boot and scans this package (and sub-packages) for our classes.
@SpringBootApplication
public class EmployeePayrollAppApplication {

    public static void main(String[] args) {
        // Starts the embedded Tomcat server and the whole Spring application
        SpringApplication.run(EmployeePayrollAppApplication.class, args);
    }
}
