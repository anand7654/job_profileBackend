package com.anand.JobProfile.Repository;

import com.anand.JobProfile.DTO.StudentDto;
import com.anand.JobProfile.Entity.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface StudentRepository extends JpaRepository<StudentProfile,Long> {

}
