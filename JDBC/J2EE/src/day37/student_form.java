package day37;
import java.sql.*;

public class student_form {

	public static void main(String[] args)throws Exception {
		
		
//		Class.forName("org.postgresql.Driver");
		Connection con  = DriverManager.getConnection("jdbc:postgresql://localhost:5432/college","postgres","Aniket@123");

//		PreparedStatement ps = con.prepareStatement("insert into student(std_name,std_email,std_pass,std_cpass) values('aniket','aniket.com','aniket@123','aniket@123')");
		
		PreparedStatement ps1 =con.prepareStatement("select * from student where std_usn =2");
		
//		ps.executeUpdate();
		
		ResultSet rs = ps1.executeQuery();
		
		while(rs.next())
		{
		System.out.println(rs.getInt(1));
		System.out.println(rs.getString(2));
		System.out.println(rs.getString(3));
		System.out.println(rs.getString(4));
		System.out.println(rs.getString(5));
		
		con.close();
		}
	}

}
