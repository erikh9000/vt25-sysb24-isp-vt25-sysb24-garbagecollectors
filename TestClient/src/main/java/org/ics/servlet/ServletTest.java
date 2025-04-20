package org.ics.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.Set;

import jakarta.ejb.EJB;
import org.ics.facade.FacadeLocal;
import org.ics.ejb.Customer;
import org.ics.ejb.Payment;
import org.ics.ejb.FinanceAgreement;





/** 
 * Servlet implementation class ServletTest
 */
@WebServlet("/ServletTest")
public class ServletTest extends HttpServlet {
	@EJB 
	private FacadeLocal facade;

    /**
     * Default constructor. 
     */
    public ServletTest() {
        super();
    }

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		out.println("<!DOCTYPE html><html><head>");
		out.println("<title>Lab4</title>");
		out.println("<meta charset=\"ISO-8859-1\">");
		out.println("</head><body>");
		out.println("<h3>Testing FinancingProject</h3>"+"<br>");
		
		// Create a new customer
//		Customer customer = new Customer();
//		customer.setName("John Doe");
//		customer.setNumber("12345");
//		customer.setAge(30);
//		customer.setPhoneNumber("555-1234");
//		customer.setSalary(new BigDecimal("500000"));
		
		Customer customer = facade.getCustomerById(72);
		
		out.println("Customer created: " + customer.getName() + "<br>");
		out.println("Customer ID: " + customer.getId() + "<br>");
		out.println("Customer salary: " + customer.getSalary() + "<br>");
		
		//update the customer salary
		customer.setSalary(new BigDecimal("600000"));
		facade.updateCustomer(customer);
		out.println("Customer salary updated: " + customer.getSalary() + "<br>");
		
		
		
		
		out.println("</body></html>");
	}

}
