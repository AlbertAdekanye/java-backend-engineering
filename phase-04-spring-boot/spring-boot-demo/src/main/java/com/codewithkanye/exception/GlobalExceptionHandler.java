
package com.codewithkanye.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;
import org.springframework.web.bind.MethodArgumentNotValidException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleProductNotFound(
            ProductNotFoundException exception) {

        Map<String, Object> errorResponse = Map.of(
            "status", 404,
            "error", "Not Found",
            "message", exception.getMessage()
        );

        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(errorResponse);
    }

  
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String, Object>> handleValidationErrors(
          MethodArgumentNotValidException exception) {
          
      Map<String, Object> errors = new HashMap<>();
          
      errors.put("status", 400);
      errors.put("error", "Bad Request");
          
      String message = exception.getBindingResult()
          .getFieldErrors()
          .stream()
          .map(error -> error.getField() + ": " + error.getDefaultMessage())
          .findFirst()
          .orElse("Validation failed");
          
      errors.put("message", message);
          
      return ResponseEntity
          .status(HttpStatus.BAD_REQUEST)
          .body(errors);
  }

}
