package ru.developer.framework.service;

import org.springframework.stereotype.Component;

@Component
public class SmsService implements NotificationService {
    @Override
    public void sendNotification(String message) {
        System.out.println("Sending SMS: " + message);
    }
}
