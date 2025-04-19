package org.ics.facade;

import org.ics.ejb.Customer;
import org.ics.ejb.FinanceAgreement;
import org.ics.ejb.Payment;

import jakarta.ejb.Local;

@Local
public interface FacadeLocal {
	// Customer
	public void createCustomer(Customer customer);

	public Customer getCustomerById(String customerNumber);

	public void updateCustomer(Customer customer);

	public void deleteCustomer(String customerNumber);

	// Payment
	public void createPayment(Payment payment);

	public Payment getPaymentById(Long paymentId);

	public void updatePayment(Payment payment);

	public void deletePayment(Long paymentId);

	// Finance Agreement
	public void createFinanceAgreement(FinanceAgreement financeAgreement);

	public FinanceAgreement getFinanceAgreementById(int id);

	public void updateFinanceAgreement(FinanceAgreement financeAgreement);

	public void deleteFinanceAgreement(int id);

}
