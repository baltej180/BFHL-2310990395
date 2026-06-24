package com.pranav.bfhl_api.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.ResponseEntity;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handle(Exception e){

        return ResponseEntity.badRequest()
                .body(Map.of(
                        "is_success",false,
                        "message",e.getMessage()
                ));
    }
}
