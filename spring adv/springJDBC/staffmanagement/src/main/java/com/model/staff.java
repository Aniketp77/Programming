package com.model;

public class staff {
	private String sid;
	private String sname;
	private String semail;
	private String spass;
	private String scpass;
	private String scity;
	private String sgender;
	public String getSid() {
		return sid;
	}
	public void setSid(String sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getSemail() {
		return semail;
	}
	public void setSemail(String semail) {
		this.semail = semail;
	}
	public String getSpass() {
		return spass;
	}
	public void setSpass(String spass) {
		this.spass = spass;
	}
	public String getScpass() {
		return scpass;
	}
	public void setScpass(String scpass) {
		this.scpass = scpass;
	}
	public String getScity() {
		return scity;
	}
	public void setScity(String scity) {
		this.scity = scity;
	}
	public String getSgender() {
		return sgender;
	}
	public void setSgender(String sgender) {
		this.sgender = sgender;
	}
	@Override
	public String toString() {
		return "staff [sid=" + sid + ", sname=" + sname + ", semail=" + semail + ", spass=" + spass + ", scpass="
				+ scpass + ", scity=" + scity + ", sgender=" + sgender + "]";
	}
	
	
	
}
