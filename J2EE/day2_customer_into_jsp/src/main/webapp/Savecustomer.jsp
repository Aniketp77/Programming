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
String a,b,c,d,e;

a=request.getParameter("cusername");
b=request.getParameter("cpass");
c=request.getParameter("ccpass");
d=request.getParameter("cemail");
e=request.getParameter("cgender");

Class.forName("com.mysql.cj.jdbc.Driver");
Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/animal","root","");

PreparedStatement ps =con.prepareStatement("insert into customers(cusername,cpass,ccpass,cemail,cgender) values('"+a+"','"+b+"','"+c+"','"+d+"','"+e+"')");

ps.executeUpdate();

out.println("register successful");
out.println("window.location.href='display.jsp");
%>
</body>
</html>