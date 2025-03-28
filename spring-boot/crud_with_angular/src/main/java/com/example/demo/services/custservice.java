package com.example.demo.services;

import java.util.List;

import com.example.demo.models.customer;

public interface custservice {

	public customer register(customer c1);
	
	public List<customer> fetchallcustomer();
	
	public customer fetchsinglecustomer(String cid);
	
	public String deletesinglecustomer(String cid);
	
	public List<customer> savemulticustomer(List<customer> c3);
	
}
