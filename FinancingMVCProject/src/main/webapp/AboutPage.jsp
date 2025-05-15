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
<link rel="stylesheet" type="text/css" href="css/about-style.css">
<title>About | RapidAutos</title>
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
        <img id="weathericon" src="images/weather_icon.png" alt="Weather Icon">
        <p id="weatherdescription"><strong id="weathername"></strong></p>
        <p id="weatherlocation"></p>
    </div>
</header>
<div id="navbar">
	     <ul>
	         <li><a href="Home.jsp">Home</a></li>
	         <li><a href="LoginPage.jsp">Payments</a></li>
	         <li><a href="ContactPage.jsp">Contact</a></li>
	         <li><a id="selectednav" href="AboutPage.jsp">About</a></li>
	     </ul>
</div>
<div id="main">
	<div id ="section">
	    <h1>About us</h1>
	    <p>Welcome to RapidAutos, your trusted partner for hassle-free car financing in Malmö, Sweden. 
	    Whether you're buying your first car or upgrading to something new, we are here to make the process fast, simple, and transparent.<br><br>
	    At RapidAutos, we understand that securing the right financing is crucial to making the car buying experience seamless and stress-free.
	    Our team of experts works closely with you to tailor financing solutions that fit your budget and lifestyle, 
	    with flexible payment plans and competitive rates.<br><br>
	    Based in Malmö, we pride ourselves on our local expertise and commitment to serving the community. 
	    Whether you're interested in a new or used vehicle, our extensive network of dealerships ensures that you have access to 
	    a wide range of high-quality cars.<br><br>
	    With RapidAutos, you can drive away with confidence, knowing that we’ve got you covered every step of the way. 
	    Let us help you get behind the wheel of your dream car — quickly and affordably.</p>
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