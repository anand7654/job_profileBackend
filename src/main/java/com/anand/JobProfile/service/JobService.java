package com.anand.JobProfile.service;

import com.anand.JobProfile.Entity.Opportunity;
import com.anand.JobProfile.Entity.RecruiterProfile;
import com.anand.JobProfile.Repository.OpportunityRepository;
import com.anand.JobProfile.Repository.RecruiterProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JobService {
@Autowired
    public OpportunityRepository opportunityRepository;

@Autowired
    public RecruiterProfileRepository recruiterProfileRepository;


    public Opportunity addJob(Long recruiterId, Opportunity opportunity) {
        RecruiterProfile recruiterProfile=recruiterProfileRepository.findById(recruiterId)
                .orElseThrow(() -> new RuntimeException("recruiter Not found with this id  "+recruiterId));

        opportunity.setPostedBy(recruiterProfile);
        return opportunityRepository.save(opportunity);
    }
}
