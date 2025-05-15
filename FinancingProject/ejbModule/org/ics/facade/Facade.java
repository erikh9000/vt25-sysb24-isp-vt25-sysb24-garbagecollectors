package org.ics.facade;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

import org.ics.eao.CustomerEAOLocal;
import org.ics.eao.FinanceAgreementEAOLocal;
import org.ics.eao.PaymentEAOLocal;
import org.ics.ejb.Customer;
import org.ics.ejb.FinanceAgreement;
import org.ics.ejb.Payment;
import org.ics.interceptors.ClassInterceptor;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.interceptor.Interceptors;

/**
 * Session Bean implementation class Facade
 */
@Stateless
@Interceptors(ClassInterceptor.class)
public class Facade implements FacadeLocal {
	@EJB
	CustomerEAOLocal customerEAO;
	@EJB
	FinanceAgreementEAOLocal financeAgreementEAO;
	@EJB
	PaymentEAOLocal paymentEAO;

	/**
	 * Default constructor.
	 */
	public Facade() {
		// TODO Auto-generated constructor stub
	}

	public Customer getCustomerById(int customerId) {
		return customerEAO.findById(customerId);
	}
	
	public ArrayList<Customer> getAllCustomers() {
		return customerEAO.findAll();
	}
	
	public Customer getCustomerByNumber(String customerNumber) {
		return customerEAO.findByNumber(customerNumber);
	}

	public Payment getPaymentById(int paymentId) {
		return paymentEAO.findById(paymentId);
	}
	
	public Payment getPaymentByFinanceAgreementAndDate(FinanceAgreement financeAgreement, LocalDate date) {
		return paymentEAO.findByAgreementAndDate(financeAgreement, date);
	}
	
	public ArrayList<Payment> getPaymentsByFinanceAgreement(FinanceAgreement financeAgreement) {
		return paymentEAO.findAllByAgreement(financeAgreement);
	}

	public FinanceAgreement getFinanceAgreementById(int financeAgreementId) {
		return financeAgreementEAO.findById(financeAgreementId);
	}
	
	public FinanceAgreement getFinanceAgreementByNumber(String financeAgreementNumber) {
		return financeAgreementEAO.findByNumber(financeAgreementNumber);
	}
	
	public ArrayList<FinanceAgreement> getFinanceAgreementsByCustomer(Customer customer) {
		return financeAgreementEAO.findAllByCustomer(customer);
	}

	public Customer createCustomer(Customer customer) {
		customerEAO.createCustomer(customer);
		return customer;
	}

	public void createPayment(Payment payment) {
		paymentEAO.createPayment(payment);
	}

	public void createFinanceAgreement(FinanceAgreement financeAgreement) {
		financeAgreementEAO.createFinanceAgreement(financeAgreement);
	}

	public Customer updateCustomer(Customer customer) {
		customerEAO.updateCustomer(customer);
		return customer;
	}

	public void updatePayment(Payment payment) {
		paymentEAO.updatePayment(payment);
	}

	public void updateFinanceAgreement(FinanceAgreement financeAgreement) {
		financeAgreementEAO.updateFinanceAgreement(financeAgreement);
	}

	public void deleteCustomerById(int customerId) {
		customerEAO.deleteCustomer(customerId);
	}
	
	public void deleteCustomerByNumber(String customerNumber) {
		customerEAO.deleteCustomer(customerNumber);
	}

	public void deletePaymentById(int paymentId) {
		paymentEAO.deletePayment(paymentId);
	}
	
	public void deletePaymentByFinanceAgreementAndDate(FinanceAgreement financeAgreement, LocalDate date) {
		paymentEAO.deletePayment(financeAgreement, date);
	}

	public void deleteFinanceAgreementById(int financeAgreementId) {
		financeAgreementEAO.deleteFinanceAgreement(financeAgreementId);
	}
	
	public void deleteFinanceAgreementByNumber(String financeAgreementNumber) {
		financeAgreementEAO.deleteFinanceAgreement(financeAgreementNumber);
	}
	
	public BigDecimal getTotalDebtForCustomer(String custNo) {
	    Customer customer = customerEAO.findByNumber(custNo);
	    if (customer == null) return BigDecimal.ZERO;

	    BigDecimal total = BigDecimal.ZERO;
	    for (FinanceAgreement fa : customer.getFinanceAgreements()) {
	        total = total.add(fa.getTotalPayAmount()); 
	    }
	    return total;
	}

	public String generateNextCustomerNumber() {
	    return customerEAO.getNextAvailableCustomerNumber();
	}
	
	public int countAllCustomers() {
		return customerEAO.countAll();
	}
	
	public int countAllFinanceAgreements() {
		return financeAgreementEAO.countAll();
	}
	
	public BigDecimal getTotalSumOfFinanceAgreements() {
		return financeAgreementEAO.getTotalSum();
	}
	
	public BigDecimal getTotalDebtForFinanceAgreement(FinanceAgreement financeAgreement) {
		return financeAgreementEAO.getTotalDebt(financeAgreement);
	}
	
	
	public BigDecimal calculateRemainingAmount(String financeAgreementNumber) {
	    return financeAgreementEAO.calculateRemainingAmount(financeAgreementNumber);
	}

}
