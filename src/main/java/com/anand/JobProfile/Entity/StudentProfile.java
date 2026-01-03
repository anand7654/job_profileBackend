package com.anand.JobProfile.Entity;

import jakarta.persistence.*;

@Entity
public class StudentProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    @OneToOne
    @MapsId
    private User user;

    private String name;
    private String email;
    private String universityName;
    private String yearOfDegree;
    private String resumeUrl;

    public StudentProfile(){

    }

    public StudentProfile(Long userId, User user, String name, String email, String universityName, String yearOfDegree, String resumeUrl) {
        this.userId = userId;
        this.user = user;
        this.name = name;
        this.email = email;
        this.universityName = universityName;
        this.yearOfDegree = yearOfDegree;
        this.resumeUrl = resumeUrl;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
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
