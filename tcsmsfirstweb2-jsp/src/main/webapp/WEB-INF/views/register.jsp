<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<body>
		<h2>User Registration Form</h2>
		<form action="register" method="post">
			<label for="username">Username:</label>
			<input type="text" id="username" name="username" placeholder="only letters" required><br><br>

			<label for="password">Password:</label> 
			<input type="password" id="password" name="password" placeholder="Qwsdf@14534" required><br><br>

		

			<input type="submit" value="Register">
			<input type="reset" value="Reset">
		</form>
	</body>
</body>
</html>  