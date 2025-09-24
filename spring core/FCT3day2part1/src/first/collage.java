package first;

public class collage {
	private int cid;
	private String cname;
	private String cemail;
	private course c1;
	public teacher t1;
	
	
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
	public course getC1() {
		return c1;
	}
	public void setC1(course c1) {
		this.c1 = c1;
	}
	
	public teacher gett1() {
		return t1;
	}
	
	public void sett1(teacher t1) {
		this.t1=t1;
	}
	
	
	public void display() {
		
		System.out.println("clg id is "+cid);
		System.out.println("clg name is "+cname);
		System.out.println("clg email is "+cemail);
		
		System.out.println("course id is :"+c1.getCourseid());
		System.out.println("course name is :"+c1.getCoursename());
		System.out.println("course duration is :"+c1.getCourseduration());
		
		System.out.println("teacher id is : "+t1.getTid());
		System.out.println("teacher name is : "+t1.getTname());
		System.out.println("teacher email is : "+t1.getTemail());
		
		
	}
}
