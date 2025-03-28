package com.example.demo.service;

import java.util.List;

import com.example.demo.models.Users;

public interface UserService {

	public Users register(Users u1);
	
	public List<Users> getAllUsers();
	
	public Users getSingleUser(String uid);
	
}
