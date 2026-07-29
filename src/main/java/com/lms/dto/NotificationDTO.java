package com.lms.dto;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter
public class NotificationDTO{

    private Long receiverId;

    private String title;

    private String message;

}