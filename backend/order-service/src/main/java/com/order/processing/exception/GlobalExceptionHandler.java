package com.order.processing.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String,Object>> resourceNotFound(
            ResourceNotFoundException exception
    ) {

        Map<String,Object> response = new HashMap<>();

        response.put("time", LocalDateTime.now());

        response.put("message", exception.getMessage());

        response.put("status", HttpStatus.NOT_FOUND.value());


        return new ResponseEntity<>(
                response,
                HttpStatus.NOT_FOUND
        );

    }



    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> validationException(
            MethodArgumentNotValidException exception
    ) {

        Map<String,Object> response = new HashMap<>();

        response.put("time", LocalDateTime.now());

        response.put(
                "message",
                exception.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage()
        );

        response.put("status",400);


        return new ResponseEntity<>(
                response,
                HttpStatus.BAD_REQUEST
        );

    }




    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> globalException(
            Exception exception
    ) {

        Map<String,Object> response = new HashMap<>();

        response.put("time", LocalDateTime.now());

        response.put("message", exception.getMessage());

        response.put("status",500);


        return new ResponseEntity<>(
                response,
                HttpStatus.INTERNAL_SERVER_ERROR
        );

    }

}