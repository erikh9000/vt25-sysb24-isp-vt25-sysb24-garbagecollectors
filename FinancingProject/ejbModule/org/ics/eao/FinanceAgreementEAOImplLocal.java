package org.ics.eao;

import org.ics.ejb.FinanceAgreement;

import jakarta.ejb.Local;

@Local
public interface FinanceAgreementEAOImplLocal {
	
	public FinanceAgreement createFinanceAgreement(FinanceAgreement financeAgreement);
	public FinanceAgreement findFinanceAgreementById(int id);
	public void updateFinanceAgreement(FinanceAgreement financeAgreement);
	public void deleteFinanceAgreement(int id);

}
