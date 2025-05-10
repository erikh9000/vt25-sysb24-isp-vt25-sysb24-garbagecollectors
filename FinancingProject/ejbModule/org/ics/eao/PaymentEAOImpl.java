package org.ics.eao;


import java.time.LocalDate;
import java.util.ArrayList;
import org.ics.ejb.FinanceAgreement;
import org.ics.ejb.Payment;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.NoResultException;
import jakarta.persistence.NonUniqueResultException;

/**
 * Session Bean implementation class PaymentEAOImpl
 */
@Stateless
public class PaymentEAOImpl implements PaymentEAOLocal {
	@PersistenceContext(unitName="IspEJBSql")
	private EntityManager em;
   
    public PaymentEAOImpl() {
        // TODO Auto-generated constructor stub
    }
    
    public Payment createPayment(Payment payment) {
		em.persist(payment);
		
		//Flush and clear the EntityManager to ensure that the
		//transaction is completed and the entity is detached in
		//order to immediately return the updated entity to the client:
		em.flush();
		return payment;
	}
    
    public Payment findById(int id) {
		Payment payment = em.find(Payment.class, id);
		return payment;
	}
    
    public Payment findByAgreementAndDate(FinanceAgreement financeAgreement, LocalDate date) {
        try {
            Payment payment = em.createNamedQuery("Payment.findByAgreementAndDate", Payment.class)
                    .setParameter("financeAgreement", financeAgreement)
                    .setParameter("date", date)
                    .getSingleResult();
            return payment;
        }
        catch (NoResultException e) {
            return null;
        }
        catch (NonUniqueResultException e) {
        	return null;
        }
    }
    
    public ArrayList<Payment> findAllByAgreement(FinanceAgreement financeAgreement) {
    	ArrayList<Payment> payments = new ArrayList<Payment>(
    			em.createNamedQuery("Payment.findAllByAgreement", Payment.class)
    			.setParameter("financeAgreement", financeAgreement)
    			.getResultList());
    	return payments;
    }
	
	public Payment updatePayment(Payment payment) {
		em.merge(payment);
		return payment;
	}
	
	public void deletePayment(int id) {
		Payment payment = findById(id);
		if (payment != null) {
			em.remove(payment);
		}  
	}
	
	public void deletePayment(FinanceAgreement financeAgreement, LocalDate date) {
		Payment payment = findByAgreementAndDate(financeAgreement, date);
		if (payment != null) {
			em.remove(payment);
		}
	}
}
