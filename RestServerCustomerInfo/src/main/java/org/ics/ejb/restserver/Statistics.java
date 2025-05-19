package org.ics.ejb.restserver;

import jakarta.ejb.EJB;
import jakarta.json.Json;
import jakarta.json.JsonObjectBuilder;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;

import org.ics.facade.FacadeLocal;

/**
 * Servlet implementation class Statistics
 */
@WebServlet("/Statistics/*")
public class Statistics extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	@EJB
	FacadeLocal facade;

    public Statistics() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//Retrieve the statistics data for the start page:
		int customerCount = facade.countAllCustomers();
		int financeAgreementCount = facade.countAllFinanceAgreements();
		BigDecimal totalFinancingAmount = facade.getTotalSumOfFinanceAgreements();
		
		//Send JSON response:
		sendAsJson(response, customerCount, financeAgreementCount, totalFinancingAmount);
	}
	
	private void sendAsJson(HttpServletResponse response, int customerCount, int financeAgreementCount,
			BigDecimal totalFinancingAmount) throws IOException {
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");

		PrintWriter out = response.getWriter();

		JsonObjectBuilder builder = Json.createObjectBuilder()
				.add("customerCount", customerCount)
				.add("financeAgreementCount", financeAgreementCount)
				.add("totalFinancingAmount", totalFinancingAmount);
		
		out.print(builder.build().toString());
		out.flush();
	}
}
