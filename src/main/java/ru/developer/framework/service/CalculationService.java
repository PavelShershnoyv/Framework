package ru.developer.framework.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

@Component
public class CalculationService {
    @Cacheable("calculations")
    public int expensiveCalculation(int value) {
        return value * 2;  // Simulating expensive calculation
    }


}
