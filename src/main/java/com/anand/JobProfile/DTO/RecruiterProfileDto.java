package com.anand.JobProfile.DTO;



public class RecruiterProfileDto {
    private Long userId;
    private String companyName;
    private String designation;
    private String companyWebSite;



    public RecruiterProfileDto() {}

    public RecruiterProfileDto(Long userId, String companyName, String designation, String companyWebSite) {
        this.userId = userId;
        this.companyName = companyName;
        this.designation = designation;
        this.companyWebSite = companyWebSite;

    }

    // Getters and Setters

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getCompanyWebSite() {
        return companyWebSite;
    }

    public void setCompanyWebSite(String companyWebSite) {
        this.companyWebSite = companyWebSite;
    }


}

