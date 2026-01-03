package com.anand.JobProfile.service;


import com.anand.JobProfile.DTO.StudentDto;
import com.anand.JobProfile.Entity.Application;
import com.anand.JobProfile.Entity.Opportunity;
import com.anand.JobProfile.Entity.StudentProfile;
import com.anand.JobProfile.Repository.ApplicationRepository;
import com.anand.JobProfile.Repository.OpportunityRepository;
import com.anand.JobProfile.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    public StudentRepository studentRepository;

    @Autowired
    public OpportunityRepository opportunityRepository;

    @Autowired
    public ApplicationRepository applicationRepository;

    public String applyForJob(StudentDto dto){
        //student find
        StudentProfile student=studentRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("student Not found"+ dto.getUserId()));
  //finding jobs
        Opportunity opportunity=opportunityRepository.findById(dto.getOpportunityId())
                .orElseThrow(() -> new RuntimeException("job not found"));
// createing application
        Application application=new Application();
        application.setStudent(student);
        application.setOpportunity(opportunity);
        application.setStatus("applied");


        applicationRepository.save(application);
        return "applied successfully";

    }


}
