package com.ocean.demoPostgreSQL;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

    @GetMapping("/")
    public String print(){
        return "PostgreSQL (18/05/2026) !";
    }

    @GetMapping("/hello")
    public String sayHello(){
        return "Hello PostgreSQL - Using PostgreSQL Database in JBoss Server(18/05/2026) !";
    }
}
