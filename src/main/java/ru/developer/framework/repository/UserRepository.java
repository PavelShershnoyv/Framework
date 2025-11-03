package ru.developer.framework.repository;

import org.springframework.stereotype.Component;

import java.sql.SQLOutput;

@Component
public class UserRepository {

    public void saveUser(String name) {
        System.out.println("Save user: " + name);
    }
}
