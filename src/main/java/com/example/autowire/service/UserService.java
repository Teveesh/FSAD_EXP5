package com.example.autowire.service;

import com.example.autowire.model.User;
import com.example.autowire.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final NotificationService notificationService;
    private final AuditService auditService;

    @Autowired
    public UserService(
            UserRepository userRepository,
            @Qualifier("emailNotificationService") NotificationService notificationService,
            AuditService auditService
    ) {
        this.userRepository = userRepository;
        this.notificationService = notificationService;
        this.auditService = auditService;
    }

    public void registerUser(String username, String email) {
        User user = new User(username, email);
        userRepository.save(user);

        notificationService.send(email, "Welcome " + username + "!");
        auditService.record("Registered user: " + username);
    }
}
