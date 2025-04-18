package org.ics.eao;

import java.util.List;

import org.ics.ejb.Payment;

import jakarta.ejb.Local;

@Local
public interface PaymentEAOImplLocal {
	 public void createPayment(Payment payment);
	 public Payment findPaymentById(Long paymentId);
	 public void updatePayment(Payment payment);
	 public void deletePayment(Long paymentId);
	 public List<Payment> findAllPayments(String custNo);

}
