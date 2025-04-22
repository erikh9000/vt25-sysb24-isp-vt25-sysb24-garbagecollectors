package org.ics.eao;

import org.ics.ejb.Customer;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.NoResultException;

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
    
    public Customer findById(int id) {
    	Customer customer = em.find(Customer.class, id);
    	return customer;
    }
    
    public Customer findByNumber(String number) {
        try {
            Customer customer = em.createNamedQuery("Customer.findByNumber", Customer.class)
                    .setParameter("number", number)
                    .getSingleResult();
            return customer;
        }
        catch (NoResultException e) {
            return null;
        }
    }
    
    public Customer createCustomer(Customer customer) {
		em.persist(customer);
		return customer;
	}
    
	public Customer updateCustomer(Customer customer) {
		em.merge(customer);
		return customer;
	}
	
	public void deleteCustomer(int id) {
		Customer customer = findById(id);
		if (customer != null) {
			em.remove(customer);
		}
	}
	
	public void deleteCustomer(String number) {
		Customer customer = findByNumber(number);
		if (customer != null) {
			em.remove(customer);
		}
	}
}
