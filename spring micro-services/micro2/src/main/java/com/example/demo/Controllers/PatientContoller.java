package com.example.demo.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PatientContoller {

	@GetMapping("/patient")
	public String one() {
		return "omkar,vishal,adarsh,rahul";
	}
}
