package com.example.project2.lookup;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Student
{
    static int counter = 0;

    public Student()
    {
        System.out.println(">> Prototype Student Bean Created in constructor -> " + ++counter + " >> " + this.hashCode());
    }
}