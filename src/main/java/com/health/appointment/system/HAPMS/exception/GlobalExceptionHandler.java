package com.health.appointment.system.HAPMS.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(NotFoundException e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "error","Not_FOUND",
                "message",e.getMessage()
        ));
    }

    @ExceptionHandler(BusinessRuleException.class)
    public ResponseEntity<Map<String,Object>> handleBusiness(BusinessRuleException e){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                "error","BUSINESS_RULE",
                "message",e.getMessage()
        ));
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> handleGeneric(Exception e, HttpServletRequest request) throws Exception {
        if (request.getRequestURI().startsWith("/v3/api-docs")) {
            throw e;
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "error","INTERNAL",
                "message",e.getMessage()
        ));
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException e){
        List<String> errors = e.getBindingResult().getFieldErrors()
                .stream()
                .map(ex -> ex.getField()+ ":" + ex.getDefaultMessage()).toList();

        return ResponseEntity.badRequest().body(Map.of(
                "error","VALIDATION",
                "messges", errors
        ));

    }


}
