package com.example.demo.dao;

import java.util.ArrayList;
import java.util.List;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.models.Product;
import com.example.demo.models.Users;
import com.example.demo.repo.UsersRepo;
import com.example.demo.service.UserService;

@Service
public class UsersDao implements UserService {

	@Autowired
	UsersRepo ur;
	
	@Autowired
	RestTemplate t1;
	
	@Override
	public Users register(Users u1) {
		
		return ur.save(u1);
	}

	@Override
	public List<Users> getAllUsers() {
		
		return ur.findAll();
	}

	@Override
	public Users getSingleUser(String uid) {
		
		Users u = ur.findById(uid).orElse(null);
		List<Product> a1= t1.getForObject("http://localhost:8082/product/getproductbyuserid/"+uid, ArrayList.class);
		u.setProductinfo(a1);
		return u;
	}

}
