package com.market.online.exception;

import com.market.online.dto.ResponseApi;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseApi<String>> handleException(Exception ex) {
        return new ResponseEntity<>(new ResponseApi<>("Error occurred", ex.getMessage()),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
