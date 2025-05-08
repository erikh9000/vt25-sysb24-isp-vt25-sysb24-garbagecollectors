<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="org.ics.ejb.FinanceAgreement" %>
<%@ page import="org.ics.ejb.Payment" %>

<% FinanceAgreement financeAgreement = (FinanceAgreement) request.getAttribute("financeAgreement");
	ArrayList<Payment> payments = new ArrayList<Payment>();
	if (financeAgreement == null) {
		response.sendRedirect("LoginPage.jsp");
		pageContext.setAttribute("errorMessage", "No finance agreement found.");
        return;
	} else {
		payments.addAll(financeAgreement.getPayments());
	}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<script
src="https://ajax.googleapis.com/ajax/libs/jquery/1.11.2/jquery.min.js">
</script>
<script src="js/weather.js"></script>
<script src="js/header_sizing.js"></script>
<link rel="stylesheet" type="text/css" href="css/payments-style.css">
<title><%out.print(financeAgreement.getNumber());%> Details | RapidAutos</title>
</head>
<body>

<!-- Header and navigation bar -->
<header>
	<div id="logo">
	    <img src="images/logo_white.png" alt="RapidAutos Logo">
	</div>
	<div id="weather">
        <img id="weathericon" src="images/weather_icon.png" alt="Weather Icon">
        <p id="weatherdescription"><strong id="weathername"></strong></p>
        <p id="weatherlocation"></p>
    </div>
</header>
<div id="navbar">
	     <ul>
	         <li><a href="index.jsp">Home</a></li>
	         <li><a id="selectednav" href="LoginPage.jsp">Payments</a></li>
	         <li><a href="FinancingMVCProject/MainServlet?operation=addcustomer">Contact</a></li>
	         <li><a href="AboutPage.jsp">About</a></li>
	     </ul>
</div>
<div id="main">
	<div id="titlebar">
        <h1 id="agreementnumbertitle"><%out.print(financeAgreement.getNumber());%></h1>
    </div>
    <div id="contentsection">
    	<ul>
	    	<li id="detailslistitem">
	    		<div id="detailssection">
			        <h1>Details</h1>
					<hr class="divider">
					<div id="detailscontainer">
						<div class="detailpair">
							<p class="detailtitle">Total Amount</p>
							<p class="detaildescription">
								&#x24;<%=financeAgreement.getTotalPayAmount()%></p>
						</div>
						<div class="detailpair">
							<p class="detailtitle">Due Date</p>
							<p class="detaildescription"><%=financeAgreement.getLastPayDate().toString()%></p>
						</div>
						<div class="detailpair">
							<p class="detailtitle">Interest Rate</p>
							<p class="detaildescription"><%=financeAgreement.getInterestRate()%>
								%
							</p>
						</div>
						<div class="detailpair">
							<p class="detailtitle">Monthly Amount</p>
							<p class="detaildescription">
								&#x24;<%=financeAgreement.getInterestRate()%></p>
						</div>
					</div>
				</div>
		    </li>
		    <li id="paymentslistitem">
			    <div id ="paymentssection">
					<h1>Payments</h1>
					<hr class="divider">
			        <button id="addbutton" type="button" onclick=""><p>Add Payment</p><p>+</p></button>
					<% if (!payments.isEmpty()) { %>
					<div id="innersection">
				        <table>
				            <% 
				            	for (int i = 0; i < payments.size(); i++) {
				            		Payment payment = payments.get(i);
				            %>
				            <tr>
				            	<td>
				                <div class="paymentcontainer">
				                            <p class="paymentamounttitle">&#x24;<%= payment.getAmount() %></p>
				                            <p class="paymentdatedetail"><%= payment.getDate().toString() %></p>
				                        </div>                  
				                </td>
				            </tr>
				            <% } %>
				        </table>
			        </div>
			        <% } else { %>
			        <div id="innersection">
			        	<!-- Maybe add icon here later -->
			            <p id="nopaymentsparagraph">No payments found.</p>
			        </div>
			        <% } %>
			    </div>
		    </li>
    	</ul>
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