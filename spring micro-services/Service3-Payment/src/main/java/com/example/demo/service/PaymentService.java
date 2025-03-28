package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Payment;

public interface PaymentService {

	
	public Payment registerPayment(Payment p1);
	
	public List<Payment> getAllPayment();
	
	public Payment getSinglePayment(String pid);
	
}
