package com.bridgelabz.employeepayrollapp.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ResponseDTOTest {

    @Test
    void constructor_setsMessageAndData() {
        ResponseDTO response = new ResponseDTO("Done", "some data");

        assertEquals("Done", response.getMessage());
        assertEquals("some data", response.getData());
    }

    @Test
    void data_canBeNull() {
        ResponseDTO response = new ResponseDTO("No data", null);
        assertNull(response.getData());
    }

    @Test
    void setters_changeTheValues() {
        ResponseDTO response = new ResponseDTO("old", null);

        response.setMessage("new");
        response.setData(42);

        assertEquals("new", response.getMessage());
        assertEquals(42, response.getData());
    }
}
