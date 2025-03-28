package com.example.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Service.ProductService;
import com.example.demo.models.Product;
import com.example.demo.repo.ProductRepo;

@Service
public class ProductDao implements ProductService {
	
	@Autowired
	ProductRepo pr;

	@Override
	public Product registerproduct(Product p1) {
		
		return pr.save(p1);
	}

	@Override
	public List<Product> getAllProduct() {
		
		
		return pr.findAll();
	}

	@Override
	public Product getSingleProduct(String pid) {
		
		return pr.findById(pid).orElse(null);
	}

	@Override
	public List<Product> getproductbyuserid(String uid) {
		
		return pr.findByUid(uid);
	}

}
