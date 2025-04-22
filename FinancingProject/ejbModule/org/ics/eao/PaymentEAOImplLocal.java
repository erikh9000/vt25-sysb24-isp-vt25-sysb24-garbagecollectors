package org.ics.eao;

import java.time.LocalDate;
import java.util.ArrayList;

import org.ics.ejb.FinanceAgreement;
import org.ics.ejb.Payment;

import jakarta.ejb.Local;

@Local
public interface PaymentEAOImplLocal {
	 public Payment createPayment(Payment payment);
	 public Payment findById(int id);
	 public Payment findByAgreementAndDate(FinanceAgreement financeAgreement, LocalDate date);
	 public ArrayList<Payment> findAllByAgreement(FinanceAgreement financeAgreement);
	 public Payment updatePayment(Payment payment);
	 public void deletePayment(int id);
	 public void deletePayment(FinanceAgreement financeAgreement, LocalDate date);
}
