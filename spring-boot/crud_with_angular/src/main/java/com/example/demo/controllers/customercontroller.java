package com.example.demo.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.customer;
import com.example.demo.services.custservice;


@RestController
@RequestMapping("/customer")
@CrossOrigin("http://localhost:4200/")
public class customercontroller {

	@Autowired
	custservice cs;
	
	@PostMapping("/savecustomer")
	public ResponseEntity<customer> one(@RequestBody customer c1) {
		
		c1.setCid(UUID.randomUUID().toString());
		customer cr = cs.register(c1);
		
		return ResponseEntity.ok(cr);
	}
	
	
	@GetMapping("/fetchallcustomer")
	public List<customer> two(){
		
		List<customer> l1= cs.fetchallcustomer();
		
		return l1;
	}
	
	@GetMapping("/fetchsinglecustomer/{cid}")
	public customer three(@PathVariable String cid) {	
	customer c2 = cs.fetchsinglecustomer(cid);
		return c2;
	}
	
	
	@DeleteMapping("/deletedinglecustomer/{cid}")
	public String four(@PathVariable String cid) {
		
	String s1 =	cs.deletesinglecustomer(cid);
		
		return s1;
	}
	
	
	@PostMapping("/savemulticustomer")
	public ResponseEntity<List<customer>> five(@RequestBody List<customer> c3){
		
		
		List<customer> l2= cs.savemulticustomer(c3);
		
		return ResponseEntity.ok(l2);
	}
	
	@PutMapping("/updatecustomer/{cid}")
	public customer six(@RequestBody customer c5, @PathVariable String cid ) {
		
		customer old =cs.fetchsinglecustomer(cid);
		
		if(c5.getCname()!=null) old.setCname(c5.getCname());
		if(c5.getCemail()!=null) old.setCemail(c5.getCemail());
		if(c5.getCpass()!=null) old.setCpass(c5.getCpass());
		if(c5.getCcpass()!=null) old.setCcpass(c5.getCcpass());
		
		customer ch=cs.register(old);
		
	return ch;
	}
	
}
