package com.invest.demo.exceptions.controller;

import com.invest.demo.exceptions.ExternalApiException;
import com.invest.demo.exceptions.InvalidParameterException;
import com.invest.demo.exceptions.ResourceNotFoundException;
import com.invest.demo.exceptions.utils.StandardError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.Instant;

@RestControllerAdvice
public class ResourceExceptionHandler {

    private ResponseEntity<StandardError> buildErrorResponse(HttpStatus status, String error, String message, HttpServletRequest request) {
        StandardError err = new StandardError(Instant.now(), status.value(), error, message, request.getRequestURI());
        return ResponseEntity.status(status).body(err);
    }


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<StandardError> handleResourceNotFoundException(ResourceNotFoundException e, HttpServletRequest request) {
        String error = "Search not found.";
        HttpStatus status = HttpStatus.NOT_FOUND;
        return buildErrorResponse(status, error, e.getMessage(), request);
    }
    @ExceptionHandler(ExternalApiException.class)
    public ResponseEntity<StandardError> handleExternalApiException(ExternalApiException e, HttpServletRequest request) {
        String error = "Error to contact external API.";
        HttpStatus status = HttpStatus.BAD_GATEWAY;
        return buildErrorResponse(status, error, e.getMessage(), request);
    }
    @ExceptionHandler(InvalidParameterException.class)
    public ResponseEntity<StandardError> handleInvalidParameterException(InvalidParameterException e, HttpServletRequest request) {
        String error = "Invalid Arguments.";
        HttpStatus status = HttpStatus.BAD_REQUEST;
        return buildErrorResponse(status, error, e.getMessage(), request);
    }
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<StandardError> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e, HttpServletRequest request) {
        String error = "Invalid Date Format.";
        HttpStatus status = HttpStatus.BAD_REQUEST;
        return buildErrorResponse(status, error, e.getMessage(), request);
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<StandardError> handleHttpMessageNotReadableException (HttpMessageNotReadableException e, HttpServletRequest request) {
        String error = "Invalid JSON Format.";
        HttpStatus status = HttpStatus.BAD_REQUEST;
        return buildErrorResponse(status, error, e.getMessage(), request);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<StandardError> handleException (Exception e, HttpServletRequest request) {
        String error = "Internal Server Error";
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        return buildErrorResponse(status, error, "Unexpected Server Error.", request);
    }

}
