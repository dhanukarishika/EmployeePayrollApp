package com.bridgelabz.employeepayrollapp.exceptions;

import com.bridgelabz.employeepayrollapp.dto.ResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.ArrayList;
import java.util.List;

// @RestControllerAdvice = one central place that turns exceptions into clean JSON error responses
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Id not found -> 404
    @ExceptionHandler(EmployeePayrollNotFoundException.class)
    public ResponseEntity<ResponseDTO> handleNotFound(EmployeePayrollNotFoundException ex) {
        ResponseDTO response = new ResponseDTO(ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    // @Valid failed (for example blank name) -> 400 with a list of what is wrong
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseDTO> handleValidation(MethodArgumentNotValidException ex) {
        List<String> errors = new ArrayList<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.add(error.getField() + ": " + error.getDefaultMessage());
        }
        ResponseDTO response = new ResponseDTO("Validation failed", errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // Body is missing or is not valid JSON -> 400
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ResponseDTO> handleUnreadableBody(HttpMessageNotReadableException ex) {
        ResponseDTO response = new ResponseDTO("Invalid or missing request body", null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // For example /get/abc where an id number was expected -> 400
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ResponseDTO> handleWrongType(MethodArgumentTypeMismatchException ex) {
        ResponseDTO response = new ResponseDTO("Invalid value for parameter: " + ex.getName(), null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
