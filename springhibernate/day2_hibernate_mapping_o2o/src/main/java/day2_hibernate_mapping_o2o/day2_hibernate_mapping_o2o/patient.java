package day2_hibernate_mapping_o2o.day2_hibernate_mapping_o2o;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class patient {
	@Id
	private int pid;
	private String pname;
	private String paddress;
	@OneToOne
	private doctor d1;
	
	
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
	public String getPaddress() {
		return paddress;
	}
	public void setPaddress(String paddress) {
		this.paddress = paddress;
	}
	public doctor getD1() {
		return d1;
	}
	public void setD1(doctor d1) {
		this.d1 = d1;
	}
	
	
	@Override
	public String toString() {
		return "patient [pid=" + pid + ", pname=" + pname + ", paddress=" + paddress + ", d1=" + d1 + "]";
	}
	

	
	
	
	
}
