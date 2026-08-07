package com.example.curdspring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.curdspring.entity.Product;
import com.example.curdspring.repository.ProductRepository;

@Service
public class ProductService {
	@Autowired
	ProductRepository repo;
	
	public Product addProduct(Product product) {
		return repo.save(product);
	}
	public List<Product> getAllProducts(){
		return repo.findAll();
	}

}
