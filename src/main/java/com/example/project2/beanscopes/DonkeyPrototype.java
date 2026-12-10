package com.example.project2.beanscopes;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class DonkeyPrototype
{
    static int counter = 0;

    public DonkeyPrototype()
    {
        System.out.println("DonkeyPrototype Bean Created in constructor -> " + ++counter + " : " + this.hashCode());
    }
}