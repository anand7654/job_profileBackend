package com.anand.JobProfile.DTO;

import java.time.LocalDate;

public class OpportunityDto {
    private Long id;
    private String title;
    private String description;

    private String type;
    private String location;
    private LocalDate startDate;
    private int durationWeeks;
    private double stipend;
    private LocalDate postedAt;

    private RecruiterProfileDto postedBy;

    public OpportunityDto(){

    }

    public OpportunityDto(Long id, String title, String description, String type, String location, LocalDate startDate, int durationWeeks, double stipend, LocalDate postedAt, RecruiterProfileDto postedBy) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.type = type;
        this.location = location;
        this.startDate = startDate;
        this.durationWeeks = durationWeeks;
        this.stipend = stipend;
        this.postedAt = postedAt;
        this.postedBy = postedBy;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public int getDurationWeeks() {
        return durationWeeks;
    }

    public void setDurationWeeks(int durationWeeks) {
        this.durationWeeks = durationWeeks;
    }

    public double getStipend() {
        return stipend;
    }

    public void setStipend(double stipend) {
        this.stipend = stipend;
    }

    public LocalDate getPostedAt() {
        return postedAt;
    }

    public void setPostedAt(LocalDate postedAt) {
        this.postedAt = postedAt;
    }

    public RecruiterProfileDto getPostedBy() {
        return postedBy;
    }

    public void setPostedBy(RecruiterProfileDto postedBy) {
        this.postedBy = postedBy;
    }
}
