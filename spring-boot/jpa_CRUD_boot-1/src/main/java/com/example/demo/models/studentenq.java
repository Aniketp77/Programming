package com.example.demo.models;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class studentenq {
	@Id
	private String sid;
	private String sname;
	private String sphone;
	private String semail;
	private String sdomain;
	private String sdate;
	private String stime;
	private String sarea;
	private String scity;
	private String sstate;
	private String spostcode;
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
	public String getSphone() {
		return sphone;
	}
	public void setSphone(String sphone) {
		this.sphone = sphone;
	}
	public String getSemail() {
		return semail;
	}
	public void setSemail(String semail) {
		this.semail = semail;
	}
	public String getSdomain() {
		return sdomain;
	}
	public void setSdomain(String sdomain) {
		this.sdomain = sdomain;
	}
	public String getSdate() {
		return sdate;
	}
	public void setSdate(String sdate) {
		this.sdate = sdate;
	}
	public String getStime() {
		return stime;
	}
	public void setStime(String stime) {
		this.stime = stime;
	}
	public String getSarea() {
		return sarea;
	}
	public void setSarea(String sarea) {
		this.sarea = sarea;
	}
	public String getScity() {
		return scity;
	}
	public void setScity(String scity) {
		this.scity = scity;
	}
	public String getSstate() {
		return sstate;
	}
	public void setSstate(String sstate) {
		this.sstate = sstate;
	}
	public String getSpostcode() {
		return spostcode;
	}
	public void setSpostcode(String spostcode) {
		this.spostcode = spostcode;
	}
	@Override
	public String toString() {
		return "studentenq [sid=" + sid + ", sname=" + sname + ", sphone=" + sphone + ", semail=" + semail
				+ ", sdomain=" + sdomain + ", sdate=" + sdate + ", stime=" + stime + ", sarea=" + sarea + ", scity="
				+ scity + ", sstate=" + sstate + ", spostcode=" + spostcode + "]";
	}
	
	
	
}
