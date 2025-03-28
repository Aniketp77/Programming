package com.example.demo.models;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;

import org.springframework.data.annotation.Transient;

@Entity
public class Product {
	
	@Id
	public String pid;
	private String uid;
	private String pname;
	private String pprice;
	@Transient
	private List<Payment> payinfo=new ArrayList<Payment>();
	public String getPid() {
		return pid;
	}
	public void setPid(String pid) {
		this.pid = pid;
	}
	public String getUid() {
		return uid;
	}
	public void setUid(String uid) {
		this.uid = uid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getPprice() {
		return pprice;
	}
	public void setPprice(String pprice) {
		this.pprice = pprice;
	}
	public List<Payment> getPayinfo() {
		return payinfo;
	}
	public void setPayinfo(List<Payment> payinfo) {
		this.payinfo = payinfo;
	}
	public Product(String pid, String uid, String pname, String pprice, List<Payment> payinfo) {
		super();
		this.pid = pid;
		this.uid = uid;
		this.pname = pname;
		this.pprice = pprice;
		this.payinfo = payinfo;
	}
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Product [pid=" + pid + ", uid=" + uid + ", pname=" + pname + ", pprice=" + pprice + ", payinfo="
				+ payinfo + "]";
	}
	
	
}
