package ru.developer.framework.repository;

import org.springframework.stereotype.Component;

@Component
public class ProductRepository {
    public void saveProduct(String product) {
        System.out.println("Saving product: " + product);
    }

}
