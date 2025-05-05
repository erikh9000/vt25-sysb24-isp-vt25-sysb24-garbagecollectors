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
import java.time.LocalDate;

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
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Customer customer;
		FinanceAgreement financeAgreement;
		Payment payment;
		LocalDate paymentDate;
		String url = null;
		
		//Handle the request based on operation:
		String operation = request.getParameter("operation");
		switch (operation) {
			case "searchcustomer":
				System.out.println("MainServlet-searchcustomer");
				String customerNumber = request.getParameter("customerNumber");
				customer = facade.getCustomerByNumber(customerNumber);
				
				if (customer != null) {
					request.setAttribute("customer", customer);
					url = "/ShowAgreements.jsp";
				} else {
					request.setAttribute("errorMessage", "&#x26A0 Customer not found!");
					url = "/LoginPage.jsp";
				}
				break;
			case "searchfinanceagreement":
				System.out.println("MainServlet-searchfinanceagreement");
				String financeAgreementNumber = request.getParameter("financeAgreementNumber");
				financeAgreement = facade.getFinanceAgreementByNumber(financeAgreementNumber);
				
				if (financeAgreement != null) {
					request.setAttribute("financeAgreement", financeAgreement);
					url = "/ShowPayments.jsp";
				} else {
					request.setAttribute("errorMessage", "Finance Agreement not found");
					url = "/ErrorPage.jsp";
				}
				break;
			case "searchpayment":
				System.out.println("MainServlet-searchpayment");
				financeAgreement = (FinanceAgreement) request.getAttribute("financeAgreement");
				
				try {
					paymentDate = LocalDate.parse(request.getParameter("paymentDate"));
				} catch (Exception e) {
					request.setAttribute("errorMessage", "Invalid date format");
					url = "/ErrorPage.jsp";
					break;
				}		
				
				payment = facade.getPaymentByFinanceAgreementAndDate(financeAgreement, null);
				
				if (payment != null) {
					request.setAttribute("payment", payment);
					url = "/ViewPayment.jsp";
				} else {
					request.setAttribute("errorMessage", "Payment not found");
					url = "/ErrorPage.jsp";
				}
				break;
			case "createpayment":
				System.out.println("MainServlet-createpayment");
				financeAgreement = (FinanceAgreement) request.getAttribute("financeAgreement");
				BigDecimal paymentAmount = new BigDecimal(request.getParameter("paymentAmount"));
				LocalDate newPaymentDate;
				
				try {
					newPaymentDate = LocalDate.parse(request.getParameter("paymentDate"));
				} catch (Exception e) {
					request.setAttribute("errorMessage", "Invalid date format");
					url = "/ErrorPage.jsp";
					break;
				}
				
				Payment newPayment = new Payment();
				newPayment.setFinanceAgreement(financeAgreement);
				newPayment.setDate(newPaymentDate);
				newPayment.setAmount(paymentAmount);
				
				facade.createPayment(newPayment);
				
				request.setAttribute("payment", newPayment);
				url = "/ViewPayment.jsp";
				break;
			case "deletepayment":
				System.out.println("MainServlet-deletepayment");
				payment = (Payment) request.getAttribute("payment");
				
				if (payment != null) {
					financeAgreement = payment.getFinanceAgreement();
					paymentDate = payment.getDate();
					facade.deletePaymentByFinanceAgreementAndDate(financeAgreement, paymentDate);
					request.setAttribute("financeAgreement", financeAgreement);
					url = "/ShowPayments.jsp";
				} else {
					request.setAttribute("errorMessage", "Payment not found");
					url = "/ErrorPage.jsp";
				}
				break;
			case "updatepayment":
				System.out.println("MainServlet-updatepayment");
				payment = (Payment) request.getAttribute("payment");
				
				if (payment != null) {
					BigDecimal updatedAmount = new BigDecimal(request.getParameter("updatedAmount"));
					
					try {
						paymentDate = LocalDate.parse(request.getParameter("updatedDate"));
					} catch (Exception e) {
						request.setAttribute("errorMessage", "Invalid date format");
						url = "/ErrorPage.jsp";
						break;
					}
					
					payment.setAmount(updatedAmount);
					payment.setDate(paymentDate);
					
					facade.updatePayment(payment);
					
					request.setAttribute("payment", payment);
					url = "/ViewPayment.jsp";
				} else {
					request.setAttribute("errorMessage", "Payment not found");
					url = "/ErrorPage.jsp";
				}
				break;
			default:
				url = "/ErrorPage.jsp";
		}
		
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher(url);
		dispatcher.forward(request, response);
	}

}
