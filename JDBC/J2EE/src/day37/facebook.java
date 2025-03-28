package day37;
import java.sql.*;
import java.util.*;

public class facebook {

	public static void main(String[] args)throws Exception {
		
	
		
		
		Class.forName("org.postgresql.Driver");
		
		Connection con =DriverManager.getConnection("jdbc:postgresql://localhost:5432/college","postgres","Aniket@123");
		
		
		Scanner s1 =new Scanner(System.in);
		int choice=0;
		
		System.out.println("*****************************************************************");
		
		do {
		
		System.out.println("Enter your choice! \n--------------------------");
		System.out.println("1.Registration \n2.Login \n3.Update \n4.Forget \n5.Exit\n");
		 choice = s1.nextInt();
		
		switch(choice) {
		case 1 :
			String a,b,c,d;
			System.out.println("******************FACEBOOK REGISTRATION FORM*********************");
			
			System.out.println("Enter username :");
			a=s1.next();
			
			System.out.println("Enter Email :");
			b=s1.next();
			
			System.out.println("Enter user password : ");
			c=s1.next();
			
			System.out.println("Enter conform password : ");
			d=s1.next();
			
			PreparedStatement ps1 = con.prepareStatement("insert into facebook(username,email,userpassword,conform_password)values('"+a+"','"+b+"','"+c+"','"+d+"')");
			ps1.executeUpdate();
			
			
			System.out.println("*********************REGISTRATION SUCCESFULL*********************");
			
//			con.close();
			break;
		case 2 :
			String x,y;
			
			System.out.println("************************LOGIN FORM***************************");
			System.out.println("Enter username ");
			x=s1.next();
			
			System.out.println("Enter User Password ");
			y=s1.next();
			
			PreparedStatement ps =con.prepareStatement(" select * from facebook where username = '"+x+"' and userpassword = '"+y+"'");
			ResultSet rs= ps.executeQuery();
			
			if(rs.next()) {
				System.out.println("login successful");
			}
			else {
				System.out.println("login fails!---try again");
			}
			break;
			
		case 3 :
			
			String m,n;
			System.out.println("-----------------------UPDATE-----------------------");
			
			System.out.println("Enter your user name :");
			 m =s1.next();
			
			PreparedStatement ps3 =con.prepareStatement("select * from facebook where username='"+m+"'");
			ResultSet rs3 = ps3.executeQuery();
			
			if(rs3.next()) {
				System.out.println("Enter user name do you want to change : ");
				n=s1.next();
				
			PreparedStatement pss3 =	con.prepareStatement("update facebook set='"+n+"' where username='"+m+"'");
			int ans3 = pss3.executeUpdate();
			
			if(ans3>0) {
				System.out.println("completed your updation process");
			}
			}
			else {
				System.out.println("in valid user name");
			}
			
			

		case 4:
			
			String j;
			String p,q;
			System.out.println("Enter user name :");
			j=s1.next();
			
			PreparedStatement ps4 = con.prepareStatement("select * from facebook where username='"+j+"'");
			ResultSet rs4= ps4.executeQuery();
			
			if(rs4.next()) {
				System.out.println("Enter User password !");
				p=s1.next();
				System.out.println("conform Password");
				q=s1.next();
				
				PreparedStatement pss4 =con.prepareStatement("update facebook set userpassword='"+p+"', conform_password='"+q+"' where username='"+j+"'");
				int ans=pss4.executeUpdate();
				
				if(p.equals(q)) {
					System.out.println("forget succesfull");
				}
				else {
					System.out.println("invalid conform password");
				}
			}
			else {
				System.out.println("invalid user name ");
			}
			break;
			
		default :
			System.out.println("invalid choice");
			
		}
	}while(choice!=4);
		
		con.close();
}
		
		
		
}

