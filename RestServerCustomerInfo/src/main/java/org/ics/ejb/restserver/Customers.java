package org.ics.ejb.restserver;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.List;

import org.ics.ejb.Customer;
import org.ics.facade.FacadeLocal;

/**
 * Servlet implementation class Customers
 */
@WebServlet("/Customers/*")
public class Customers extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@EJB
	FacadeLocal facade;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public Customers() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String pathInfo = request.getPathInfo();

		if (pathInfo == null || pathInfo.equals("/")) {
			// Hämta alla kunder
			List<Customer> customers = facade.getAllCustomers();
			sendAsJson(response, customers);
		} else {
			String[] splits = pathInfo.split("/");
			if (splits.length != 2) {
				response.sendError(HttpServletResponse.SC_BAD_REQUEST);
				return;
			}

			String custNo = splits[1];
			Customer customer = facade.getCustomerByNumber(custNo);

			if (customer == null) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND);
				return;
			}

			sendAsJson(response, customer);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

	}

	/**
	 * @see HttpServlet#doPut(HttpServletRequest, HttpServletResponse)
	 */
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    
	}


	/**
	 * @see HttpServlet#doDelete(HttpServletRequest, HttpServletResponse)
	 */
	@Override
	protected void doDelete(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String pathInfo = request.getPathInfo();
	    if (pathInfo == null || pathInfo.equals("/")) {
	        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Kundnummer saknas i URL.");
	        return;
	    }

	    String[] splits = pathInfo.split("/");
	    if (splits.length != 2) {
	        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Felaktigt format i URL.");
	        return;
	    }

	    String custNo = splits[1];
	    Customer customer = facade.getCustomerByNumber(custNo);

	    if (customer == null) {
	        response.sendError(HttpServletResponse.SC_NOT_FOUND, "Kunden kunde inte hittas.");
	        return;
	    }

	    try {
	        facade.deleteCustomerByNumber(custNo);
	        response.setStatus(HttpServletResponse.SC_NO_CONTENT); // 204 No Content
	    } catch (Exception e) {
	        response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Kunde inte ta bort kund: " + e.getMessage());
	    }
	}

	private void sendAsJson(HttpServletResponse response, Object object) throws IOException {
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");

		PrintWriter out = response.getWriter();

		if (object instanceof Customer customer) {
			BigDecimal totalDebt = facade.getTotalDebtForCustomer(customer.getNumber());
			out.print("{");
			out.print("\"custNo\":\"" + customer.getNumber() + "\",");
			out.print("\"custName\":\"" + customer.getName() + "\",");
			out.print("\"custPhoneNo\":\"" + customer.getPhoneNumber() + "\",");
			out.print("\"custSalary\":" + customer.getSalary() + ",");
			out.print("\"custAge\":" + customer.getAge() + ",");
			out.print("\"custTotalDebt\":" + totalDebt);

			out.print("}");
		} else if (object instanceof List<?> list) {
			out.print("{\"customers\":[");
			for (int i = 0; i < list.size(); i++) {
				Customer c = (Customer) list.get(i);
				BigDecimal totalDebt = facade.getTotalDebtForCustomer(c.getNumber());

				out.print("{");
				out.print("\"custNo\":\"" + c.getNumber() + "\",");
				out.print("\"custName\":\"" + c.getName() + "\",");
				out.print("\"custPhoneNo\":\"" + c.getPhoneNumber() + "\",");
				out.print("\"custSalary\":" + c.getSalary() + ",");
				out.print("\"custAge\":" + c.getAge() + ",");
				out.print("\"custTotalDebt\":" + totalDebt);
				out.print("}");

				if (i < list.size() - 1) {
					out.print(",");
				}
			}
			out.print("]}");

		}
	}
	
	
}
