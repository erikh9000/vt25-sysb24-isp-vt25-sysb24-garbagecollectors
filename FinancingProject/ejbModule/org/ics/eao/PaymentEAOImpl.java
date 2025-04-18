package org.ics.eao;


import java.util.List;

import org.ics.ejb.Payment;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 * Session Bean implementation class PaymentEAOImpl
 */
@Stateless
public class PaymentEAOImpl implements PaymentEAOImplLocal {
	@PersistenceContext(unitName="IspEJBSql")
	private EntityManager em;
   
    public PaymentEAOImpl() {
        // TODO Auto-generated constructor stub
    }
    
    public void createPayment(Payment payment) {
		em.persist(payment);
	}
    
    public Payment findPaymentById(Long paymentId) {
		return em.find(Payment.class, paymentId);
	}
	
	public void updatePayment(Payment payment) {
		em.merge(payment);
	}
	
	public void deletePayment(Long paymentId) {
		Payment payment = em.find(Payment.class, paymentId);
		if (payment != null) {
			em.remove(payment);
		}  
	}
	
	public List<Payment> findAllPayments(String custNo) {
	    return em.createNamedQuery("Payment.findPaymentsForCustomer", Payment.class)
	             .setParameter("custNo", custNo)
	             .getResultList();
	}

}
