package com.tp.contenedores.infrastructure.web;

import com.tp.contenedores.domain.exceptions.InvalidEntityException;
import com.tp.contenedores.domain.exceptions.NotFoundException;
import com.tp.contenedores.domain.exceptions.NothingToUpdateException;
import com.tp.contenedores.domain.exceptions.NullIdException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFoundException(NotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "timestamp", LocalDateTime.now(),
                "status", 404,
                "error", "Not Found",
                "message", ex.getMessage()
        ));
    }

    @ExceptionHandler(NothingToUpdateException.class)
    public ResponseEntity<Map<String, Object>> handleNotFoundException(NothingToUpdateException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                "timestamp", LocalDateTime.now(),
                "status", 400,
                "error", "BAD REQUEST",
                "message", ex.getMessage()
        ));
    }

    @ExceptionHandler(NullIdException.class)
    public ResponseEntity<Map<String, Object>> handleNotFoundException(NullIdException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                "timestamp", LocalDateTime.now(),
                "status", 400,
                "error", "BAD REQUEST",
                "message", ex.getMessage()
        ));
    }


    @ExceptionHandler(InvalidEntityException.class)
    public ResponseEntity<Map<String, Object>> handleNotFoundException(InvalidEntityException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                "timestamp", LocalDateTime.now(),
                "status", 400,
                "error", "BAD REQUEST",
                "message", ex.getMessage()
        ));
    }

}