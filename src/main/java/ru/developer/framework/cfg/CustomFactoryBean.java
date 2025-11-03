package ru.developer.framework.cfg;

import org.springframework.beans.factory.FactoryBean;
import ru.developer.framework.service.MyService;

public class CustomFactoryBean implements FactoryBean<MyService> {

    @Override
    public MyService getObject() throws Exception {
        return new MyService();
    }

    @Override
    public Class<?> getObjectType() {
        return MyService.class;
    }
}
