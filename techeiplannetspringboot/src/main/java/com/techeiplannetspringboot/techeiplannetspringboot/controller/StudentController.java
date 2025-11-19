/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.techeiplannetspringboot.techeiplannetspringboot.controller;

import com.techeiplannetspringboot.techeiplannetspringboot.dto.StudentDTO;
import com.techeiplannetspringboot.techeiplannetspringboot.dto.StudentReportDTO;
import com.techeiplannetspringboot.techeiplannetspringboot.entity.Student;
import com.techeiplannetspringboot.techeiplannetspringboot.services.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author godwin
 */
@RestController
@RequestMapping("/api/students")
@Validated
public class StudentController {
    
    @Autowired
    private final StudentService service;
    
    public StudentController(StudentService service) 
    { 
        this.service = service; 
    }
    
    @Operation(summary = "Create a student with 5 subject scores")
    @PostMapping
    public ResponseEntity<Student> create(@Valid @RequestBody StudentDTO req) {
    Student s = service.createStudent(req);
    return ResponseEntity.ok(s);
    }
    
    
    @Operation(summary = "Get paginated student report with mean, median and mode")
    @GetMapping("/report")
    public ResponseEntity<Page<StudentReportDTO>> report(@RequestParam(required = false) String name,@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "10") int size) {
    
        Page<StudentReportDTO> p = service.report(name, page, size);
    
        return ResponseEntity.ok(p);
    }
    
    
    
    
}
