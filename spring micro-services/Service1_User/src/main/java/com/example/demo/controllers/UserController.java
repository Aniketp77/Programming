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

import com.example.demo.models.Users;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	UserService us;
	
	@PostMapping("/saveuser")
	public ResponseEntity<Users> one(@RequestBody Users u1){
		
	u1.setUid(UUID.randomUUID().toString().substring(0, 4));	
	Users uu = us.register(u1);
		
		return ResponseEntity.ok(uu);
	}
	
	@GetMapping("/getallusers")
	public List<Users> two(){
		
	List<Users> l1 =us.getAllUsers();
		return l1;
	}
	
	@GetMapping("/getsingleuser/{uid}")
	public Users three(@PathVariable String uid) {
		
	Users u1=us.getSingleUser(uid);
		
		return u1;
	}
	
}
