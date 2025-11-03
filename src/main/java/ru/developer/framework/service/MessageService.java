package ru.developer.framework.service;

import org.springframework.stereotype.Component;

@Component
public class MessageService {

    public String getMessage() {
        return "This first message";
    }
}
