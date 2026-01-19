
package com.bancosangue.exception;

import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class ApiExceptionHandler {

 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<String> validation() {
   return ResponseEntity.badRequest().body("Dados inválidos");
 }

 @ExceptionHandler(Exception.class)
 public ResponseEntity<String> generic() {
   return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
     .body("Erro interno");
 }
}