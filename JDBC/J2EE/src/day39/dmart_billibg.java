package day39;

import java.sql.Connection;
import java.sql.*;
import java.util.*;

public class dmart_billibg {

	public static void main(String[] args)throws Exception {
		
		Class.forName("org.postgresql.Driver");
		Connection con =DriverManager.getConnection("jdbc:postgresql://localhost:5432/dmart","postgres","Aniket@123");
		
		Scanner s1 = new Scanner(System.in);
		
		System.out.println("----------------------WELCOME TO DMART-------------------------");
		
		System.out.println("Do you vaccinated YES or NO :");
		String y =s1.next();
		
		if(y.equalsIgnoreCase("yes")) {
			
			String n;
			System.out.println("Do you have any Unnecessary Things with you YES OR NO :");
			n=s1.next();
			
			if(n.equalsIgnoreCase("no")) {
				String user_name,user_address;
				long user_number=0;
				
				System.out.println("Enter your name ");
				user_name=s1.next();
				
				try {
				System.out.println("Enter your mob number ");
				user_number=s1.nextLong();
				}
				catch (InputMismatchException e){
					System.out.println("plz... Enter valid input");
				}
				
				System.out.println("Enter your address");
				user_address=s1.next();
				
				PreparedStatement user =con.prepareStatement("insert into users(user_name,user_number,user_address) values('"+user_name+"','"+user_number+"','"+user_address+"')");
				user.executeUpdate();
				
				String info_correct;
				System.out.println("plz check your infomation is correct or not once again YES/NO");
				info_correct = s1.next();
				
				if(info_correct.equalsIgnoreCase("yes")) {
					
					
					
				}
				
				else {
					System.out.println("plzz tell us which information do you want to change");
					System.out.println("1.Username\n2.UserNumber\n3.Address");
					int choice = s1.nextInt();
					long number ;
					
					long change_mobnumber;
					String change_username,change_address;
					
					do {
					switch(choice) {
					case 1:
						System.out.println("Enter your Mob name : ");
						number = s1.nextInt();
						PreparedStatement ps1 =	con.prepareStatement("select * from users where user_number='"+number+"'");
						boolean rs1 = ps1.execute();
						
						if(rs1==true) {
							System.out.println("Enter your user name do you want to change :");
							change_username=s1.next();
							PreparedStatement pss1 =con.prepareStatement("update users set user_name ='change_username' where user_number='"+number+"'");
							pss1.executeUpdate();
							System.out.println("updated your user name");
						}
						else {
							System.out.println("invalid mob number");
						}
						break;
					case 2:
						System.out.println("Enter your Mob name : ");
						number = s1.nextInt();
						PreparedStatement ps2 =	con.prepareStatement("select * from users where user_number='"+number+"'");
						boolean rs2 = ps2.execute();
						
						if(rs2==true) {
							System.out.println("Enter your mob number do you want to change! :");
							change_mobnumber=s1.nextLong();
							PreparedStatement pss2 =con.prepareStatement("update users set user_number ='change_mobnumber' where user_number='"+number+"'");
							pss2.executeUpdate();
							System.out.println("updated your mob number");
						}
						else {
							System.out.println("invalid mob number");
						}
						break;
					case 3:
						System.out.println("Enter your Mob name : ");
						
						number = s1.nextInt();
						PreparedStatement ps3 =	con.prepareStatement("select * from users where user_number='"+number+"'");
						boolean rs3 = ps3.execute();
						
						if(rs3==true) {
							System.out.println("Enter your address do you want to change! :");
							change_address=s1.next();
							PreparedStatement pss3 =con.prepareStatement("update users set user_address ='change_address' where user_number='"+number+"'");
							pss3.executeUpdate();
							System.out.println("updated your mob number");
						}
						else {
							System.out.println("invalid mob number");
						}
						break;
					}
						
					}while(choice!=3);
				}
			
			}
			else {
				System.out.println("Handover to police...Take it as very serious matter!");
			}
			
			
		}
		else {
			System.out.println("----------------------VISIT AGAIN-------------------------");

		}
		
		
		con.close();

	}

}
