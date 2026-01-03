package com.anand.JobProfile.controller;

import com.anand.JobProfile.DTO.StudentDto;
import com.anand.JobProfile.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/aplly")

    public ResponseEntity<String> applyForJob(@RequestBody StudentDto dto){
       String response = studentService.applyForJob(dto);
        return ResponseEntity.ok(response);
    }



}
