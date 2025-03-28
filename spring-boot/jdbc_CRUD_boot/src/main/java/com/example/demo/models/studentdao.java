package com.example.demo.models;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.example.demo.fetchinfo.displayinfo;

@Service
public class studentdao {

	@Autowired
	JdbcTemplate t1;
	public void register(student s1) {
		t1.update("insert into student(sname,spass,scpass,sgender,semail,snumber,saddress) values('"+s1.getSname()+"','"+s1.getSpass()+"','"+s1.getScpass()+"','"+s1.getSgender()+"','"+s1.getSemail()+"','"+s1.getSnumber()+"','"+s1.getSaddress()+"')");
	}
	
	
	public List<student> display() {
		List<student> l1 = t1.query("select * from student ", new displayinfo());
		return l1;
	}


	public void deleterecord(String sid) {
		
		t1.update("delete from student where sid='"+sid+"'");
		
	}


	public List<student> editrecord(String sid) {
		
	List<student> l2 = 	t1.query("select * from student where sid='"+sid+"' ", new displayinfo());
	
	return l2;
	}


	public void updatestudent(student ss) {
		
		t1.update("update student set sname ='"+ss.getSname()+"',spass = '"+ss.getSpass()+"',scpass='"+ss.getScpass()+"',sgender = '"+ss.getSgender()+"',semail='"+ss.getSemail()+"',snumber='"+ss.getSnumber()+"',saddress='"+ss.getSaddress()+"' where sname='"+ss.getSname()+"'");

	}




}
