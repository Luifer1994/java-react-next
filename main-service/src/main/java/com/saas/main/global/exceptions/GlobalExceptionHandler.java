package com.saas.main.global.exceptions;

import com.saas.main.global.utils.HttpResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import org.springframework.security.access.AccessDeniedException;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Object> handleResourceNotFound(ResourceNotFoundException ex) {
        log.warn("Resource not found: {}", ex.getMessage());
        return HttpResponse.send(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler({ NoHandlerFoundException.class, NoResourceFoundException.class })
    public ResponseEntity<Object> handleNotFound(Exception ex) {
        log.warn("Route not found: {}", ex.getMessage());
        return HttpResponse.send("Route not found", HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Object> handleJsonError(HttpMessageNotReadableException ex) {
        log.error("Malformed JSON: {}", ex.getMessage());
        
        Throwable cause = ex.getCause();
        if (cause instanceof com.fasterxml.jackson.databind.exc.InvalidFormatException) {
            com.fasterxml.jackson.databind.exc.InvalidFormatException ifx = (com.fasterxml.jackson.databind.exc.InvalidFormatException) cause;
            if (ifx.getPath() != null && !ifx.getPath().isEmpty()) {
                String fieldName = toSnakeCase(ifx.getPath().get(0).getFieldName());
                return HttpResponse.send("Invalid value for field '" + fieldName + "'. Expected " + ifx.getTargetType().getSimpleName(), HttpStatus.UNPROCESSABLE_ENTITY);
            }
        } else if (cause instanceof com.fasterxml.jackson.databind.exc.MismatchedInputException) {
            com.fasterxml.jackson.databind.exc.MismatchedInputException mie = (com.fasterxml.jackson.databind.exc.MismatchedInputException) cause;
             if (mie.getPath() != null && !mie.getPath().isEmpty()) {
                String fieldName = toSnakeCase(mie.getPath().get(0).getFieldName());
                return HttpResponse.send("Invalid data type for field '" + fieldName + "'. Expected " + mie.getTargetType().getSimpleName(), HttpStatus.UNPROCESSABLE_ENTITY);
            }
        }
        
        return HttpResponse.send("Malformed JSON request. Please check your request body.", HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Object> handleDbConflict(DataIntegrityViolationException ex) {
        log.warn("DB Conflict: {}", ex.getMostSpecificCause().getMessage());
        return HttpResponse.send("Database conflict or constraint violation", HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(toSnakeCase(error.getField()), error.getDefaultMessage())
        );
        return HttpResponse.send("Validation failed", HttpStatus.UNPROCESSABLE_ENTITY, errors);
    }

    private String toSnakeCase(String input) {
        if (input == null) return null;
        return input.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase();
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Object> handleAccessDenied(AccessDeniedException ex) {
        log.warn("Access denied: {}", ex.getMessage());
        return HttpResponse.send("Access denied", HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneralException(Exception ex) {
        log.error("Critical Error: {} - {}", ex.getClass().getName(), ex.getMessage());
        return HttpResponse.send("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
