package org.ics.eao;

import java.util.ArrayList;
import java.util.List;

import org.ics.ejb.Customer;
import org.ics.interceptors.ClassInterceptor;

import jakarta.ejb.Stateless;
import jakarta.interceptor.Interceptors;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.NoResultException;
import jakarta.persistence.NonUniqueResultException;

/**
 * Session Bean implementation class CustomerEAOImpl
 */
@Stateless
@Interceptors(ClassInterceptor.class)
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
    
    //find all customers
    public ArrayList<Customer> findAll() {
		TypedQuery <Customer> query = em.createNamedQuery("Customer.findAll", Customer.class);
		List<Customer> customers = query.getResultList();
		return new ArrayList<>(customers);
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
        catch (NonUniqueResultException e) {
        	return null;
        }
    }
    
    public Customer createCustomer(Customer customer) {
		em.persist(customer);
		em.flush();
		em.clear();
		return customer;
	}
    
	public Customer updateCustomer(Customer customer) {
		em.merge(customer);
		em.flush();
		em.clear();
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
	
	public int countAll() {
		try {
			Long count = em.createNamedQuery("Customer.countAll", Long.class).getSingleResult();
			return count.intValue();
		} catch (Exception e) {
			return 0;
		}
	}
	
	public String getNextAvailableCustomerNumber() {
        List<String> existingNumbers = em.createQuery("SELECT c.number FROM Customer c", String.class).getResultList();

        int i = 1;
        String custNo = String.format("S%04d", i);

        while (existingNumbers.contains(custNo)) {
            i++;
            custNo = String.format("S%04d", i);
        }

        return custNo;
    }
}
