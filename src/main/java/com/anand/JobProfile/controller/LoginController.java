package com.anand.JobProfile.controller;

import com.anand.JobProfile.DTO.UserLoginDto;
import com.anand.JobProfile.service.UserSignupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//@RestController
//@RequestMapping("/user")
//public class LoginController {
//
//    @Autowired
//    private UserSignupService userService;
//
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody UserLoginDto loginDTO) {
//        String token = userService.loginUser(loginDTO);
//        return ResponseEntity.ok().body("Bearer " + token);
//    }
//
//
//}
