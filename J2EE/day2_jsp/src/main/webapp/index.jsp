<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>welcome</h1>
	<%
		int age = 3;
		if(age>=18){
			%> 
			<h1 style ="color:green">  age is valid for voting! </h1>
		<% 
		}
		else{
		%>
			<h1 style ="color:red">  age is Invalid for voting! </h1>
		
		<%
			}
		 %>	
</body>
</html>