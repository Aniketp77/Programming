package com.example.demo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.employee;
import com.example.demo.repo.employeerepo;
import com.example.demo.service.employeeservice;

@Service
public class employeedao implements employeeservice{

	@Autowired
	employeerepo er;
	
	@Override
	public void regemp(employee e1) {
		er.save(e1);
	}

	@Override
	public employee checkdata(String x, String y) {
		//there is no method like findbyemail findbypassword to check email and password then you have to create custome methods 
		return er.findByEemailAndEpass(x, y);
	}
	
	

}
