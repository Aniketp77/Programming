package com.example.demo.controllers;


import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Staff;
import com.example.demo.service.staffservice;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/Staff")
public class StaffController {

	@Autowired
	staffservice ss;
	
	@GetMapping("/light")
	public String one() {
		return "welcome to my first API";
	}
	
	
	@PostMapping("/saveinfo")
	public ResponseEntity<Staff> two(@RequestBody Staff s1) {
		
		s1.setSid(UUID.randomUUID().toString().substring(0, 4));
		
		Staff s2 = ss.register(s1);
		return ResponseEntity.ok(s2);
	}
	
	@GetMapping("/fetchall")
	public List<Staff> three(){
		List<Staff> l1 = ss.getallinfo();
		return l1;
	}
	
	
	@GetMapping("/fetchsinglerecod/{id}")
	public Staff four(@PathVariable String id) {
		
		Staff sa = ss.getsinglerecord(id);
	
		return sa;
	}
	
	@DeleteMapping("/deletesinglerecord/{id}")
	public String five(@PathVariable String id) {
		
	String x =ss.deletesinglerecord(id);
		return x;
	}
	
	@PutMapping("/updaterecord/{id}")
	public ResponseEntity<Staff> six(@PathVariable String id ,@RequestBody Staff s3 ){
		Staff sk = ss.getsinglerecord(id);//old record
		
		if(s3.getSname()!=null)sk.setSname(s3.getSname());
		if(s3.getSemail()!=null)sk.setSemail(s3.getSemail());
		if(s3.getSpass()!=null)sk.setSpass(s3.getSpass());
		
		
		Staff s=ss.register(sk);
		return ResponseEntity.ok(sk);
	}
	
}
