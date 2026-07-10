<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Signup</title>

<style>
body {
	font-family: Arial;
	background: #f2f2f2;
}

.container {
	width: 350px;
	margin: 80px auto;
	background: white;
	padding: 20px;
	border-radius: 10px;
	box-shadow: 0px 0px 10px gray;
}

input {
	width: 100%;
	padding: 10px;
	margin-top: 10px;
	margin-bottom: 10px;
}

button {
	width: 100%;
	padding: 10px;
	background: green;
	color: white;
	border: none;
	cursor: pointer;
}

a {
	text-decoration: none;
}
</style>

</head>

<body>

	<div class="container">

		<h2 align="center">User Signup</h2>

		<form action="signup" method="post">

			<input type="text" name="fullName" placeholder="Full Name" required>

			<input type="email" name="email" placeholder="Email" required>

			<input type="text" name="phone" placeholder="Phone Number" required>

			<input type="password" name="password" placeholder="Password"
				required> <input type="text" name="address"
				placeholder="Address" required>

			<button type="submit">Signup</button>

		</form>

		<br> Already have an account? <a href="login.jsp"> Login Here
		</a>

	</div>

</body>
</html>