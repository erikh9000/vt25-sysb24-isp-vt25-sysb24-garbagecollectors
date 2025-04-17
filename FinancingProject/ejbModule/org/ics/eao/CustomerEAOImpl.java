package org.ics.eao;

import org.ics.ejb.Customer;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 * Session Bean implementation class CustomerEAOImpl
 */
@Stateless
public class CustomerEAOImpl implements CustomerEAOLocal {
	@PersistenceContext(unitName="IspEJBSql")
	private EntityManager em;
   
    public CustomerEAOImpl() {
        // TODO Auto-generated constructor stub
    }
    
    public Customer findByNumber(String customerNumber) {
    	Customer customer = em.find(Customer.class, customerNumber);
    	return customer;
    }
    
    public Customer createCustomer(Customer customer) {
		em.persist(customer);
		return customer;
	}
    
	public Customer updateCustomer(Customer customer) {
		em.merge(customer);
		return customer;
	}
	
	public void deleteCustomer(String customerNumber) {
		Customer customer = em.find(Customer.class, customerNumber);
		if (customer != null) {
			em.remove(customer);
		}
	}
}
