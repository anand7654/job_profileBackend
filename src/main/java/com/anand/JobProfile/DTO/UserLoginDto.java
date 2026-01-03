package com.anand.JobProfile.DTO;

public class UserLoginDto {

    private String email;

    private String phoneNumber; // or password if you're storing one

    public UserLoginDto() {}

    public UserLoginDto(String email, String phoneNumber) {
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // Getters & Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
