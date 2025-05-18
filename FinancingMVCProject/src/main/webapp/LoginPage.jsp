<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<script 
	src="https://code.jquery.com/jquery-3.7.1.min.js"
	integrity="sha384-1H217gwSVyLSIfaLxHbE7dRb3v4mYCKbpQvzx0cegeju1MVsGrX5xXxAvs/HgeFs"
	crossorigin="anonymous">
</script>
<script src="js/weather.js"></script>
<script src="js/header_sizing.js"></script>
<script src="js/login_validation.js"></script>
<link rel="stylesheet" type="text/css" href="css/login-style.css">
<title>Search customer | RapidAutos</title>
<link rel="icon" type="image/png" href="images/favicon.png">
</head>
<body>

<% String errorMessage = (String)request.getAttribute("errorMessage"); %>

<!-- Header and navigation bar -->
<header>
	<div id="logo">
	    <img src="images/logo_white.png" alt="RapidAutos Logo">
			<a href="Home.jsp"></a>
	</div>
	<div id="weather">
        <img id="weathericon" src="images/weather_icon.png" alt="Weather Icon">
        <p id="weatherdescription"><strong id="weathername"></strong></p>
        <p id="weatherlocation"></p>
    </div>
</header>
<div id="navbar">
	     <ul>
	         <li><a href="Home.jsp">Home</a></li>
	         <li><a id="selectednav" href="LoginPage.jsp">Payments</a></li>
	         <li><a href="ContactPage.jsp">Contact</a></li>
	         <li><a href="AboutPage.jsp">About</a></li>
	     </ul>
</div>
<div id="main">
	<div id="logincontainer">
	    <h1>Search customer</h1>
	    <form action="/FinancingMVCProject/MainServlet" method="post" id="loginform">
				<label for="customernumber" id="customernumberlabel">Customer
					Number</label>
				<div class="input-wrapper">
					<input type="text" id="customernumber" name="customerNumber">
					<label for="customernumber" id="errormessage"> <%
						 if (errorMessage != null) {
						 	out.print(errorMessage);
						 }
					 %>
					</label>
				</div>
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