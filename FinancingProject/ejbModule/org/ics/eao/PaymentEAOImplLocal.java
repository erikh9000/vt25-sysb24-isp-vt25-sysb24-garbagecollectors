package org.ics.eao;

import org.ics.ejb.Payment;

import jakarta.ejb.Local;

@Local
public interface PaymentEAOImplLocal {
	 public void createPayment(Payment payment);
	 public Payment findPaymentById(int paymentId);
	 public void updatePayment(Payment payment);
	 public void deletePayment(int paymentId);

}
