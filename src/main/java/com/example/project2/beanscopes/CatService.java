package com.example.project2.beanscopes;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

@Component
@Scope("request") // @Scope("request") uses request scope without creating a scoped proxy by default.
// @RequestScope // @RequestScope is a shortcut for request scope with proxyMode = ScopedProxyMode.TARGET_CLASS by default.
// @Scope(value = "request", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class CatService
{
    static int counter = 0;

    public CatService()
    {
        System.out.println("CatService Request Bean Created in constructor -> " + ++counter);
    }

    @PostConstruct
    public void init()
    {
        System.out.println("CatService object hashcode = " + this.hashCode());
    }

    public void makeSound()
    {
        System.out.println("Meowwwwww..." + counter);
    }
}