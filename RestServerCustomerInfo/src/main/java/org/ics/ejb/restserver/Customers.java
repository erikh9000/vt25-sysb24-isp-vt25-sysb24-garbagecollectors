package org.ics.ejb.restserver;

import jakarta.ejb.EJB;
import jakarta.json.Json;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;
import jakarta.json.JsonReader;
import jakarta.json.JsonValue;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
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
		String pathInfo = request.getPathInfo();
		if (pathInfo == null || pathInfo.equals("/")) {
			BufferedReader reader = request.getReader();// Läs data Json
			Customer c = parseJsonCustomer(reader);// Skapa objekt av datan
			try {
				String custNo = facade.generateNextCustomerNumber();
				c.setNumber(custNo);
				c = facade.createCustomer(c);
			} catch (Exception e) {
	            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Kunde inte skapa kund: " + e.getMessage());
	            return;
			}
			sendAsJson(response, c);
		} else {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Felaktig URL.");
			return;
		}
	}

	/**
	 * @see HttpServlet#doPut(HttpServletRequest, HttpServletResponse)
	 */
	protected void doPut(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String pathInfo = request.getPathInfo();
		if (pathInfo == null || pathInfo.equals("/")) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return;
		}

		String[] splits = pathInfo.split("/");
		if (splits.length != 2) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return;
		}

		String custNo = splits[1];

		Customer existing = facade.getCustomerByNumber(custNo);
		if (existing == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND, "Kund finns inte.");
			return;
		}

		BufferedReader reader = request.getReader();
		Customer updated = parseJsonCustomer(reader);

		updated.setNumber(custNo);

		try {
			facade.updateCustomer(updated);
			response.setStatus(HttpServletResponse.SC_NO_CONTENT);
		} catch (Exception e) {
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Uppdatering misslyckades.");
		}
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

		BigDecimal totalDebt = facade.getTotalDebtForCustomer(custNo);
		if (totalDebt != null && totalDebt.compareTo(BigDecimal.ZERO) > 0) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Kunden har en utestående skuld.");
			return;
		}

		try {
			facade.deleteCustomerByNumber(custNo);
			response.setStatus(HttpServletResponse.SC_NO_CONTENT);
		} catch (Exception e) {
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
					"Kunde inte ta bort kund: " + e.getMessage());
		}
	}
	private void sendAsJson(HttpServletResponse response, Object object) throws IOException {
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");

		PrintWriter out = response.getWriter();

		if (object instanceof Customer customer) {
			BigDecimal totalDebt = facade.getTotalDebtForCustomer(customer.getNumber());
			out.print("{");
			out.print("\"custId\":" + customer.getId() + ",");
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
				out.print("\"custId\":" + c.getId() + ",");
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

	private Customer parseJsonCustomer(BufferedReader br) {
		JsonReader jsonReader = Json.createReader(br);
		JsonObject jsonRoot = jsonReader.readObject();
		System.out.println("JsonRoot: " + jsonRoot);

		Customer c = new Customer();
		
		if (jsonRoot.containsKey("custSalary") && !jsonRoot.isNull("custSalary")) {
			    c.setSalary(jsonRoot.getJsonNumber("custSalary").bigDecimalValue());
			} else {
			    c.setSalary(null); 
			}

		if (jsonRoot.containsKey("custId")) {
			c.setId(jsonRoot.getInt("custId"));
		}

		c.setAge(jsonRoot.getInt("custAge"));
		c.setName(jsonRoot.getString("custName"));
		c.setPhoneNumber(jsonRoot.getString("custPhoneNo"));


		return c;
	}

}