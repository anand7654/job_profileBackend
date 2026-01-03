package com.anand.JobProfile.Repository;

import com.anand.JobProfile.Entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository  extends JpaRepository<Notification,Long> {

}
