package com.anand.JobProfile.controller;


import com.anand.JobProfile.DTO.SignupDto;
import com.anand.JobProfile.DTO.StudentDto;
import com.anand.JobProfile.DTO.UserDto;
import com.anand.JobProfile.service.UserSignupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {
    @Autowired
    private UserSignupService userloginService;

    @PostMapping("/signup")
    public ResponseEntity<?> addUser(@RequestBody SignupDto request){
         userloginService.addUser(request.getUserDto(),request.getStudentDto());
        return ResponseEntity.ok("user saved successfully");

    }



}
