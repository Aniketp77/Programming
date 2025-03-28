package com.example.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Payment;
import com.example.demo.repo.PaymentRepo;
import com.example.demo.service.PaymentService;


@Service
public class PaymentDao implements PaymentService {
	
	@Autowired
	PaymentRepo pr;

	@Override
	public Payment registerPayment(Payment p1) {
		
		return pr.save(p1);
	}

	@Override
	public List<Payment> getAllPayment() {
		return pr.findAll();
	}

	@Override
	public Payment getSinglePayment(String pid) {
		return pr.findById(pid).orElse(null);
	}

}
