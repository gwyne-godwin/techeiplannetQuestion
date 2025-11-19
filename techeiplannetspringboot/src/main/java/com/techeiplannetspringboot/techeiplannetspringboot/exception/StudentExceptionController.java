/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.techeiplannetspringboot.techeiplannetspringboot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 *
 * @author godwin
 */

@ControllerAdvice
public class StudentExceptionController {
    
    
    @ExceptionHandler(value = StudentNotFoundException.class)
        public ResponseEntity<Object> exception(StudentNotFoundException exception) 
        {
            return new ResponseEntity<>("Student not found", HttpStatus.NOT_FOUND);
        }
    
}
