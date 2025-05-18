<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="org.ics.ejb.FinanceAgreement"%>
<%@ page import="org.ics.ejb.Payment"%>

<%
FinanceAgreement financeAgreement = (FinanceAgreement) request.getAttribute("financeAgreement");
ArrayList<Payment> payments = (ArrayList<Payment>) request.getAttribute("payments");
if (payments == null || payments.isEmpty()) {
	payments = new ArrayList<Payment>();
	payments.addAll(financeAgreement.getPayments());
}
%>

<!DOCTYPE html>
<html>
<head>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"
	integrity="sha384-1H217gwSVyLSIfaLxHbE7dRb3v4mYCKbpQvzx0cegeju1MVsGrX5xXxAvs/HgeFs"
	crossorigin="anonymous">
	
</script>
<meta charset="UTF-8">
</head>
<body>
	<div id="main">
		<p class="detaildescription" id="remainingamount">
			&#x24;<%=request.getAttribute("remainingAmount")%></p>
		<p class="detaildescription" id="monthlyamount">
			&#x24;<%=financeAgreement.getMonthlyPayAmount()%></p>
		<label for="amount">Amount ($)</label><br> <input
			name="paymentAmount" id="paymentamountinput" type="text"
			autocomplete="off"
			value="<%=financeAgreement.getMonthlyPayAmount()%>">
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
										<input name="operation" value="updatepayment" type="hidden">
										<input name="originalPaymentDate" class="originalpaymentdate"
											type="hidden" value="<%=payment.getDate()%>"> <input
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
</body>
</html>