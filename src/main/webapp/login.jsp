<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login | Natural Food Order</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, sans-serif;
}

body{
    background:#f2f2f2;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}

.container{
    width:350px;
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0px 0px 10px rgba(0,0,0,0.2);
}

h2{
    text-align:center;
    color:green;
    margin-bottom:20px;
}

input{
    width:100%;
    padding:12px;
    margin:10px 0;
    border:1px solid #ccc;
    border-radius:5px;
}

button{
    width:100%;
    padding:12px;
    background:green;
    color:white;
    border:none;
    border-radius:5px;
    font-size:16px;
    cursor:pointer;
}

button:hover{
    background:#006400;
}

.error{
    color:red;
    text-align:center;
    margin-bottom:15px;
}

.link{
    text-align:center;
    margin-top:15px;
}

.link a{
    color:green;
    text-decoration:none;
    font-weight:bold;
}

.link a:hover{
    text-decoration:underline;
}

</style>

</head>

<body>

<div class="container">

<h2>User Login</h2>

<%
String error = request.getParameter("error");

if(error != null){
%>

<p class="error"><%= error %></p>

<%
}
%>

<form action="login" method="post">

    <input type="email"
           name="email"
           placeholder="Enter Email"
           required>

    <input type="password"
           name="password"
           placeholder="Enter Password"
           required>

    <button type="submit">Login</button>

</form>

<div class="link">

    <p>Don't have an account?</p>

    <a href="signup.jsp">Register Here</a>

</div>

</div>

</body>
</html>