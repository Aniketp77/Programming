package day36;
import java.sql.*;
import java.util.*;


public class JDBC_first_project {

	public static void main(String[] args) throws Exception {
		
		Scanner s1 =new Scanner(System.in);
		
		
		for(int i=0;i<=3;i++) {
		System.out.println("Enter Staff Name :");
		String a=s1.nextLine();
		System.out.println("Enter Staff Password :");
		String b=s1.nextLine();
		System.out.println("Enter Staff Conform Password:");
		String c=s1.nextLine();
		
		Class.forName("org.postgresql.Driver");
//		connection
		
		Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/college","postgres","Aniket@123");
		
		PreparedStatement ps =con.prepareStatement("insert into staff(Sname,Spass,Scpass) values('"+a+"','"+b+"','"+c+"') ");
		
		if(b.equalsIgnoreCase(c)) {
		ps.execute();
		System.out.println("record save");
		}
		else {
			System.out.println("invalid password");
		}
		
		
		con.close();
		}
		
		

	}

}
