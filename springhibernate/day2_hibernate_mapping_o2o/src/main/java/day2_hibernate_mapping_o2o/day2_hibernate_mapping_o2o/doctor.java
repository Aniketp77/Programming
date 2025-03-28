package day2_hibernate_mapping_o2o.day2_hibernate_mapping_o2o;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class doctor {
	@Id
	private int did;
	private String dname;
	private String demail;
	private String dedu;
	@OneToOne
	private patient p1;
	
	
	public int getDid() {
		return did;
	}
	public void setDid(int did) {
		this.did = did;
	}
	public String getDname() {
		return dname;
	}
	public void setDname(String dname) {
		this.dname = dname;
	}
	public String getDemail() {
		return demail;
	}
	public void setDemail(String demail) {
		this.demail = demail;
	}
	public String getDedu() {
		return dedu;
	}
	public void setDedu(String dedu) {
		this.dedu = dedu;
	}
	public patient getP1() {
		return p1;
	}
	public void setP1(patient p1) {
		this.p1 = p1;
	}
	@Override
	public String toString() {
		return "doctor [did=" + did + ", dname=" + dname + ", demail=" + demail + ", dedu=" + dedu + ", p1=" + p1 + "]";
	}
	
	
	
	

}
