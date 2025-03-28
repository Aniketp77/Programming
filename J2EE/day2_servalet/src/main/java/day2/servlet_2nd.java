package day2;
import java.io.IOException;
import java.util.*;
import javax.servlet.http.*;

public class servlet_2nd extends HttpServlet{

	public void doPost(HttpServletRequest req, HttpServletResponse res)throws IOException {
		System.out.println("hey don't be oversmart");
		
		String x,y;
		
		x=req.getParameter("user");
		y=req.getParameter("pass");
		
		if(x.equals("aniket")&&y.equals("123")) {
			res.getWriter().println("login successful");
		}else {
			res.getWriter().println("login faild!");		
			}
	}

}
