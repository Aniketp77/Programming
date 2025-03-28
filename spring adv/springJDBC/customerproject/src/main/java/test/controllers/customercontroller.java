package test.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import jdbc.customer;
import text.dao.customerdao;

@Controller
public class customercontroller {
	
	@Autowired
	customerdao cd;
	
	@RequestMapping("/demo")
	public void get1() {
		System.out.println("hello student");
	}
	
	@RequestMapping("/contactpage")
	public String one() {
		return "contact";
	}
	
	@RequestMapping("/aboutus")
	public String two() {
		return "about";
	}
	
	@RequestMapping("/customerreg")
	public String three() {
		return "customerregister";
	}
	
	
	@RequestMapping("/savecustomerinfo")
	public String four(@ModelAttribute customer c1) {
		
		cd.saveinfo(c1);
		return null;
	}
	
}
