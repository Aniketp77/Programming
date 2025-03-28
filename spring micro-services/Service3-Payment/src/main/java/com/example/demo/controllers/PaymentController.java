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

import com.example.demo.model.Payment;
import com.example.demo.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	
	@Autowired
	PaymentService ps;
	
	@PostMapping("/savepayment")
	public ResponseEntity<Payment> one(@RequestBody Payment p1){
		
		p1.setPayid(UUID.randomUUID().toString().substring(0, 3));
		Payment p = ps.registerPayment(p1);
		return ResponseEntity.ok(p);
	}

	@GetMapping("/getallpayment")
	public List<Payment> two(){
		
	List<Payment> l1=ps.getAllPayment();
		return l1;
		
	}
	
	@GetMapping("/getsinglepayment/{pid}")
	public Payment three(@PathVariable String pid) {
		
	Payment pay=ps.getSinglePayment(pid);
		return pay;
	}
}
