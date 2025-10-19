package com.grace.exception; 

public class GraceException extends RuntimeException {
    public GraceException(String message) {
        super(message);
    }
    
    public GraceException(String message, Throwable cause){
        super(message, cause);
    }
}