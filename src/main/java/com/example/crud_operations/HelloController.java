package com.example.crud_operations;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/welcome")
@RestController
public class HelloController {

    @GetMapping("/msg")
    public String hello(){
        return "Hello!";
    }
}
