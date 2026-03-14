package com.example.autowire.service;

import org.springframework.stereotype.Service;

@Service("smsNotificationService")
public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String to, String message) {
        System.out.println("[SMS] To: " + to + " | " + message);
    }
}
