package day2_hibernate_relation.day2_hibernate_relation;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class employee {
	
	@Id
	private int eid;
	private String ename;
	private String email;
	private String eage;
	private company c1;
	
	
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getEage() {
		return eage;
	}
	public void setEage(String eage) {
		this.eage = eage;
	}
	public company getC1() {
		return c1;
	}
	public void setC1(company c1) {
		this.c1 = c1;
	}
	@Override
	public String toString() {
		return "employee [eid=" + eid + ", ename=" + ename + ", email=" + email + ", eage=" + eage + ", c1=" + c1 + "]";
	}
	
	
	
}
