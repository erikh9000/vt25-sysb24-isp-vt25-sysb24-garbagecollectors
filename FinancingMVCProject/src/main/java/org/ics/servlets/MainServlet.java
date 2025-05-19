package org.ics.servlets;

import jakarta.ejb.EJB;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

import org.ics.ejb.Customer;
import org.ics.ejb.FinanceAgreement;
import org.ics.ejb.Payment;
import org.ics.facade.FacadeLocal;

/**
 * Servlet implementation class MainServlet
 */
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@EJB
	FacadeLocal facade;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public MainServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Customer customer;
		String financeAgreementNumber;
		ArrayList<FinanceAgreement> financeAgreements;
		FinanceAgreement financeAgreement;
		ArrayList<Payment> payments = new ArrayList<Payment>();
		Payment payment;
		BigDecimal paymentAmount;
		BigDecimal remainingAmount; 
		long remainingMonths;
		BigDecimal monthlyAmount;
		BigDecimal newMonthlyPayment;
		LocalDate paymentDate;
		LocalDate originalPaymentDate;
		String url = null;

		// Handle the request based on operation:
		String operation = request.getParameter("operation");
		switch (operation) {
		case "searchcustomer":
			System.out.println("MainServlet-searchcustomer");
			String customerNumber = request.getParameter("customerNumber");
			customer = facade.getCustomerByNumber(customerNumber);
			financeAgreements = facade.getFinanceAgreementsByCustomer(customer);

			if (customer != null) {
				request.setAttribute("customer", customer);
				request.setAttribute("financeAgreements", financeAgreements);
				url = "/ShowAgreements.jsp";
			} else {
				request.setAttribute("errorMessage", "&#x26A0 Customer not found!");
				url = "/LoginPage.jsp";
			}
			break;

		case "searchfinanceagreement":
			System.out.println("MainServlet-searchfinanceagreement");
			financeAgreementNumber = request.getParameter("financeAgreementNumber");
			financeAgreement = facade.getFinanceAgreementByNumber(financeAgreementNumber);

			if (financeAgreement != null) {
				payments = facade.getPaymentsByFinanceAgreement(financeAgreement);
				remainingAmount = calculateTotalDebtForFinanceAgreement(financeAgreement);
				request.setAttribute("financeAgreement", financeAgreement);
				request.setAttribute("payments", payments);
				request.setAttribute("remainingAmount", remainingAmount);
				url = "/ShowPayments.jsp";
			} else {
				request.setAttribute("errorMessage", "&#x26A0 Something went wrong!");
				url = "/LoginPage.jsp";
			}
			break;

		case "createpayment":
			System.out.println("MainServlet-createpayment");
			financeAgreementNumber = request.getParameter("financeAgreementNumber");
			financeAgreement = facade.getFinanceAgreementByNumber(financeAgreementNumber);

			// Parse payment amount safely
			try {
				paymentAmount = new BigDecimal(request.getParameter("paymentAmount"));
			} catch (NumberFormatException e) {
				request.setAttribute("errorMessage", "&#x26A0 Invalid payment amount.");
				setResourcePageAttributes(request, financeAgreementNumber);
				url = "/PaymentsResourcePage.jsp";
				break;
			}

			if (financeAgreement == null) {
				request.setAttribute("errorMessage", "&#x26A0 Something went wrong!");
				url = "/LoginPage.jsp";
				break;
			}

			try {
				paymentDate = LocalDate.parse(request.getParameter("paymentDate"));
			} catch (Exception e) {
				request.setAttribute("errorMessage", "&#x26A0 Invalid payment date.");
				setResourcePageAttributes(request, financeAgreementNumber);
				url = "/PaymentsResourcePage.jsp";
				break;
			}

			// Server-side validation: Compare against monthly and remaining
			monthlyAmount = financeAgreement.getMonthlyPayAmount();
			remainingAmount = calculateTotalDebtForFinanceAgreement(financeAgreement);

			if (paymentAmount.compareTo(monthlyAmount) < 0) {
				request.setAttribute("errorMessage", "&#x26A0 Payment must be at least $" + monthlyAmount);
				setResourcePageAttributes(request, financeAgreementNumber);
				url = "/PaymentsResourcePage.jsp";
				break;
			}
			if (paymentAmount.compareTo(remainingAmount) > 0) {
				request.setAttribute("errorMessage", "&#x26A0 Payment exceeds remaining balance of $" + remainingAmount);
				setResourcePageAttributes(request, financeAgreementNumber);
				url = "/PaymentsResourcePage.jsp";
				break;
			}

			// Create and attach the new payment
			Payment newPayment = new Payment();
			newPayment.setFinanceAgreement(financeAgreement);
			newPayment.setAmount(paymentAmount);
			newPayment.setDate(paymentDate);
			financeAgreement.getPayments().add(newPayment);

			// Calculate a new monthly payment amount based on remaining calendar months,
			//just as done in the MAUI program:
			remainingMonths = ChronoUnit.MONTHS.between(LocalDate.of(LocalDate.now().getYear(), LocalDate.now().getMonth(), 1),
					LocalDate.of(financeAgreement.getLastPayDate().getYear(), financeAgreement.getLastPayDate().getMonth(), 2));
			if (remainingMonths <= 0) remainingMonths = 1; // Avoid division by zero
			remainingAmount = calculateTotalDebtForFinanceAgreement(financeAgreement);
			newMonthlyPayment = remainingAmount.divide(new BigDecimal(remainingMonths), 2, RoundingMode.HALF_UP);
			financeAgreement.setMonthlyPayAmount(newMonthlyPayment);
			
			//Merge the new payment into the database:
			facade.updateFinanceAgreement(financeAgreement);

			// Reload updated data
			setResourcePageAttributes(request, financeAgreementNumber);
			url = "/PaymentsResourcePage.jsp";
			break;

		case "updatepayment":
			System.out.println("MainServlet-updatepayment");
			financeAgreementNumber = request.getParameter("financeAgreementNumber");

			//Parse the new payment date safely:
			try {
				originalPaymentDate = LocalDate.parse(request.getParameter("originalPaymentDate"));
				paymentDate = LocalDate.parse(request.getParameter("date"));
			} catch (Exception e) {
				paymentDate = null;
				break;
			}

			//Find the payment to update:
			payment = facade.getPaymentByFinanceAgreementAndDate(facade.getFinanceAgreementByNumber(financeAgreementNumber),
						originalPaymentDate);

			//If the payment is found, update it:
			if (payment != null) {
				payment.setDate(paymentDate);
				facade.updatePayment(payment);
			} else {
				//If the payment is not found, show an error message depending on the
				//reason: either the finance agreement has been deleted or the payment
				//date or payment it self is invalid:
				if (facade.getFinanceAgreementByNumber(financeAgreementNumber) == null) {
					request.setAttribute("errorMessage", "&#x26A0 Something went wrong!");
					url = "/LoginPage.jsp";
					break;
				} else {
					request.setAttribute("errorMessage", "&#x26A0 Payment could not be updated!");
				}
			}

			// Reload the finance agreement to show updated payments:
			setResourcePageAttributes(request, financeAgreementNumber);
			url = "/PaymentsResourcePage.jsp";
			break;

		default:
			url = "/LoginPage.jsp";
		}

		// Forward to the appropriate JSP page:
		if (url != null) {
			RequestDispatcher dispatcher = getServletContext().getRequestDispatcher(url);
			dispatcher.forward(request, response);
		}
	}
	
	private void setResourcePageAttributes(HttpServletRequest request, String financeAgreementNumber) {
		FinanceAgreement financeAgreement = facade.getFinanceAgreementByNumber(financeAgreementNumber);
		ArrayList<Payment> payments = facade.getPaymentsByFinanceAgreement(financeAgreement);
		BigDecimal remainingAmount = calculateTotalDebtForFinanceAgreement(financeAgreement);
		request.setAttribute("financeAgreement", financeAgreement);
		request.setAttribute("payments", payments);
		request.setAttribute("remainingAmount", remainingAmount);
	}
	
	private BigDecimal calculateTotalDebtForFinanceAgreement(FinanceAgreement financeAgreement) {
		BigDecimal totalDebt = financeAgreement.getTotalPayAmount();

		for (Payment payment : financeAgreement.getPayments()) {
			if (payment.getAmount() != null) {
				totalDebt = totalDebt.subtract(payment.getAmount());
			}
		}
		
		return totalDebt;
	}
}
