<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
 <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">

</head>
<body>
<form action="/searchpage/${sid}" method="post">
<input type="search" name="search" placeholder="Search"class="form-control">
<button type="submit" class="btn btn-primary" >Search</button>

</form>
<table border="1px" class="table">
<tr>
<th>ID</th>
<th>NAME</th>
<th>EMAIL</th>
<th>PASS</th>
<th>CPASS</th>
<th>CITY</th>
<th>GENDER</th>
<th>ACTION</th>
</tr>

<c:forEach items="${kk}" var="e">
<tr>
<td> ${e.sid}</td>
<td> ${e.sname}</td>
<td> ${e.semail}</td>
<td> ${e.spass}</td>
<td> ${e.scpass}</td>
<td> ${e.scity}</td>
<td> ${e.sgender}</td>
<td>
<a href="editstaffpage/${e.sid}" class="btn btn-primary">EDIT</a>
<a href="deletestaffpage/${e.sid}" class="btn btn-danger">DELETE</a>
</td>
</tr>
</c:forEach>
</table>

</body>
</html>