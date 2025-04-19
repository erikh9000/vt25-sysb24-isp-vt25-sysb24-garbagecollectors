package org.ics.facade;

import org.ics.eao.CustomerEAOLocal;
import org.ics.eao.FinanceAgreementEAOImplLocal;
import org.ics.eao.PaymentEAOImplLocal;
import org.ics.ejb.Customer;
import org.ics.ejb.FinanceAgreement;
import org.ics.ejb.Payment;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;

/**
 * Session Bean implementation class Facade
 */
@Stateless
public class Facade implements FacadeLocal {
	@EJB
	CustomerEAOLocal customerEAO;
	@EJB
	FinanceAgreementEAOImplLocal financeAgreementEAO;
	@EJB
	PaymentEAOImplLocal paymentEAO;

	/**
	 * Default constructor.
	 */
	public Facade() {
		// TODO Auto-generated constructor stub
	}

	public Customer getCustomerById(String customerNumber) {
		return customerEAO.findByNumber(customerNumber);
	}

	public Payment getPaymentById(Long paymentId) {
		return paymentEAO.findPaymentById(paymentId);
	}

	public FinanceAgreement getFinanceAgreementById(int id) {
		return financeAgreementEAO.findFinanceAgreementById(id);
	}

	public void createCustomer(Customer customer) {
		customerEAO.createCustomer(customer);
	}

	public void createPayment(Payment payment) {
		paymentEAO.createPayment(payment);
	}

	public void createFinanceAgreement(FinanceAgreement financeAgreement) {
		financeAgreementEAO.createFinanceAgreement(financeAgreement);
	}

	public void updateCustomer(Customer customer) {
		customerEAO.updateCustomer(customer);
	}

	public void updatePayment(Payment payment) {
		paymentEAO.updatePayment(payment);
	}

	public void updateFinanceAgreement(FinanceAgreement financeAgreement) {
		financeAgreementEAO.updateFinanceAgreement(financeAgreement);
	}

	public void deleteCustomer(String customerNumber) {
		customerEAO.deleteCustomer(customerNumber);
	}

	public void deletePayment(Long paymentId) {
		paymentEAO.deletePayment(paymentId);
	}

	public void deleteFinanceAgreement(int id) {
		financeAgreementEAO.deleteFinanceAgreement(id);
	}


}
