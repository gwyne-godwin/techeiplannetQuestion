/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.techeiplannetspringboot.techeiplannetspringboot.repository;

import com.techeiplannetspringboot.techeiplannetspringboot.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author godwin
 */
public interface StudentRepository extends JpaRepository<Student, Long>{
    
    Page<Student> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
