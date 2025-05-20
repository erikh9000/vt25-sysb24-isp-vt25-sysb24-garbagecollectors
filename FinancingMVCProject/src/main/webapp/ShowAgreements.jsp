<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="org.ics.ejb.Customer" %>
<%@ page import="org.ics.ejb.FinanceAgreement" %>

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
<link rel="stylesheet" type="text/css" href="css/agreements-style.css">
<title>Select Agreement | RapidAutos</title>
<link rel="icon" type="image/png" href="images/favicon.png">
</head>
<body>

<% Customer customer = (Customer) request.getAttribute("customer");
	ArrayList<FinanceAgreement> agreements = (ArrayList<FinanceAgreement>) request.getAttribute("financeAgreements");
   if (customer == null) {
        response.sendRedirect("LoginPage.jsp");
        return;
   } else if (agreements == null || agreements.isEmpty()) {
       agreements = new ArrayList<FinanceAgreement>();
	   agreements.addAll(customer.getFinanceAgreements());
   }
%>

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
	<div id ="section">
		<% if (!agreements.isEmpty()) { %>
	    <h1>Select a finance agreement</h1>
	    <div id="innersection">
	        <table>
	            <% 
	            	for (int i = 0; i < agreements.size(); i++) {
	            		FinanceAgreement agreement = agreements.get(i);
	            %>
	            <tr>
	            	<td>
	                <form action="MainServlet" method="post" class="agreementcontainer">
	                        <input name="operation" value="searchfinanceagreement" type="hidden">
	                        <input name="financeAgreementNumber" value="<%out.print(agreement.getNumber());%>" type="hidden">
	                        <div class="agreementdetails">
	                            <p class="agreementnumbertitle"><%= agreement.getNumber() %></p>
	                            <p class="agreementdetail">&#x24;<%= agreement.getTotalPayAmount() %></p>
	                            <p class="agreementdetail">Pay by: <%= agreement.getLastPayDate().toString() %></p>
	                        </div>
	                        <button type="submit" name="agreementNumber" value="<%= agreement.getNumber() %>" class="agreementbutton"></button>
	                </form>                   
	                </td>
	            </tr>
	            <% } %>
	        </table>
        </div>
        <% } else { %>
        <h1 id="noagreementstitle">No finance agreements found</h1>
        <div id="innersection">
            <p id="noagreementsparagraph">There are no finance agreements for customer. Please contact a sales representative if this is incorrect.</p>
        </div>
        <button id="backbutton" onclick="window.location.href='LoginPage.jsp'">Back</button>
        <% } %>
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