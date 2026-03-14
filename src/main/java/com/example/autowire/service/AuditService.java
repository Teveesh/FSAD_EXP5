package com.example.autowire.service;

import com.example.autowire.util.DateTimeProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AuditService {
    @Autowired
    private DateTimeProvider dateTimeProvider;

    public void record(String message) {
        System.out.println("[AUDIT] " + dateTimeProvider.now() + " | " + message);
    }
}
