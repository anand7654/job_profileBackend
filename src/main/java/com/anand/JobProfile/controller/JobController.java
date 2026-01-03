package com.anand.JobProfile.controller;

import com.anand.JobProfile.Entity.Opportunity;
import com.anand.JobProfile.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/job")
public class JobController {
    @Autowired
    private JobService jobService;

   @PostMapping("job/{recruiterId}")
    public Opportunity addJob(@PathVariable Long recruiterId, @RequestBody Opportunity opportunity){
       return jobService.addJob(recruiterId,opportunity);
   }



}
