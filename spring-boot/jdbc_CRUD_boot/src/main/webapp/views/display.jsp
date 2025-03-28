<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
  <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
  
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">

</head>
<body>

<table  class="table table-bordered border-primary">
<tr>
<th>id</th>
<th>Name</th>
<th>Password</th>
<th>Conform Password</th>
<th>Gender</th>
<th>E-mail</th>
<th>Phone number</th>
<th>Address</th>
<th>Action</th>

</tr>

<c:forEach items="${temp}" var='e'>
<tr>
<td>${e.sid}</td>
<td>${e.sname}</td>
<td>${e.spass}</td>
<td>${e.scpass}</td>
<td>${e.sgender}</td>
<td>${e.semail}</td>
<td>${e.snumber}</td>
<td>${e.saddress}</td>
<td>
<a href="sedit/${e.sid}" class="btn btn-primary">Edit</a> |
<a href="sdelete/${e.sid}" class="btn btn-danger">Delete</a>

</td>
</tr>
</c:forEach>
</table>

</body>
</html>