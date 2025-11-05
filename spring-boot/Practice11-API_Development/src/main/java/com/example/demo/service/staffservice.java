package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Staff;

public interface staffservice {

	public Staff register(Staff s1);
	
	public List<Staff> getallinfo();
	
	public Staff getsinglerecord(String id);
	
	public String deletesinglerecord(String id);
	
}
