package com.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dao.staffdao;
import com.model.staff;

@Controller
public class staffcontroller {
	//why
	
	@Autowired
	staffdao sd;
	
	@RequestMapping("/additionpage")
	public void get() {
		int a=10,b=2,c;
		c=a+b;
		System.out.println("addition is "+c);
		
	}
	
	@RequestMapping("/contactpage")
	public String one() {
		return "contact";
	}
	
	@RequestMapping("/staffregpage")
	public String two() {
		return "staffreg";
	}
	
	
	@RequestMapping("/saveinfopage")
	public String three(@ModelAttribute staff sf ) {
		//how?
		System.out.println(sf);
		sd.register(sf);
		return "redirect:/displaystaff";
	}
	
	
	@RequestMapping("/aboutpage")
	public String four(Model m) {
		
		m.addAttribute("temp","my name is aniket");
		
		return "about";
	}
	
	
	@RequestMapping("/displaystaff")
	public String five( Model m) {
		
		List<staff> sa = sd.fetchinfo();
		m.addAttribute("kk",sa);
		return "displaystaff";
	}
	
	
	@RequestMapping("/deletestaffpage/{sid}")
	public String six(@PathVariable String sid) {
		sd.deletesinglerecord(sid);
		return "redirect:/displaystaff";
	}
	//how
	@RequestMapping("/editstaffpage/{sid}")
	public String seven(@PathVariable String sid, Model m) {
	List<staff> ls =sd.editrecord(sid);
	m.addAttribute("ed", ls);
		return "editstaffpages";
	}
	
	@RequestMapping("/updatestaffpage")
	public String eight(@ModelAttribute staff sk) {
		sd.updatestaff(sk);
		return "redirect:/displaystaff";
	}
	
	@RequestMapping("/searchpage/{sid}")
	public String nine(@PathVariable String sid) {
		System.out.println(sid);
		return "search";
	}
	
	
}
