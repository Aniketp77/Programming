package com.example.demo.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class DoctorController {

	@Autowired
	public RestTemplate t1;
	
	@GetMapping("/doctor")
	public String one() {
		String x = t1.getForObject("http://localhost:8081/patient", String.class);
		return "doctor name is : arun " + x;
	}
}
