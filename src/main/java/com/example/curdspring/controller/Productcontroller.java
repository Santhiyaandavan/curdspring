package com.example.curdspring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.curdspring.entity.Product;
import com.example.curdspring.service.ProductService;

@RestController
@CrossOrigin(originPatterns = "http://localhost:*")
@RequestMapping("/products")
public class Productcontroller {
	
   @Autowired
   ProductService service;
   
   
   @PostMapping
   public Product addProduct(@RequestBody Product product) {
	   return service.addProduct(product);
   }
   
   @GetMapping
   public List<Product> getProducts(){
	   return service.getAllProducts();
   }
}
