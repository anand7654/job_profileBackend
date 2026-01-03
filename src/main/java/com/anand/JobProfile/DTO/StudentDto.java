package com.anand.JobProfile.DTO;

public class StudentDto {
    private Long userId;
    private Long opportunityId;
    private String name;
    private String email;
    private String universityName;
    private String yearOfDegree;
    private String resumeUrl;

    public StudentDto() {}

    public StudentDto(Long userId,Long opportunityId, String name, String email, String universityName, String yearOfDegree, String resumeUrl) {
        this.userId = userId;
        this.opportunityId=opportunityId;
        this.name = name;
        this.email = email;
        this.universityName = universityName;
        this.yearOfDegree = yearOfDegree;
        this.resumeUrl = resumeUrl;

    }

    // Getters and Setters

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public Long getOpportunityId() {
        return opportunityId;
    }

    public void setOpportunityId(Long opportunityId) {
        this.opportunityId = opportunityId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    public String getYearOfDegree() {
        return yearOfDegree;
    }

    public void setYearOfDegree(String yearOfDegree) {
        this.yearOfDegree = yearOfDegree;
    }

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }
}
