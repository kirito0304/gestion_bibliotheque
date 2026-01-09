package com.example.Bookingbook.exeptions;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
@Hidden
@ControllerAdvice
public class GlobalExeption {

  @ExceptionHandler(NoSuchElementFoundException.class)
  public ResponseEntity<String> hundelNoSuchElementFoundException(NoSuchElementFoundException exception){
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
  }
}
