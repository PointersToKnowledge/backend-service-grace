package com.grace.util;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


public class AuthUtil {
    public static String extractTokenFromHeader(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid authorization header");
        }
        
        return authHeader.substring(7); // remove "Bearer " 
    }
    
    public static String extractPlayerFromHeader(JwtUtil jwtUtil, String authHeader) {
        String token = extractTokenFromHeader(authHeader);
        return jwtUtil.extractUsername(token);
    }
}