<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
<style>


.main{
height : 600px;
width : 500px;
border-style: : groove;
  background-color: skyblue;
}

</style>
</head>
<body>
<center>
<div class="main">
<h1>Customer Registration Form</h1>
	<form action="savecustomerinfo" method="post" class ="form-control">
	<label>Name :</label>
	<input type="text" name="cname"  class ="form-control" placeholder="Enter your Name : " ><br> <br>
	<label>Email ID :</label>
	<input type="email" name="cemail"  class ="form-control" placeholder="Enter your Email" ><br> <br>
	<label>Password :</label>
	<input type="text" name="cpass"  class ="form-control" placeholder="Enater your pass" ><br> <br>
	<label>Conform password :</label>
	<input type="text" name="ccpass"  class ="form-control" placeholder="Enter your conform pass" ><br> <br>
	<button type="submit" class="btn btn-primary">Register</button>
	</form>
</div>
</center>
</body>
</html>