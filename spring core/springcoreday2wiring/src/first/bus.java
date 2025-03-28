package first;

public class bus {
	private int bid;
	private String bname;
	private String bstation;
	private passanger p1;
	
	
	public int getBid() {
		return bid;
	}
	public void setBid(int bid) {
		this.bid = bid;
	}
	public String getBname() {
		return bname;
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	public String getBstation() {
		return bstation;
	}
	public void setBstation(String bstation) {
		this.bstation = bstation;
	}
	public passanger getP1() {
		return p1;
	}
	public void setP1(passanger p1) {
		this.p1 = p1;
	}
	
	public void display() {
		System.out.println("bus id is " +bid);
		System.out.println("bus name is " +bname);
		System.out.println("bus station is " +bstation);
		
		System.out.println("passanger id "+p1.getPid());
		System.out.println("passanger name is :"+p1.getPname());
		System.out.println("passanger email is :"+p1.getPemail());
	}
	
	
	
	
}
