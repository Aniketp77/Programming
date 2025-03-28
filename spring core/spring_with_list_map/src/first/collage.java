package first;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class collage {

	 private int cid;
	    private String cname;
	    private String cemail;
	    private String caddress;
	    private List<String> departments;
	    private Map<String, String> facultyDetails;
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
		public List<String> getDepartments() {
			return departments;
		}
		public void setDepartments(List<String> departments) {
			this.departments = departments;
		}
		public Map<String, String> getFacultyDetails() {
			return facultyDetails;
		}
		public void setFacultyDetails(Map<String, String> facultyDetails) {
			this.facultyDetails = facultyDetails;
		}
	    
	    
		  public void display() {
		        System.out.println("Collage ID: " + cid);
		        System.out.println("Collage Name: " + cname);
		        System.out.println("Collage Email: " + cemail);
		        System.out.println("Collage Address: " + caddress);

		        System.out.println("\nDepartments:");
		        Iterator<String> deptItr = departments.iterator();
		        while (deptItr.hasNext()) {
		            System.out.println("- " + deptItr.next());
		        }

		        System.out.println("\nFaculty Details:");
		        Set<Map.Entry<String, String>> entrySet = facultyDetails.entrySet();
		        Iterator<Map.Entry<String, String>> mapItr = entrySet.iterator();
		        while (mapItr.hasNext()) {
		            Map.Entry<String, String> entry = mapItr.next();
		            System.out.println("- " + entry.getKey() + " : " + entry.getValue());
		        }
		    }
}
