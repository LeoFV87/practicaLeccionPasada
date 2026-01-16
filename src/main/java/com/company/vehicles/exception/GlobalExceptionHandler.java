package com.company.vehicles.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(RuntimeException e) {
        Map<String, String> response = new HashMap<>();
        
        // Revisamos el mensaje que lanzamos desde el Service
        String message = e.getMessage();

        if ("404".equals(message)) {
            response.put("message", "Vehicle not found");
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        if ("409".equals(message)) {
            response.put("message", "Vehicle already deleted"); // Mensaje descriptivo
            return new ResponseEntity<>(response, HttpStatus.CONFLICT);
        }

        if ("400".equals(message)) {
            response.put("message", "Invalid request data");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        // Error genérico por si acaso
        response.put("message", "Internal Server Error: " + message);
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}