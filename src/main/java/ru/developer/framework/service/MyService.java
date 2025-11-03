package ru.developer.framework.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class MyService {
    @PostConstruct
    public void init() {
        System.out.println("Bean initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Bean destroyed");
    }

    public void performAction() {
        System.out.println("Service action performed");
    }

    @Async
    public void performAsyncTask() {
        System.out.println("Performing async task...");
    }
}
