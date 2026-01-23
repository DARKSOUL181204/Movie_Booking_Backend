package com.BoxOffice.Movie.Exceptions;

import com.BoxOffice.Movie.Response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

        // 1. Handle "Not Found" (404)
        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ApiResponse> handleNotFound(ResourceNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(ex.getMessage(), null));
        }

        // 2. Handle "Already Exists" (409)
        @ExceptionHandler(AlreadyExistException.class)
        public ResponseEntity<ApiResponse> handleAlreadyExists(AlreadyExistException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new ApiResponse(ex.getMessage(), null));
        }

        // 3. Handle Generic Crashes (500)
        @ExceptionHandler(Exception.class)
        public ResponseEntity<ApiResponse> handleGlobalException(Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("Internal Server Error: " + ex.getMessage(), null));
        }
}

