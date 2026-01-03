package com.anand.JobProfile.controller;

import com.anand.JobProfile.Entity.Notification;
import com.anand.JobProfile.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notification")

public class NotificationController {
    @Autowired
    private NotificationService notificationService;

    @PostMapping
    public Notification createNotification(@RequestParam  Long userId, @RequestBody String message){
  return notificationService.createNotification(userId,message);
    }
}
