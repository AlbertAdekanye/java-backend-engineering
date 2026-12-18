package com.codewithkanye;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from CodeWithKanye Spring Boot!";
    }

    @GetMapping("/about")
    public String about() {
      return "I am learning Java Backend Engineering with Spring Boot!";
    }
}