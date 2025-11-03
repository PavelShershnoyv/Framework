package ru.developer.framework.cfg;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import ru.developer.framework.service.DatabaseService;

@Configuration
@Profile("dev")
public class DevConfig {
    @Bean
    public DatabaseService databaseService() {
        return new DatabaseService();
    }

}
