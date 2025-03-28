package com.example.demo.model;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Payment {
	@Id
	private String payid;
	private String pid;
	private String paytype;
	private String paymode;
	public String getPayid() {
		return payid;
	}
	public void setPayid(String payid) {
		this.payid = payid;
	}
	public String getPid() {
		return pid;
	}
	public void setPid(String pid) {
		this.pid = pid;
	}
	public String getPaytype() {
		return paytype;
	}
	public void setPaytype(String paytype) {
		this.paytype = paytype;
	}
	public String getPaymode() {
		return paymode;
	}
	public void setPaymode(String paymode) {
		this.paymode = paymode;
	}
	public Payment(String payid, String pid, String paytype, String paymode) {
		super();
		this.payid = payid;
		this.pid = pid;
		this.paytype = paytype;
		this.paymode = paymode;
	}
	public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Payment [payid=" + payid + ", pid=" + pid + ", paytype=" + paytype + ", paymode=" + paymode + "]";
	}
	
	
	
}
