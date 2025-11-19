/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.techeiplannetspringboot.techeiplannetspringboot;

import com.techeiplannetspringboot.techeiplannetspringboot.dto.StudentReportDTO;
import com.techeiplannetspringboot.techeiplannetspringboot.entity.Student;
import com.techeiplannetspringboot.techeiplannetspringboot.repository.StudentRepository;
import com.techeiplannetspringboot.techeiplannetspringboot.services.StudentService;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
//import org.springdoc.core.converters.models.Pageable;

/**
 *
 * @author godwin
 */
@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {
    
    
    @Mock
    StudentRepository repo;
    @InjectMocks
    StudentService service;
    @Test
    void meanMedianModeAreCalculated() {
        Student s = new Student();
        s.setId(1L);
        s.setName("Alice");
        s.setMath(10.0); s.setEnglish(20.0); s.setPhysics(20.0);
        s.setChemistry(30.0); s.setBiology(40.0);
        when(repo.findAll(any(Pageable.class)))
                .thenReturn(new
        PageImpl<>(List.of(s)));
        var page = service.report(null, 0, 10);
        StudentReportDTO dto = page.getContent().get(0);
        assertEquals(24.0, dto.getMean(), 0.001);
        assertEquals(20.0, dto.getMedian(), 0.001);
        assertEquals(20.0, dto.getMode(), 0.001);
    }
    
    
    
    
}
