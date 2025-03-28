package com.example.demo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.studentenq;
import com.example.demo.repo.studentenqrepo;
import com.example.demo.service.studentenqservice;


@Service
public class studentenqdao implements studentenqservice{

	@Autowired
	studentenqrepo sr;
	@Override
	public void saveinfo(studentenq e1) {
		
		sr.save(e1);
		
	}

}
