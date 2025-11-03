package ru.developer.framework.cfg;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import ru.developer.framework.model.Product;
import ru.developer.framework.service.CreditCardPaymentService;
import ru.developer.framework.service.DatabaseService;
import ru.developer.framework.service.PaymentService;
import java.util.Arrays;
import java.util.List;

@Configuration
@ComponentScan("ru.developer")
public class AppConfig {
    @Bean
    public DatabaseService databaseService() {
        return new DatabaseService();
    }

    @Bean
    public PaymentService paymentService() {
        return new CreditCardPaymentService();
    }

    @Bean
    public List<Product> products() {
        return Arrays.asList(
                new Product("Apple"),
                new Product("Orange"),
                new Product("Banana")
        );
    }


}
