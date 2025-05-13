package org.ics.listeners;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.PreRemove;
import jakarta.persistence.PostLoad;

import org.ics.ejb.FinanceAgreement;

public class FinanceAgreementListener {
	//Callback methods for PrePersist, PreUpdate, PreRemove, and PostLoad:
	@PrePersist
	public void prePersist(FinanceAgreement financeAgreement) {
		System.out.println("--------------------LISTENER-----------------------");
		System.out.print("@Prepersist FinanceAgreementID: " + financeAgreement.getId());
		System.out.println(" from FinanceAgreementListener:");
		System.out.print(financeAgreement.getNumber() + ", ");
		System.out.print(financeAgreement.getInterestRate() + "%, ");
		System.out.print(financeAgreement.getLastPayDate().toString() + ", ");
		System.out.print("$" + financeAgreement.getMonthlyPayAmount() + "/month, ");
		System.out.println("$" + financeAgreement.getTotalPayAmount() + " total");
		System.out.println("--------------------------------------------------");
	}
	
	@PreUpdate
	public void preUpdate(FinanceAgreement financeAgreement) {
		System.out.println("--------------------LISTENER-----------------------");
		System.out.print("@PreUpdate FinanceAgreementID: " + financeAgreement.getId());
		System.out.println(" from FinanceAgreementListener:");
		System.out.print(financeAgreement.getNumber() + ", ");
		System.out.print(financeAgreement.getInterestRate() + "%, ");
		System.out.print(financeAgreement.getLastPayDate().toString() + ", ");
		System.out.print("$" + financeAgreement.getMonthlyPayAmount() + "/month, ");
		System.out.println("$" + financeAgreement.getTotalPayAmount() + " total");
		System.out.println("--------------------------------------------------");
	}
	
	@PreRemove
	public void preRemove(FinanceAgreement financeAgreement) {
		System.out.println("--------------------LISTENER-----------------------");
		System.out.print("@PreRemove FinanceAgreementID: " + financeAgreement.getId());
		System.out.println(" from FinanceAgreementListener:");
		System.out.print(financeAgreement.getNumber() + ", ");
		System.out.print(financeAgreement.getInterestRate() + "%, ");
		System.out.print(financeAgreement.getLastPayDate().toString() + ", ");
		System.out.print("$" + financeAgreement.getMonthlyPayAmount() + "/month, ");
		System.out.println("$" + financeAgreement.getTotalPayAmount() + " total");
		System.out.println("--------------------------------------------------");
	}
	
	@PostLoad
	public void postLoad(FinanceAgreement financeAgreement) {
		System.out.println("--------------------LISTENER-----------------------");
		System.out.print("@PostLoad FinanceAgreementID: " + financeAgreement.getId());
		System.out.println(" from FinanceAgreementListener:");
		System.out.print(financeAgreement.getNumber() + ", ");
		System.out.print(financeAgreement.getInterestRate() + "%, ");
		System.out.print(financeAgreement.getLastPayDate().toString() + ", ");
		System.out.print("$" + financeAgreement.getMonthlyPayAmount() + "/month, ");
		System.out.println("$" + financeAgreement.getTotalPayAmount() + " total");
		System.out.println("--------------------------------------------------");
	}	
}
