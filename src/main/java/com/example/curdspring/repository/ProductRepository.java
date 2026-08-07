package com.example.curdspring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.curdspring.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer>{
	
	

}
