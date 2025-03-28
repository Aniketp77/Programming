package day3_hibernate_mapping.day3_hibernate_mapping;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class people {
	@Id
	private int pid;
	private String  pname;
	private String pemail;
	@ManyToOne
	private fan f1;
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
	public String getPemail() {
		return pemail;
	}
	public void setPemail(String pemail) {
		this.pemail = pemail;
	}
	public fan getF1() {
		return f1;
	}
	public void setF1(fan f1) {
		this.f1 = f1;
	}
	@Override
	public String toString() {
		return "people [pid=" + pid + ", pname=" + pname + ", pemail=" + pemail + ", f1=" + f1 + "]";
	}
	
	
	
	
	
}
