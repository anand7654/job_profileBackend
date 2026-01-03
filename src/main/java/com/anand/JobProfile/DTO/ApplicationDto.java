package com.anand.JobProfile.DTO;

import java.time.LocalDateTime;

public class ApplicationDto {
    private Long id;
    private OpportunityDto job;
    private StudentDto student;
    private LocalDateTime appliedAT;
    private String status;

    public ApplicationDto(){}


    public ApplicationDto(Long id, OpportunityDto job, StudentDto student, LocalDateTime appliedAT, String status) {
        this.id = id;
        this.job = job;
        this.student = student;
        this.appliedAT = appliedAT;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OpportunityDto getJob() {
        return job;
    }

    public void setJob(OpportunityDto job) {
        this.job = job;
    }

    public StudentDto getStudent() {
        return student;
    }

    public void setStudent(StudentDto student) {
        this.student = student;
    }

    public LocalDateTime getAppliedAT() {
        return appliedAT;
    }

    public void setAppliedAT(LocalDateTime appliedAT) {
        this.appliedAT = appliedAT;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
