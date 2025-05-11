package org.ics.eao;

import jakarta.ejb.Local;

import java.util.ArrayList;


import org.ics.ejb.Customer;

@Local
public interface CustomerEAOLocal {
	public Customer findById(int id);
	public Customer findByNumber(String number);
	public Customer createCustomer(Customer customer);
	public Customer updateCustomer(Customer customer);
	public void deleteCustomer(int id);
	public void deleteCustomer(String number);
	public ArrayList<Customer> findAll();
	public int countAll();
	public String getNextAvailableCustomerNumber();
}
