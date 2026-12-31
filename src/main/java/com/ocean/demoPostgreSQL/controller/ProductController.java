package com.ocean.demoPostgreSQL.controller;

import com.ocean.demoPostgreSQL.model.Product;
import com.ocean.demoPostgreSQL.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping({"", "/"})
    public String greeting(){
        return "Hello World ! 123";
    }

    @GetMapping("/products")
    @CrossOrigin(origins = {"http://localhost:4200", "http://localhost:4300"})
    public List<Product> getAllProducts(){
        System.out.println("Controller :");
        System.out.println(service.getAllProducts());
        return service.getAllProducts();
    }

}
