package com.anand.JobProfile.service;


import com.anand.JobProfile.DTO.StudentDto;
import com.anand.JobProfile.DTO.UserDto;

import com.anand.JobProfile.Entity.RecruiterProfile;
import com.anand.JobProfile.Entity.StudentProfile;
import com.anand.JobProfile.Entity.User;
import com.anand.JobProfile.Repository.RecruiterProfileRepository;
import com.anand.JobProfile.Repository.StudentRepository;
import com.anand.JobProfile.Repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserSignupService {
    @Autowired
    private RecruiterProfileRepository recruiterProfileRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StudentRepository studentRepository;

    public void addUser(UserDto userDto, StudentDto studentDto) {

        User user=new User();
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPhoneNumber(userDto.getPhoneNumber());

      if(userDto.getRole()!=null && userDto.getRole().equalsIgnoreCase("STUDENT")){
          user.setRole("STUDENT");
        }
      else {
          user.setRole("RECRUITER");
        }
        User savedUser = userRepository.save(user);

      //student table to add the studentprofile

        if (savedUser.getRole().equalsIgnoreCase("STUDENT")) {
            StudentProfile studentProfile = new StudentProfile();
            studentProfile.setUser(savedUser);
            studentProfile.setName(userDto.getName());
            studentProfile.setEmail(userDto.getEmail());
            studentProfile.setUniversityName(studentDto.getUniversityName());
            studentProfile.setYearOfDegree(studentDto.getYearOfDegree());
            studentProfile.setResumeUrl(studentDto.getResumeUrl());

            studentRepository.save(studentProfile);
        }


        if ("RECRUITER".equalsIgnoreCase(userDto.getRole())) {
            RecruiterProfile recruiterProfile = new RecruiterProfile();
            recruiterProfile.setUser(savedUser); // link recruiter with user
            recruiterProfile.setCompanyName(userDto.getCompanyName()); // extra fields
            recruiterProfile.setDesignation(userDto.getDesignation());

            recruiterProfileRepository.save(recruiterProfile);
        }

    }
}

