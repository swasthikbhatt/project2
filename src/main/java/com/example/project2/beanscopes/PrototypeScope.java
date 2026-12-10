package com.example.project2.beanscopes;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class PrototypeScope
{
    static int counter = 0;

    @Autowired
    CatService catService;

    public PrototypeScope()
    {
        System.out.println("PrototypeScope Bean Created in constructor -> " + ++counter);
    }

    @PostConstruct
    public void init()
    {
        System.out.println("PrototypeScope object hashcode = " + this.hashCode() + " CatService object hashcode = " + catService.hashCode());
    }
}