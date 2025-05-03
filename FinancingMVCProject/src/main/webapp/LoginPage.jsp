<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sign in</title>
<link rel="stylesheet" type="text/css" href="css/login-style.css">
</head>
<body>
<!-- Header navigation bar -->
<header>
	<div id="logo">
	    <img src="images/logo_white.png" alt="RapidAutos Logo">
	</div>
	<div id="navbar">
	     <ul>
	         <li><a href="index.jsp">Home</a></li>
	         <li><a id="selectednav" href="LoginPage.jsp">Payments</a></li>
	         <li><a href="FinancingMVCProject/MainServlet?operation=addcustomer">Contact</a></li>
	         <li><a href="AboutPage.jsp">About</a></li>
	     </ul>
    </div>
</header>
<div id="main">
	<div id="logincontainer">
	    <h1>Sign in</h1>
	    <form action="FinancingMVCProject/MainServlet" method="post">
	        <label for="username">Customer Number</label>
	        <input type="text" id="username" name="username" id="username">
	        <input type="submit" value="Submit" id="submit">
	        <input name="operation" value="searchcustomer" type="hidden">
	    </form>
	</div>
</div>
<footer>
	<div class="footercolumn">
		<br>
		<p>&copy; 2025 RapidAutos. All rights reserved.</p>
		<p><i>Fast and reliable financing solutions for your automotive needs.</i></p>
		
	</div>
	<div class="footercolumn">
		<p>Lundavägen 44B</p>
		<p>212 19, Malmö</p>
		<p>Sweden</p>
	</div>
</footer>
</body>
</html>