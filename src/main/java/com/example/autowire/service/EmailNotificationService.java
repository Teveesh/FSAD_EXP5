package com.example.autowire.service;

import org.springframework.stereotype.Service;

@Service("emailNotificationService")
public class EmailNotificationService implements NotificationService {
    @Override
    public void send(String to, String message) {
        System.out.println("[EMAIL] To: " + to + " | " + message);
    }
}
