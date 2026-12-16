package com.bridgelabz.employeepayrollapp.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.bridgelabz.employeepayrollapp.exceptions.GlobalExceptionHandler;
import com.bridgelabz.employeepayrollapp.exceptions.EmployeePayrollNotFoundException;
import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;
import com.bridgelabz.employeepayrollapp.services.EmployeePayrollService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Mockito creates a fake (mock) service, so we test only the controller
@ExtendWith(MockitoExtension.class)
class EmployeePayrollControllerTest {

    @Mock
    private EmployeePayrollService service;

    @InjectMocks
    private EmployeePayrollController controller;

    private MockMvc mockMvc;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).setControllerAdvice(new GlobalExceptionHandler()).build();
    }

    private EmployeePayrollDTO validDto() {
        return new EmployeePayrollDTO("Asha", 50000L);
    }

    private EmployeePayrollDTO validDto2() {
        return new EmployeePayrollDTO("Asha Rao", 65000L);
    }

    // ---------------- positive scenarios ----------------

    @Test
    void getAll_returns200AndList() throws Exception {
        when(service.getAll()).thenReturn(List.of(new EmployeePayrollData(1, validDto())));

        mockMvc.perform(get("/employeepayrollservice/get"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Get call success"))
                .andExpect(jsonPath("$.data[0].name").value("Asha"));
    }

    @Test
void getAll_baseUrl_returns200() throws Exception {
    when(service.getAll()).thenReturn(List.of());

    mockMvc.perform(get("/employeepayrollservice"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data").isArray());
}

@Test
void getAll_rootPath_returns200() throws Exception {
    when(service.getAll()).thenReturn(List.of());

    mockMvc.perform(get("/employeepayrollservice/"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data").isArray());
}
    @Test
    void getById_existingId_returns200() throws Exception {
        when(service.getById(1)).thenReturn(new EmployeePayrollData(1, validDto()));

        mockMvc.perform(get("/employeepayrollservice/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Get call success for id: 1"))
                .andExpect(jsonPath("$.data.employeeId").value(1));
    }

    @Test
    void create_validInput_returns201() throws Exception {
        when(service.create(any(EmployeePayrollDTO.class))).thenReturn(new EmployeePayrollData(1, validDto()));

        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validDto())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("Created successfully"))
                .andExpect(jsonPath("$.data.employeeId").value(1))
                .andExpect(jsonPath("$.data.name").value("Asha"));
    }

    @Test
    void update_validInput_returns200() throws Exception {
        when(service.update(eq(1), any(EmployeePayrollDTO.class))).thenReturn(new EmployeePayrollData(1, validDto2()));

        mockMvc.perform(put("/employeepayrollservice/update/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validDto2())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Updated successfully for id: 1"))
                .andExpect(jsonPath("$.data.name").value("Asha Rao"));
    }

    @Test
    void delete_existingId_returns200() throws Exception {
        when(service.delete(1)).thenReturn(new EmployeePayrollData(1, validDto()));

        mockMvc.perform(delete("/employeepayrollservice/delete/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Deleted successfully for id: 1"));
    }

    // ---------------- negative scenarios ----------------

    @Test
    void create_invalidInput_returns400AndDoesNotCallService() throws Exception {
        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"salary\":-100}"))
                .andExpect(status().isBadRequest());

        verify(service, never()).create(any(EmployeePayrollDTO.class));
    }

    @Test
    void update_invalidInput_returns400AndDoesNotCallService() throws Exception {
        mockMvc.perform(put("/employeepayrollservice/update/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"salary\":-100}"))
                .andExpect(status().isBadRequest());

        verify(service, never()).update(anyInt(), any(EmployeePayrollDTO.class));
    }

    @Test
    void getById_missingId_returns404() throws Exception {
        when(service.getById(99)).thenThrow(new EmployeePayrollNotFoundException("EmployeePayroll not found with id: 99"));

        mockMvc.perform(get("/employeepayrollservice/get/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("EmployeePayroll not found with id: 99"));
    }

    @Test
    void update_missingId_returns404() throws Exception {
        when(service.update(eq(99), any(EmployeePayrollDTO.class)))
                .thenThrow(new EmployeePayrollNotFoundException("EmployeePayroll not found with id: 99"));

        mockMvc.perform(put("/employeepayrollservice/update/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validDto())))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("EmployeePayroll not found with id: 99"));
    }

    @Test
    void delete_missingId_returns404() throws Exception {
        when(service.delete(99)).thenThrow(new EmployeePayrollNotFoundException("EmployeePayroll not found with id: 99"));

        mockMvc.perform(delete("/employeepayrollservice/delete/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("EmployeePayroll not found with id: 99"));
    }

    @Test
    void create_invalidInput_returnsFieldErrorsInResponse() throws Exception {
        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"salary\":-100}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.data").isNotEmpty());
    }

    @Test
    void create_malformedJson_returns400() throws Exception {
        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ this is not json"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Invalid or missing request body"));
    }

    @Test
    void create_missingBody_returns400() throws Exception {
        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getById_textInsteadOfNumber_returns400() throws Exception {
        mockMvc.perform(get("/employeepayrollservice/get/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Invalid value for parameter: id"));
    }
}
