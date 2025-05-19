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
import java.util.HashSet;
import java.util.List;

import org.ics.ejb.Customer;
import org.ics.ejb.FinanceAgreement;
import org.ics.ejb.Payment;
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

		BigDecimal totalDebt = calculateTotalDebtForCustomer(customer);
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
		String phoneNumber = jsonRoot.getString("custPhoneNo");
		
		if (phoneNumber != null && !phoneNumber.isEmpty()) {
			c.setPhoneNumber(phoneNumber);
		} else {
			c.setPhoneNumber(null);
		}

		return c;
	}

	private void sendAsJson(HttpServletResponse response, Object object) throws IOException {
	    response.setContentType("application/json");
	    response.setCharacterEncoding("UTF-8");

	    PrintWriter out = response.getWriter();

	    if (object instanceof Customer customer) {
	        JsonObjectBuilder builder = Json.createObjectBuilder()
	            .add("custId", customer.getId())
	            .add("custNo", customer.getNumber() != null ? customer.getNumber() : "")
	            .add("custName", customer.getName() != null ? customer.getName() : "")
	            .add("custPhoneNo", customer.getPhoneNumber() != null ? customer.getPhoneNumber() : "")
	            .add("custAge", customer.getAge());

	        BigDecimal salary = customer.getSalary();
	        if (salary != null) {
	            builder.add("custSalary", salary);
	        } else {
	            builder.add("custSalary", JsonValue.NULL);
	        }

	        BigDecimal totalDebt = calculateTotalDebtForCustomer(customer);
	        if (totalDebt != null) {
	            builder.add("custTotalDebt", totalDebt);
	        } else {
	            builder.add("custTotalDebt", JsonValue.NULL);
	        }

	        out.print(builder.build().toString());
	        out.flush();

	    } else if (object instanceof List<?> list) {
	        JsonArrayBuilder arrayBuilder = Json.createArrayBuilder();

	        for (Object obj : list) {
	            if (obj instanceof Customer c) {
	                JsonObjectBuilder custBuilder = Json.createObjectBuilder()
	                    .add("custId", c.getId())
	                    .add("custNo", c.getNumber() != null ? c.getNumber() : "")
	                    .add("custName", c.getName() != null ? c.getName() : "")
	                    .add("custPhoneNo", c.getPhoneNumber() != null ? c.getPhoneNumber() : "")
	                    .add("custAge", c.getAge());

	                BigDecimal salary = c.getSalary();
	                if (salary != null) {
	                    custBuilder.add("custSalary", salary);
	                } else {
	                    custBuilder.add("custSalary", JsonValue.NULL);
	                }

	                BigDecimal totalDebt = calculateTotalDebtForCustomer(c);
	                if (totalDebt != null) {
	                    custBuilder.add("custTotalDebt", totalDebt);
	                } else {
	                    custBuilder.add("custTotalDebt", JsonValue.NULL);
	                }

	                arrayBuilder.add(custBuilder);
	            }
	        }

	        JsonObject result = Json.createObjectBuilder()
	            .add("customers", arrayBuilder)
	            .build();

	        out.print(result.toString());
	        out.flush();
	    }
	}
	
	private BigDecimal calculateTotalDebtForCustomer(Customer customer) {
		if (customer == null)
			return BigDecimal.ZERO;
		BigDecimal totalDebt = BigDecimal.ZERO;

		if (customer.getFinanceAgreements() != null) {
			for (FinanceAgreement fa : customer.getFinanceAgreements()) {
				BigDecimal outstandingAmount = fa.getTotalPayAmount();

				for (Payment p : fa.getPayments()) {
					if (p.getAmount() != null) {
						outstandingAmount = outstandingAmount.subtract(p.getAmount());
					}
				}

				totalDebt = totalDebt.add(outstandingAmount);
			}
		}
		return totalDebt;
	}	
}