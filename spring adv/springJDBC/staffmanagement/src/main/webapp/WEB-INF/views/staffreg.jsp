<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
<h1>Staff registration form</h1>
<form action="saveinfopage" method="post">
<input type="text" name="sname" class="form-control" placeholder="Enter staff name :"> <br> <br>
<input type="email" name="semail" class="form-control" placeholder="Enter staff email :"> <br> <br>
<input type="text" name="spass" class="form-control" placeholder="Enter staff pass :"> <br> <br>
<input type="text" name="scpass" class="form-control" placeholder="Enter staff cpass :"> <br> <br>
<label>city</label> <select class="form-control" name="scity">
<option value="pune">pune</option>
<option value="bgm">bgm</option>
<option value="mumbai">mumbai</option>
<option value="raigad">raigad</option>
</select> <br> <br>

<input type="radio" name="sgender" value="female">Female
<input type="radio" name="sgender" value="male">Male <br> <br>

<button type="submit" class="btn btn-primary" >Register</button>
</form>
</div>
</body>
</html>