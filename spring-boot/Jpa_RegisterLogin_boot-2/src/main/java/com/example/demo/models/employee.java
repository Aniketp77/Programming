package com.example.demo.models;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class employee {

	@Id
	public String eid;
	public String ename;
	public String eemail;
	public String epass;
	public String ecpass;
	public String getEid() {
		return eid;
	}
	public void setEid(String eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String getEemail() {
		return eemail;
	}
	public void setEemail(String eemail) {
		this.eemail = eemail;
	}
	public String getEpass() {
		return epass;
	}
	public void setEpass(String epass) {
		this.epass = epass;
	}
	public String getEcpass() {
		return ecpass;
	}
	public void setEcpass(String ecpass) {
		this.ecpass = ecpass;
	}
	@Override
	public String toString() {
		return "employee [eid=" + eid + ", ename=" + ename + ", eemail=" + eemail + ", epass=" + epass + ", ecpass="
				+ ecpass + "]";
	}
	
	
	
	
	
}
