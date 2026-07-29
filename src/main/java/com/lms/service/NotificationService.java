package com.lms.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lms.entities.Notification;
import com.lms.entities.User;
import com.lms.repository.NotificationRepository;
import com.lms.repository.UserRepository;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private UserRepository userRepository;

    public Notification sendNotification(
            Long receiverId,
            String title,
            String message){

        User user = userRepository.findById(receiverId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Notification notification = new Notification();

        notification.setReceiver(user);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setCreatedAt(LocalDateTime.now());
        notification.setIsRead(false);

        return notificationRepository.save(notification);
    }

    public List<Notification> getNotifications(Long userId){

        return notificationRepository
                .findByReceiverIdOrderByCreatedAtDesc(userId);

    }

    public Long getUnreadCount(Long userId){

        return notificationRepository
                .countByReceiverIdAndIsReadFalse(userId);

    }

    public void markAsRead(Long id){

    	List<Notification> list =
                notificationRepository
                .findByReceiverIdOrderByCreatedAtDesc(id);

        list.forEach(n->n.setIsRead(true));

        notificationRepository.saveAll(list);

    }
    
    public void readAll(Long userId){

        List<Notification> list=

                notificationRepository

                .findByReceiverIdOrderByCreatedAtDesc(userId);

        for(Notification n:list){

            n.setIsRead(true);

        }

        notificationRepository.saveAll(list);

    }

}
