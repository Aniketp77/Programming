package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.Product;

public interface ProductRepo extends JpaRepository<Product, String> {

	public List<Product> findByUid(String uid);
	
}
