package com.example.demo.controllers;

import java.util.List;
import java.util.UUID;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.ProductService;
import com.example.demo.models.Product;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	ProductService ps;
	
	@PostMapping("/saveproduct")
	public ResponseEntity<Product> one(@RequestBody Product p1){
		
		
		p1.setPid(UUID.randomUUID().toString().substring(0, 4));
	Product pp=	ps.registerproduct(p1);
		return ResponseEntity.ok(pp);
	}
	
	@GetMapping("/getallproducts")
	public List<Product> two(){
	List<Product> l1= ps.getAllProduct();
		return l1;
	}
	
	@GetMapping("/getsingleproduct/{pid}")
	public Product three(@PathVariable String pid) {
		
	Product po=ps.getSingleProduct(pid);
		return po; 
	}
	
	
	@GetMapping("/getproductbyuserid/{uid}")
	public List<Product> four(@PathVariable String uid){
		
		System.out.println(uid);
	List<Product> lp = ps.getproductbyuserid(uid);
		return lp;
	}

}
