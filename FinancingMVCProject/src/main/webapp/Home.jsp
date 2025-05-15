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
<script src="js/home_slideshow.js"></script>
<script src="js/home_statistics.js"></script>
<link rel="stylesheet" type="text/css" href="css/home-style.css">
<title>Home | RapidAutos</title>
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
			<li><a id="selectednav" href="Home.jsp">Home</a></li>
			<li><a href="LoginPage.jsp">Payments</a></li>
			<li><a href="ContactPage.jsp">Contact</a></li>
			<li><a href="AboutPage.jsp">About</a></li>
		</ul>
	</div>
	<div id="main">
		<div id="section">
			<div id="statistics">
                <p id="totalcustomers">- current customers &check;</p>
                <p id="totalagreements">- agreements signed &check;</p>
                <p id="totalamount">- in financing &check;</p>
            </div>
			<div id="slideshow">
				<div id="slideshowinterface">
					<div id="slideshowcontrols">
						<button id="prev" class="slideshowbutton">❮</button>
						<button id="next" class="slideshowbutton">❯</button>
					</div>
					<div class="slideshowtext" id="slideshowtext1">
						<h2>Welcome to RapidAutos</h2>
						<p>Your trusted partner for fast and automotive financing solutions.</p>
					</div>
					<div class="slideshowtext" id="slideshowtext2">
                        <h2>High-Quality Cars</h2>
                        <p>We offer a wide range of luxurious top-end cars to suit your needs.</p>
                    </div>
                    <div class="slideshowtext" id="slideshowtext3">
                        <h2>Efficient and Reliable</h2>
                        <p>Experience fast and reliable financing solutions for your automotive needs.</p>
                    </div>
				</div>
				<div id="slideshowimages">
					<img id="slideshowimage1" src="images/slideshow_1.png" alt="Car 1">
					<img id="slideshowimage2" src="images/slideshow_2.png" alt="Car 2">
					<img id="slideshowimage3" src="images/slideshow_3.png" alt="Car 3">
				</div>
			</div>
			<hr class="horizontaldivider">			
			<div id="sectiontext">
				<h2>So many possibilities</h2>
				<p>Check out our services on the website and see how we can help you
                    get the car of your dreams.</p>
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