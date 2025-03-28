<%@page import="java.util.UUID"%>
<%@page import="java.sql.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
	String pname,pnumber,pemail,pdate,ptime,parea,pcity,pstate,pincode;

	
	pname = request.getParameter("pname");
	pnumber = request.getParameter("pnumber");
	pemail = request.getParameter("pemail");
	pdate = request.getParameter("pdate");
	ptime = request.getParameter("ptime");
	parea = request.getParameter("parea");
	pcity = request.getParameter("pcity");
	pstate = request.getParameter("pstate");
	pincode = request.getParameter("pincode");
	
	Class.forName("org.postgresql.Driver");

	Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/hospital", "postgres", "Aniket@123");

	
	String pid= UUID.randomUUID().toString();
	 pid = pid.substring(0, 4);
	
	
	PreparedStatement ps = con.prepareStatement("insert into patient_info values('"+pid+"','"+pname+"','"+pnumber+"','"+pemail+"','"+pdate+"','"+ptime+"','"+parea+"','"+pcity+"','"+pstate+"','"+pincode+"')");
	int canform = ps.executeUpdate();
	
	if (canform > 1) {
	    out.println("Appointment Booked Successfully");
	} else {
	    out.println("Failed to book appointment");
	}
%>
</body>
</html>