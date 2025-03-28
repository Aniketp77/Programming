package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.employee;

public interface employeerepo extends JpaRepository<employee, String>{

	//save
	//delete
	//getbyid
	
//	public employee findByeemailAndepass(String x, String y);
	
	public employee findByEemailAndEpass(String eemail, String epass);

	
	
}
