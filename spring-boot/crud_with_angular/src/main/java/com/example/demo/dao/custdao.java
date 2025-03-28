package com.example.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.customer;
import com.example.demo.repo.custrepo;
import com.example.demo.services.custservice;

@Service
public class custdao implements custservice{
	
	@Autowired
	custrepo cr;

	@Override
	public customer register(customer c1) {
	
		return cr.save(c1);
	}

	@Override
	public List<customer> fetchallcustomer() {
		
		return cr.findAll();
	}

	@Override
	public customer fetchsinglecustomer(String cid) {
		
		return cr.findById(cid).orElse(null);
	}

	@Override
	public String deletesinglecustomer(String cid) {
		cr.deleteById(cid);
		
		return "record deleted";
	}

	@Override
	public List<customer> savemulticustomer(List<customer> c3) {
		
		return cr.saveAll(c3);
	}

	

	



	
	
}
