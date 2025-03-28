<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">

<style >
.container{
width:500px;
height:600px;
border-style:groove;
aligment:center;
background: skyblue;
}
</style>
</head>
<body>

<div class="container">
<h1>Edit form</h1>
<c:forEach items="${ed}" var="e">

<form action="/staffmanagement/updatestaffpage" method="post">

<input type="hidden" name="sid" value="${e.sid}"class="form-control" placeholder="Enter staff name :"> <br> <br>
<input type="text" name="sname" value="${e.sname}"class="form-control" placeholder="Enter staff name :"> <br> <br>
<input type="email" name="semail" value="${e.semail}" class="form-control" placeholder="Enter staff email :"> <br> <br>
<input type="number" name="spass" value="${e.spass}"class="form-control" placeholder="Enter staff pass :"> <br> <br>
<input type="number" name="scpass" value="${e.scpass}"class="form-control" placeholder="Enter staff cpass :"> <br> <br>
<label>city</label> <select class="form-control" name="scity" value="${e.scity}">
<option value="pune" >pune</option>
<option value="bgm">bgm</option>
<option value="mumbai">mumbai</option>
<option value="raigad">raigad</option>
</select> <br> <br>

<input type="radio" name="sgender"  value="female">Female
<input type="radio" name="sgender"  value="male">Male <br> <br>

<button type="submit" class="btn btn-primary" >Update</button>
</form>
</c:forEach>
</div>
</body>
</html>