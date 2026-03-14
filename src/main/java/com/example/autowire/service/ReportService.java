package com.example.autowire.service;

import com.example.autowire.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReportService {
    private UserRepository userRepository;

    @Autowired
    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void printDailyReport() {
        System.out.println("[REPORT] Total users: " + userRepository.count());
    }
}
