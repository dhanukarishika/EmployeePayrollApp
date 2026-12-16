package com.bridgelabz.employeepayrollapp.dto;

// ResponseDTO = the JSON object we send back for every request.
// message -> a short text for the client, data -> the record(s) or error details (can be null)
public class ResponseDTO {

    private String message;
    private Object data;

    public ResponseDTO(String message, Object data) {
        this.message = message;
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}
