package com.grace.dto.response;

public class SuccessResponse {
    public boolean success;
    public String message; 

    public SuccessResponse() {}
    
    public SuccessResponse(boolean success) {
        this.success = success;
    }

    public SuccessResponse(boolean success, String message) {
        this.success = success;
        this.message = message; 
    }
}