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
<link rel="stylesheet" type="text/css" href="css/contact-style.css">
<title>Contact | RapidAutos</title>
<link rel="icon" type="image/png" href="images/favicon.png">
</head>
<body>
	<!-- Header and navigation bar -->
	<header>
		<div id="logo">
			<img src="images/logo_white.png" alt="RapidAutos Logo">
			<a href="Home.jsp"></a>
		</div>
		<div id="weather">
			<img id="weathericon" src="images/weather_icon.png"
				alt="Weather Icon">
			<p id="weatherdescription">
				<strong id="weathername"></strong>
			</p>
			<p id="weatherlocation"></p>
		</div>
	</header>
	<div id="navbar">
		<ul>
			<li><a href="Home.jsp">Home</a></li>
			<li><a href="LoginPage.jsp">Payments</a></li>
			<li><a id="selectednav" href="ContactPage.jsp">Contact</a></li>
			<li><a href="AboutPage.jsp">About</a></li>
		</ul>
	</div>
	<div id="main">
		<div id="section">
			<h1>Contact Us</h1>
			<div id="infocontainer">
				<div id="phoneemailsection" class="infosection">
					<h2>By Phone or E-Mail</h2>
					<div class="infotext">
						<p class="infosymbol">&#128222;</p><a class="infolink" href="tel:+46123456789">+46 123 456 789</a>
					</div>
					<div class="infotext">
						<p class="infosymbol">&#128231;</p><a class="infolink" href="mailto:contact@rapidautos.com">contact@rapidautos.com</a>
					</div>
				</div>
				<hr class="verticaldivider">
				<hr class="horizontaldivider">
				<div id="postsection" class="infosection">
					<h2>By Post</h2>
					<p>Lundavägen 44B</p>
					<p>212 19, Malmö</p>
					<p>Sweden</p>
				</div>
			</div>
		</div>
	</div>
	<footer>
		<div class="footercolumn">
			<br>
			<p>&copy; 2025 RapidAutos. All rights reserved.</p>
			<p>
				<i>Fast and reliable financing solutions for your automotive
					needs.</i>
			</p>

		</div>
		<div class="footercolumn">
			<p>Lundavägen 44B</p>
			<p>212 19, Malmö</p>
			<p>Sweden</p>
		</div>
	</footer>
</body>
</html>