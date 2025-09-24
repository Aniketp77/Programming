package first;

public class staff {
	private int sid;
	private String sname;
	private String spass;
	private String saddress;
	
	
	
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getSpass() {
		return spass;
	}
	public void setSpass(String spass) {
		this.spass = spass;
	}
	public String getSaddress() {
		return saddress;
	}
	public void setSaddress(String saddress) {
		this.saddress = saddress;
	}
	
	public void display() {
		System.out.println("Staff ID is " + sid);
		System.out.println("Staff sname is " + sname);
		System.out.println("Staff spass is " + spass);
		System.out.println("Staff saddress is " + saddress);
		
	}
	
}
