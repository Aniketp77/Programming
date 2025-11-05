package com.example.demo.servicedao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Staff;
import com.example.demo.repo.staffrepo;
import com.example.demo.service.staffservice;

@Service
public class staffdao implements staffservice {

	@Autowired
	staffrepo sr;
	
	@Override
	public Staff register(Staff s1) {
		
		return sr.save(s1);
	}

	@Override
	public List<Staff> getallinfo() {
		
		return sr.findAll();
	}

	@Override
	public Staff getsinglerecord(String id ) {
		
		return sr.findById(id).orElse(null);
	}

	@Override
	public String deletesinglerecord(String id) {
	
	sr.deleteById(id);
	return "record deleted";
	}

}
