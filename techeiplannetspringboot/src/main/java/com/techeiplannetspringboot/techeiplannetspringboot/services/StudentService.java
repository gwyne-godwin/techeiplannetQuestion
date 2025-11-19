/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.techeiplannetspringboot.techeiplannetspringboot.services;

import com.techeiplannetspringboot.techeiplannetspringboot.dto.StudentDTO;
import com.techeiplannetspringboot.techeiplannetspringboot.dto.StudentReportDTO;
import com.techeiplannetspringboot.techeiplannetspringboot.entity.Student;
import com.techeiplannetspringboot.techeiplannetspringboot.repository.StudentRepository;
import com.techeiplannetspringboot.techeiplannetspringboot.utility.CalculateScore;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

/**
 *
 * @author godwin
 */
@Service
public class StudentService {
    
    
    private final StudentRepository repo;
    
public StudentService(StudentRepository repo)
{ 
    this.repo = repo; 
}

public Student createStudent(StudentDTO req) {
Student s = new Student();
s.setName(req.getName());
s.setMath(req.getMath());
s.setEnglish(req.getEnglish());
s.setPhysics(req.getPhysics());
s.setChemistry(req.getChemistry());
s.setBiology(req.getBiology());
return repo.save(s);
}



public Page<StudentReportDTO> report(String nameFilter, int page, int size) 
{
    Pageable p = PageRequest.of(page, size, Sort.by("id"));
    Page<Student> studentsPage;
    if (nameFilter == null || nameFilter.isBlank()) {
    studentsPage = repo.findAll(p);
    } 
    else 
    {

        //query method)
        studentsPage = repo.findAll(p).map(s -> s).map(s->s); 
        //same; filtering below
    }
    
    List<StudentReportDTO> dtos = (List<StudentReportDTO>) studentsPage.getContent()
            .stream()
            .filter(s -> nameFilter == null ||
             s.getName().toLowerCase().contains(nameFilter.toLowerCase()))
            .map(this::toReport)
            .collect(Collectors.toList());
            //.collect(Collectors.toList());
            return new PageImpl<>(dtos, p, studentsPage.getTotalElements());
}


    private StudentReportDTO toReport(Student s) {
        List<Double> scores = Arrays.asList(s.getMath(), s.getEnglish(),
        s.getPhysics(), s.getChemistry(), s.getBiology());
        double mean = CalculateScore.mean(scores);
        double median = CalculateScore.median(scores);
        OptionalDouble mode = CalculateScore.mode(scores);
        StudentReportDTO dto = new StudentReportDTO();
        dto.setStudentId(s.getId());
        dto.setName(s.getName());
        dto.setMath(s.getMath());
        dto.setEnglish(s.getEnglish());
        dto.setPhysics(s.getPhysics());
        dto.setChemistry(s.getChemistry());
        dto.setBiology(s.getBiology());
        dto.setMean(mean);
        dto.setMedian(median);
        dto.setMode(mode.isPresent() ? mode.getAsDouble() : null);
        return dto;
}
}
