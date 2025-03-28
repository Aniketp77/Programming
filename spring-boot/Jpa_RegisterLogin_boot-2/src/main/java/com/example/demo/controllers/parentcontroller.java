package com.example.demo.controllers;

import java.util.UUID;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.models.employee;
import com.example.demo.service.employeeservice;

@Controller
public class parentcontroller {

	@Autowired
	employeeservice es;
	
	@RequestMapping("/")
	public String one() {
		return "index";
	}
	
	@RequestMapping("/saveemployeedata")
	public String two(@ModelAttribute employee e1) {
		
		
		e1.setEid(UUID.randomUUID().toString());
		es.regemp(e1);
		return "redirect:/login";
	}
	
	@RequestMapping("/login")
	public String three() {
		return "login";
	}
	
	
	@RequestMapping("/checkdata")
	public String four(@RequestParam("t1") String x,@RequestParam("t2") String y, HttpSession hs ) {
		
		employee e2 = es.checkdata(x, y);
		if(e2!=null) {
			hs.setAttribute("temp",e2.getEemail());
			return "redirect:/dash";
		}
		
		return "redirect:/login";
	}
	
	@RequestMapping("/dash")
	public String five(HttpSession hs) {
		
		if(hs.getAttribute("temp")!=null) {
			return "dash";
		}
		return "redirect:/login";
	}

	@RequestMapping("/gotocreated")
	public String seven() {
		return "index";
	}
	
	@RequestMapping("/logout")
	public String eight(HttpSession hs) {
		hs.invalidate();
		return "redirect:/login";
	}
}
