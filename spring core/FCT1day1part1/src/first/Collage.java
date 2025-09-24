package first;

import java.util.Iterator;
import java.util.List;

public class collage {

	private int cid;
	private String cname;
	private String cemail;
	private String caddress;
	private List<String> cdepartment;
	
	
	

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

	public String getCemail() {
		return cemail;
	}


	public void setCemail(String cemail) {
		this.cemail = cemail;
	}


	public String getCaddress() {
		return caddress;
	}


	public void setCaddress(String caddress) {
		this.caddress = caddress;
	}


	public List<String> getCdepartment() {
		return cdepartment;
	}


	public void setCdepartment(List<String> cdepartment) {
		this.cdepartment = cdepartment;
	}


	public void display() {
		
		System.out.println("collage id is : "+cid);
		System.out.println("collage name is :"+cname);
		System.out.println("collage email is :"+cemail);
		System.out.println("collage address is :"+caddress);
		
		System.out.println("collage department is :");
		
		Iterator<String> itr = cdepartment.iterator();
		
		while (itr.hasNext()) {
			System.out.println(" "+itr.next());
		}
		
		
		
	}
	
}
