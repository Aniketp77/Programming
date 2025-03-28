package com.example.demo.models;

public class Payment {

	private String payid;
	private String paytype;
	private String paymode;
	public String getPayid() {
		return payid;
	}
	public void setPayid(String payid) {
		this.payid = payid;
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
	public Payment(String payid, String paytype, String paymode) {
		super();
		this.payid = payid;
		this.paytype = paytype;
		this.paymode = paymode;
	}
	public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Payment [payid=" + payid + ", paytype=" + paytype + ", paymode=" + paymode + "]";
	}
	
	
}
