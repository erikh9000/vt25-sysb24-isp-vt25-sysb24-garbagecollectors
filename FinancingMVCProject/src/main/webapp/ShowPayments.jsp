<%@page import="java.math.BigDecimal"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="org.ics.ejb.FinanceAgreement"%>
<%@ page import="org.ics.ejb.Payment"%>

<%
FinanceAgreement financeAgreement = (FinanceAgreement) request.getAttribute("financeAgreement");
ArrayList<Payment> payments = (ArrayList<Payment>) request.getAttribute("payments");
if (financeAgreement == null) {
	response.sendRedirect("LoginPage.jsp");
	pageContext.setAttribute("errorMessage", "No finance agreement found.");
	return;
} else if (payments == null || payments.isEmpty()) {
	payments = new ArrayList<Payment>();
	payments.addAll(financeAgreement.getPayments());
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<script src="https://code.jquery.com/jquery-3.7.1.min.js">
	
</script>
<script src="js/weather.js"></script>
<script src="js/header_sizing.js"></script>
<script src="js/animations.js"></script>
<script src="js/payments_crud.js"></script>
<link rel="stylesheet" type="text/css" href="css/payments-style.css">
<title>
	<%
	out.print(financeAgreement.getNumber());
	%> Details | RapidAutos
</title>
<link rel="icon" type="image/png" href="images/favicon.png">
</head>
<body>

	<!-- Header and navigation bar -->
	<header>
		<div id="logo">
			<img src="images/logo_white.png" alt="RapidAutos Logo"> <a
				href="Home.jsp"></a>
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
			<li><a id="selectednav" href="LoginPage.jsp">Payments</a></li>
			<li><a href="ContactPage.jsp">Contact</a></li>
			<li><a href="AboutPage.jsp">About</a></li>
		</ul>
	</div>
	<div id="main">
		<div id="titlebar">
			<h1 id="agreementnumbertitle">
				<%
				out.print(financeAgreement.getNumber());
				%>
			</h1>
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
								<p class="detailtitle">Remaining Amount</p>
								<p class="detaildescription" id="remainingamount">
									&#x24;<%=request.getAttribute("remainingAmount")%></p>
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
								<p class="detaildescription" id="monthlyamount">
									&#x24;<%=financeAgreement.getMonthlyPayAmount()%></p>
							</div>
						</div>
					</div>
				</li>
				<li id="paymentslistitem">
					<div id="paymentssection">
						<h1>Payments</h1>
						<hr class="divider">
						<button id="addbutton" type="button">
							<p>Add Payment</p>
							<p id="collapsiblestatus">+</p>
						</button>
						<div id="addpaymentcontainer">
							<form action="MainServlet" method="post" id="addPaymentForm">
								<input name="operation" value="createpayment" type="hidden">
								<input name="financeAgreementNumber"
									value="<%out.print(financeAgreement.getNumber());%>"
									type="hidden"> <label for="amount">Amount ($)</label><br>
								<input name="paymentAmount" id="paymentamountinput" type="text"
									autocomplete="off"
									value="<%=financeAgreement.getMonthlyPayAmount()%>"
									data-monthly="<%=financeAgreement.getMonthlyPayAmount()%>"
									data-remaining="<%=request.getAttribute("remainingAmount")%>">
								<br>
								<p id="amounterror"></p>
								<label for="date">Date</label><br> <input
									name="paymentDate" id="paymentdateinput" type="date">
								<p id="dateerror"></p>
								<button id="submitbutton">Add</button>
							</form>
						</div>
						<%
						if (!payments.isEmpty()) {
						%>
						<div id="innersection">
							<table>
								<tbody>
									<%
									for (int i = 0; i < payments.size(); i++) {
										Payment payment = payments.get(i);
									%>
									<tr>
										<td>
											<div class="paymentcontainer">
												<p class="paymentamounttitle">
													&#x24;<%=payment.getAmount()%></p>
												<div class="paymentrow">
													<p class="paymentdatedetail"><%=payment.getDate().toString()%></p>
													<button class="editbutton" type="button">
														<img src="images/edit_icon.png" alt="Edit Button">
													</button>
													<form action="MainServlet" method="post" class="editform">
														<input name="operation" value="updatepayment"
															type="hidden"> <input name="originalPaymentDate"
															class="originalpaymentdate" type="hidden"
															value="<%=payment.getDate()%>"> <input
															name="financeAgreementNumber"
															value="<%out.print(financeAgreement.getNumber());%>"
															type="hidden"> <input name="date" type="date"
															class="editdate" value="<%=payment.getDate()%>">
														<p class="editdateerror"></p>
														<button type="button" class="editcancel">Cancel</button>
														<input type="submit" class="editsubmit" value="Save">
													</form>
												</div>
											</div>
										</td>
									</tr>
									<%
									}
									%>
								</tbody>
							</table>
						</div>
						<%
						} else {
						%>
						<div id="innersection">
							<!-- Maybe add icon here later -->
							<p id="nopaymentsparagraph">No payments found.</p>
						</div>
						<%
						}
						%>
						<p id="errormessage">
							<%
							String errorMessage = (String) request.getAttribute("errorMessage");
							if (errorMessage != null) {
								out.print(errorMessage);
							}
							%>
						</p>
					</div>
				</li>
			</ul>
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