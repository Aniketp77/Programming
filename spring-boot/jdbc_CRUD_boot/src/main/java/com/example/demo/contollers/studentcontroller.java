package com.example.demo.contollers;

import java.util.List;

import javax.websocket.server.PathParam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.models.student;
import com.example.demo.models.studentdao;


@Controller
public class studentcontroller {
	
	@Autowired
	studentdao sd;
	
	@RequestMapping("/")
	public String one() {
		return "index";
	}
	
	@RequestMapping("/register")
	public String two() {
		return "studentreg";
	}
	
	@RequestMapping("/saveregrecord")
	public String three(@ModelAttribute student s1) {
		
		sd.register(s1);
		return "redirect:/display";
	}
	
	@RequestMapping("/display")
	public String four(Model m) {
		
		
		List<student> l1=sd.display();
		
		m.addAttribute("temp",l1);
		return "display";
	}
	
	
	@RequestMapping("/sdelete/{sid}")
	public String five(@PathVariable String sid) {
		
		sd.deleterecord(sid);
		return "redirect:/display";
	}
	
	
	@RequestMapping("/sedit/{sid}")
	public String six(@PathVariable String sid, Model m) {
		
		List<student> l2= sd.editrecord(sid);
		
		m.addAttribute("temp1",l2);
		
		return "editstudent";
	}
	
	
	@RequestMapping("/updaterecord")
	public String seven(@ModelAttribute student ss) {
		
		System.out.println(ss);
		sd.updatestudent(ss);
		return "redirect:/display";
	}

}
