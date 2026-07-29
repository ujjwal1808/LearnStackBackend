package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lms.dto.NotificationDTO;
import com.lms.service.NotificationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/notification")
@RequiredArgsConstructor
public class NotificationController {

    
    private final NotificationService notificationService;

    @PostMapping("/send")
    public ResponseEntity<?> sendNotification(
            @RequestBody NotificationDTO dto){

        return ResponseEntity.ok(

                notificationService.sendNotification(
                        dto.getReceiverId(),
                        dto.getTitle(),
                        dto.getMessage()
                )

        );

    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getNotifications(
            @PathVariable Long userId){

        return ResponseEntity.ok(

                notificationService.getNotifications(userId)

        );

    }

//    @PutMapping("/read/{id}")
//    public ResponseEntity<?> markRead(
//            @PathVariable Long id){
//
//        notificationService.markAsRead(id);
//
//        return ResponseEntity.ok("Notification Read");
//
//    }

    @GetMapping("/count/{userId}")
    public Long unreadCount(@PathVariable Long userId){

        return notificationService.getUnreadCount(userId);

    }
    
    @PutMapping("/read/{userId}")
    public void readAll(@PathVariable Long userId){

        notificationService.markAsRead(userId);

    }

}
