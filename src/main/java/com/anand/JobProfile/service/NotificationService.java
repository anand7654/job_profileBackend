package com.anand.JobProfile.service;

import com.anand.JobProfile.Entity.Notification;
import com.anand.JobProfile.Repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class NotificationService {

    @Autowired
    private  NotificationRepository notificationRepository;
    public Notification createNotification(Long userId, String message) {



 Notification notification=new Notification();
 notification.setUserId(userId);
 notification.setMessage(message);
        notification.setCreatedAt(LocalDateTime.now());
        notification.setRead(false);

        return notificationRepository.save(notification);

    }
}

