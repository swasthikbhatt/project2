package com.example.project2.controller;

import com.example.project2.beanscopes.CatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CatController
{
    @Autowired
    private CatService catService;

    @GetMapping("/cat")
    public String test()
    {
        System.out.println("CatController test start");
        catService.makeSound(); // here actual CatService object will be created using @Requestscpe
        return "Success";
    }
}