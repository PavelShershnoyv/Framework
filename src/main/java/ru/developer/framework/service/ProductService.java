package ru.developer.framework.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.developer.framework.repository.ProductRepository;

@Component
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public void saveProduct(String product) {
        productRepository.saveProduct(product);
    }

}
