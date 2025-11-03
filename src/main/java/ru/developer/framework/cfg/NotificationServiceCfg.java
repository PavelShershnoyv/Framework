package ru.developer.framework.cfg;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NotificationServiceCfg {
    @Autowired
    public void configure(ServiceConfiguration configuration) {
        System.out.println("Configured with: " + configuration);
    }

}
