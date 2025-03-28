package day3_hibernate_m2m.day3_hibernate_m2m;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class projects {

	@Id
	private int pid;
	private String pname;
	
	@ManyToMany
	private List<emps> e1;

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public List<emps> getE1() {
		return e1;
	}

	public void setE1(List<emps> e1) {
		this.e1 = e1;
	}

	@Override
	public String toString() {
		return "projects [pid=" + pid + ", pname=" + pname + ", e1=" + e1 + "]";
	}

	
	
	
	

}
