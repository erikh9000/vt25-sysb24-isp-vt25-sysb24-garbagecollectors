package org.ics.listeners;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.PreRemove;
import jakarta.persistence.PostLoad;

import org.ics.ejb.Customer;


public class CustomerListener {
	//Callback methods for PrePersist, PreUpdate, PreRemove, and PostLoad:
	@PrePersist
	public void prePersist(Customer customer) {
		System.out.println("--------------------LISTENER-----------------------");
		System.out.print("@Prepersist CustomerID: " + customer.getId());
		System.out.println(" from CustomerListener:");
		System.out.print(customer.getAge() + " yrs, ");
		System.out.print(customer.getName() + ", ");
		System.out.print(customer.getNumber() + ", #: ");
		System.out.print(customer.getPhoneNumber() + ", $");
		System.out.println(customer.getSalary());
		System.out.println("--------------------------------------------------");
	}
	
	@PreUpdate
	public void preUpdate(Customer customer) {
		System.out.println("--------------------LISTENER-----------------------");
		System.out.print("@PreUpdate CustomerID: " + customer.getId());
		System.out.println(" from CustomerListener:");
		System.out.print(customer.getAge() + " yrs, ");
		System.out.print(customer.getName() + ", ");
		System.out.print(customer.getNumber() + ", #: ");
		System.out.print(customer.getPhoneNumber() + ", $");
		System.out.println(customer.getSalary());
		System.out.println("--------------------------------------------------");
	}
	
	@PreRemove
	public void preRemove(Customer customer) {
		System.out.println("--------------------LISTENER-----------------------");
		System.out.print("@PreRemove CustomerID: " + customer.getId());
		System.out.println(" from CustomerListener:");
		System.out.print(customer.getAge() + " yrs, ");
		System.out.print(customer.getName() + ", ");
		System.out.print(customer.getNumber() + ", #: ");
		System.out.print(customer.getPhoneNumber() + ", $");
		System.out.println(customer.getSalary());
		System.out.println("--------------------------------------------------");
	}
	
	@PostLoad
	public void postLoad(Customer customer) {
		System.out.println("--------------------LISTENER-----------------------");
		System.out.print("@PostLoad CustomerID: " + customer.getId());
		System.out.println(" from CustomerListener:");
		System.out.print(customer.getAge() + " yrs, ");
		System.out.print(customer.getName() + ", ");
		System.out.print(customer.getNumber() + ", #: ");
		System.out.print(customer.getPhoneNumber() + ", $");
		System.out.println(customer.getSalary());
		System.out.println("--------------------------------------------------");
	}
}
