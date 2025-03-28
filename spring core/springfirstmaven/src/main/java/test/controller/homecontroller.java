package test.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class homecontroller {
	
	@RequestMapping("/aniket")
	public void one() {
		System.out.println("hey this is u know :");
	}
	
}
