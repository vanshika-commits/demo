package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Hello{
    @GetMapping("/")
    public String hello(){
        return "This is the first com.example.demo.Hello";
    }

    @GetMapping("/about")
    public String hello1(){
        return "This is the second line";
    }

    @GetMapping("/route")
    public String hello3(){
        return "This is the third line";
    }
}