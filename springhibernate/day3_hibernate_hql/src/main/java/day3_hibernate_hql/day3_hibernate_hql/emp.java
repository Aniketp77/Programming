package day3_hibernate_hql.day3_hibernate_hql;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class emp {
	@Id
	private int eid;
	private String ename;
	private String eemail;
	private String epass;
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
	
	
	
	@Override
	public String toString() {
		return "emp [eid=" + eid + ", ename=" + ename + ", eemail=" + eemail + ", epass=" + epass + "]";
	}
	
	
	
}
