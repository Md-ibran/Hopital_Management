package com.talibansari0104.HospitalManagementSystem.error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalErrorHandler {

     @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ApiError> handledUsernameNotFound(UsernameNotFoundException ex){
         ApiError apiError = new ApiError("Username nor found exception: " + ex.getMessage(), HttpStatus.NOT_FOUND);
         return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
     }

}
