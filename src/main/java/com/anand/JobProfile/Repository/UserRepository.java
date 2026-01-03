package com.anand.JobProfile.Repository;

import com.anand.JobProfile.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

}
