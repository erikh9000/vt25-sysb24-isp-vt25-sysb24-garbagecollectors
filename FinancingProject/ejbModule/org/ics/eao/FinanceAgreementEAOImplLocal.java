package org.ics.eao;

import java.util.ArrayList;

import org.ics.ejb.Customer;
import org.ics.ejb.FinanceAgreement;

import jakarta.ejb.Local;

@Local
public interface FinanceAgreementEAOImplLocal {
	
	public FinanceAgreement createFinanceAgreement(FinanceAgreement financeAgreement);
	public FinanceAgreement findById(int id);
	public FinanceAgreement findByNumber(String number);
	public ArrayList<FinanceAgreement> findAllByCustomer(Customer customer);
	public FinanceAgreement updateFinanceAgreement(FinanceAgreement financeAgreement);
	public void deleteFinanceAgreement(int id);
	public void deleteFinanceAgreement(String number);
}
