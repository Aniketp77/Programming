package com.example.demo.Service;

import java.util.List;

import com.example.demo.models.Product;

public interface ProductService {
	
	public  Product registerproduct(Product p1);
	
	public List<Product> getAllProduct();
	
	public Product getSingleProduct(String pid);
	
	public List<Product> getproductbyuserid(String uid);
	

}
