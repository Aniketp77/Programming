package day2_hibernate_crud.day2_hibernate_crud;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class customer {
	@Id
	private int cid;
	private String cname;
	private String cage;
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public String getCage() {
		return cage;
	}
	public void setCage(String cage) {
		this.cage = cage;
	}
	@Override
	public String toString() {
		return "customer [cid=" + cid + ", cname=" + cname + ", cage=" + cage + "]";
	}
	
	
	
}
