package com.example.demo.controllers;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.models.studentenq;
import com.example.demo.service.studentenqservice;

@Controller
public class EnquiryController {
	
	@Autowired
	studentenqservice ss;
	
	@RequestMapping("/")
	public String one() {
		return "index";
	}
	
	@RequestMapping("/enquirypage")
	public String two() {
		return "enquirypage";
	}
	
	
	@RequestMapping("/saveinfo")
	public String three(@ModelAttribute studentenq s1) {
		
		s1.setSarea(UUID.randomUUID().toString());
		ss.saveinfo(s1);
		return null;
	}
}
