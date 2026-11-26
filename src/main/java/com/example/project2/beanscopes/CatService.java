package com.example.project2.beanscopes;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

@Component
@RequestScope
public class CatService
{
    static int counter = 0;

    public CatService()
    {
        System.out.println("CatService Request Bean Created -> " + ++counter);
    }

    public void makeSound()
    {
        System.out.println("Meowwwwww..." + counter);
    }
}