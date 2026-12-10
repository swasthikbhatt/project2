package com.example.project2.beanscopes;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

// 1 bean per IOC container
// 1 bean per application if the application is using only 1 container.
@Component
@Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
public class SingletonScope
{
    static int counter = 0;

    String name;
    int age;

    public  SingletonScope()
    {
        System.out.println("SingletonScope Bean Created in constructor -> " + ++counter + " : " + this.hashCode());
    }
}