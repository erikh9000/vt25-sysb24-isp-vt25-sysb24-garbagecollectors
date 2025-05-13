package org.ics.listeners;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.PreRemove;

import org.ics.ejb.Payment;

import jakarta.persistence.PostLoad;

public class PaymentListener {
	//Callback methods for PrePersist, PreUpdate, PreRemove, and PostLoad:
	@PrePersist
	public void prePersist(Payment payment) {
		System.out.println("--------------------LISTENER-----------------------");
		System.out.print("@Prepersist PaymentID: " + payment.getId());
		System.out.println(" from PaymentListener:");
		System.out.print("$" + payment.getAmount() + ", ");
		System.out.println(payment.getDate().toString());
		System.out.println("--------------------------------------------------");
	}
	
	@PreUpdate
	public void preUpdate(Payment payment) {
		System.out.println("--------------------LISTENER-----------------------");
		System.out.print("@PreUpdate PaymentID: " + payment.getId());
		System.out.println(" from PaymentListener:");
		System.out.print("$" + payment.getAmount() + ", ");
		System.out.println(payment.getDate().toString());
		System.out.println("--------------------------------------------------");
	}
	
	@PreRemove
	public void preRemove(Payment payment) {
		System.out.println("--------------------LISTENER-----------------------");
		System.out.print("@PreRemove PaymentID: " + payment.getId());
		System.out.println(" from PaymentListener:");
		System.out.print("$" + payment.getAmount() + ", ");
		System.out.println(payment.getDate().toString());
		System.out.println("--------------------------------------------------");
	}
	
	@PostLoad
	public void postLoad(Payment payment) {
		System.out.println("--------------------LISTENER-----------------------");
		System.out.print("@PostLoad PaymentID: " + payment.getId());
		System.out.println(" from PaymentListener:");
		System.out.print("$" + payment.getAmount() + ", ");
		System.out.println(payment.getDate().toString());
		System.out.println("--------------------------------------------------");
	}
}
