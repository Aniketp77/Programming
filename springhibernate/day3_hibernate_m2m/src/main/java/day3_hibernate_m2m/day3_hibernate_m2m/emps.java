package day3_hibernate_m2m.day3_hibernate_m2m;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class emps {

	@Id
	private int eid;
	private String ename;
	private String eemail;
	
	@ManyToMany
	private List<projects> p1;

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

	public List<projects> getP1() {
		return p1;
	}

	public void setP1(List<projects> p1) {
		this.p1 = p1;
	}

	@Override
	public String toString() {
		return "emps [eid=" + eid + ", ename=" + ename + ", eemail=" + eemail + ", p1=" + p1 + "]";
	}

	
	
	
	
}
