package com.example.project2.beanscopes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class MonkeySingleton
{
    static int counter = 0;

    @Autowired
    DonkeyPrototype donkeyPrototype;

    public MonkeySingleton()
    {
        System.out.println("MonkeySingleton Bean Created in constructor -> " + ++counter + " : " + this.hashCode());
    }

    public int show()
    {
        return donkeyPrototype.hashCode();
    }
}