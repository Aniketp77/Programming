package day3_hibernate_mapping.day3_hibernate_mapping;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

//remaining mapping 

@Entity
public class fan {
	@Id
	private int fid;
	private String fname;
	
	@OneToMany
	private List<people> p1;
	
	
	public int getFid() {
		return fid;
	}
	public void setFid(int fid) {
		this.fid = fid;
	}
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public List<people> getP1() {
		return p1;
	}
	public void setP1(List<people> p1) {
		this.p1 = p1;
	}
	@Override
	public String toString() {
		return "fan [fid=" + fid + ", fname=" + fname + ", p1=" + p1 + "]";
	}
	
	
	
	
}
