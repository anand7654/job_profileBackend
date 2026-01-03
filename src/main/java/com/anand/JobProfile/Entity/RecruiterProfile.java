package com.anand.JobProfile.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class RecruiterProfile {

    @Id
    private Long userId;   // PK, same as User’s PK

    @OneToOne
    @MapsId   // tells Hibernate to use userId as both PK and FK
    @JoinColumn(name = "user_id")

    private User user;

    private String companyName;
    private String designation;
    private String companyWebSite;

    @OneToMany(mappedBy = "postedBy", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Opportunity> opportunities = new ArrayList<>();

    public RecruiterProfile() {}

    public RecruiterProfile(User user, String companyName, String designation, String companyWebSite, List<Opportunity> opportunities) {
        this.user = user;
        this.companyName = companyName;
        this.designation = designation;
        this.companyWebSite = companyWebSite;
        this.opportunities = opportunities;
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

    public List<Opportunity> getOpportunities() {
        return opportunities;
    }

    public void setOpportunities(List<Opportunity> opportunities) {
        this.opportunities = opportunities;
    }
}

