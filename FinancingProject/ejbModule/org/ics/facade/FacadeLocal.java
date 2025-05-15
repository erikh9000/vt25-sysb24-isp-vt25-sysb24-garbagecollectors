package org.ics.facade;

import java.math.BigDecimal;
import java.util.ArrayList;

import org.ics.ejb.Customer;
import org.ics.ejb.FinanceAgreement;
import org.ics.ejb.Payment;

import jakarta.ejb.Local;

@Local
public interface FacadeLocal {
	// Customer
	public Customer createCustomer(Customer customer);
	
	public ArrayList<Customer> getAllCustomers();

	public Customer getCustomerById(int customerId);
	
	public Customer getCustomerByNumber(String customerNumber);
	
	public Customer updateCustomer(Customer customer);
	
	public void deleteCustomerById(int customerId);
	
	public void deleteCustomerByNumber(String customerNumber);
	
	public String generateNextCustomerNumber();
	
	public int countAllCustomers();

	// Payment
	public void createPayment(Payment payment);

	public Payment getPaymentById(int paymentId);
	
	public Payment getPaymentByFinanceAgreementAndDate(FinanceAgreement financeAgreement, java.time.LocalDate date);
	
	public ArrayList<Payment> getPaymentsByFinanceAgreement(FinanceAgreement financeAgreement);

	public void updatePayment(Payment payment);

	public void deletePaymentById(int paymentId);
	
	public void deletePaymentByFinanceAgreementAndDate(FinanceAgreement financeAgreement, java.time.LocalDate date);

	// Finance Agreement
	public void createFinanceAgreement(FinanceAgreement financeAgreement);

	public FinanceAgreement getFinanceAgreementById(int id);
	
	public FinanceAgreement getFinanceAgreementByNumber(String number);
	
	public ArrayList<FinanceAgreement> getFinanceAgreementsByCustomer(Customer customer);

	public void updateFinanceAgreement(FinanceAgreement financeAgreement);

	public void deleteFinanceAgreementById(int id);
	
	public void deleteFinanceAgreementByNumber(String number);
	
	public BigDecimal getTotalDebtForCustomer(String custNo);
	
	public int countAllFinanceAgreements();
	
	public BigDecimal getTotalSumOfFinanceAgreements();
	
	public BigDecimal getTotalDebtForFinanceAgreement(FinanceAgreement financeAgreement);
	
	public BigDecimal calculateRemainingAmount(String financeAgreementNumber);
	
}
