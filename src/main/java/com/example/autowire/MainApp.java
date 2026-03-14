package com.example.autowire;

import com.example.autowire.config.AppConfig;
import com.example.autowire.controller.UserController;
import com.example.autowire.service.ReportService;
import com.example.autowire.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        UserService userService = context.getBean(UserService.class);
        userService.registerUser("alice", "alice@example.com");

        UserController userController = context.getBean(UserController.class);
        userController.createSampleUser();

        ReportService reportService = context.getBean(ReportService.class);
        reportService.printDailyReport();

        context.close();
    }
}
