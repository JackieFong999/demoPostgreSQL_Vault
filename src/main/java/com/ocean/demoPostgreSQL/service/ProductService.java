package com.ocean.demoPostgreSQL.service;

import com.ocean.demoPostgreSQL.model.Product;
import com.ocean.demoPostgreSQL.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

    public List<Product> getAllProducts(){
        return repo.findAll();
    }
}
