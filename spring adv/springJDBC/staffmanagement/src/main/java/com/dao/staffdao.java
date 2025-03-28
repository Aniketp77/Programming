package com.dao;

import java.util.List;
import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;

import com.config.fetchstaff;
import com.model.staff;

public class staffdao {
	
	JdbcTemplate t1;
	
	
	
	
	
	public void setT1(JdbcTemplate t1) {
		this.t1 = t1;
	}





	public void register(staff sf) {
		
		String s1 = UUID.randomUUID().toString();
		s1=s1.substring(0, 3);
		t1.update("insert into staff values('"+s1+"','"+sf.getSname()+"','"+sf.getSemail()+"','"+sf.getSpass()+"','"+sf.getScpass()+"','"+sf.getScity()+"','"+sf.getSgender()+"')");
		
	}
	
	public List<staff> fetchinfo() {
		List <staff> l1=  t1.query("select * from staff", new fetchstaff());
		
		return l1;
	}





	public void deletesinglerecord(String sid) {
		
		t1.update("delete from staff where sid='"+sid+"'");
		
	}


//how


	public List<staff> editrecord(String sid) {
		List<staff> lt =t1.query("select * from staff where sid='"+sid+"'",new fetchstaff());
		return lt;
	}


	public void updatestaff(staff sk) {
		t1.update("update staff set sname='"+sk.getSname()+"', semail='"+sk.getSemail()+"',spass='"+sk.getSpass()+"',scpass='"+sk.getScpass()+"',scity='"+sk.getScity()+"',sgender='"+sk.getSgender()+"'where sid='"+sk.getSid()+"'");
		
	}
	
	

}
