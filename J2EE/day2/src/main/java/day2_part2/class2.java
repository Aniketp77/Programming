package day2_part2;

import java.sql.*;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/checkdata")
public class class2 extends HttpServlet{
	public void doPost(HttpServletRequest req, HttpServletResponse res){
		
		String x,y;
		
		x=req.getParameter("t1");
		y=req.getParameter("t2");
		
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/animal","root","");
		PreparedStatement ps1= con.prepareStatement("select *from users where uname='"+x+"' and upass='"+y+"'");
		ResultSet rs = ps1.executeQuery();
		
		
		if(rs.next()) {
			res.getWriter().println("login successful");
			
		}else {
			res.getWriter().println("faild!");
		}
		
		}catch(Exception e) {
			
			
		}
		

	}

}
