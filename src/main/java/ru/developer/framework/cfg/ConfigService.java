package ru.developer.framework.cfg;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ConfigService {
    @Value("${spring.application.name}")
    private String appName;

    public void displayConfig() {
        System.out.println("App Name: " + appName);
    }

}
