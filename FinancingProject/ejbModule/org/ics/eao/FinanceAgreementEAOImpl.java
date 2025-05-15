package org.ics.eao;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Set;

import org.ics.ejb.Customer;
import org.ics.ejb.FinanceAgreement;
import org.ics.ejb.Payment;
import org.ics.interceptors.ClassInterceptor;

import jakarta.ejb.Stateless;
import jakarta.interceptor.Interceptors;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.NoResultException;
import jakarta.persistence.NonUniqueResultException;

/**
 * Session Bean implementation class FinanceAgreementEAOImpl
 */
@Stateless
@Interceptors(ClassInterceptor.class)
public class FinanceAgreementEAOImpl implements FinanceAgreementEAOLocal {
	@PersistenceContext(unitName="IspEJBSql")
	private EntityManager em;
	
	/**
     * Default constructor. 
     */
    public FinanceAgreementEAOImpl() {
        // TODO Auto-generated constructor stub
    }
    
    public FinanceAgreement createFinanceAgreement(FinanceAgreement financeAgreement) {
		em.persist(financeAgreement);
		em.flush();
		em.clear();
		return financeAgreement;
		
	}
    
    public FinanceAgreement findById(int id) {
		FinanceAgreement fa = em.find(FinanceAgreement.class, id);
		return fa;
	}
    
    public FinanceAgreement findByNumber(String number) {
        try {
        	FinanceAgreement financeAgreement = em.createNamedQuery("FinanceAgreement.findByNumber", FinanceAgreement.class)
						.setParameter("number", number)
						.getSingleResult();
        	return financeAgreement;
    	}
        catch (NoResultException e) {
            return null;
        }
        catch (NonUniqueResultException e) {
        	return null;
        }
    }
    
    public ArrayList<FinanceAgreement> findAllByCustomer(Customer customer) {
		ArrayList<FinanceAgreement> financeAgreements = new ArrayList<FinanceAgreement>( 
				em.createNamedQuery("FinanceAgreement.findAllByCustomer", FinanceAgreement.class)
				.setParameter("customer", customer)
				.getResultList());
		return financeAgreements;
    }
	
	public FinanceAgreement updateFinanceAgreement(FinanceAgreement financeAgreement) {
		em.merge(financeAgreement);
		em.flush();
		em.clear();
		return financeAgreement;
	}
	
	public void deleteFinanceAgreement(int id) {
		FinanceAgreement financeAgreement = findById(id);
		if (financeAgreement != null) {
			em.remove(financeAgreement);
		}
	}
	
	public void deleteFinanceAgreement(String number) {
		FinanceAgreement financeAgreement = findByNumber(number);
		if (financeAgreement != null) {
			em.remove(financeAgreement);
		}
	}
	
	public int countAll() {
		try {
			Long count = em.createNamedQuery("FinanceAgreement.countAll", Long.class).getSingleResult();
			return count.intValue();
		} catch (Exception e) {
			return 0;
		}
	}
	
	public BigDecimal getTotalSum() {
		try {
			BigDecimal totalAmount = em.createNamedQuery("FinanceAgreement.getTotalSum", BigDecimal.class).getSingleResult();
			return totalAmount;
		} catch (Exception e) {
			return BigDecimal.ZERO;
		}
	}
	
	public BigDecimal getTotalDebt(FinanceAgreement financeAgreement) {
		try {
			BigDecimal totalDebt = em.createNamedQuery("FinanceAgreement.getTotalDebtByFinanceAgreement", BigDecimal.class)
					.setParameter("financeAgreement", financeAgreement)
					.getSingleResult();
			return totalDebt;
		} catch (Exception e) {
			return BigDecimal.ZERO;
		}
		
	}
	
	public BigDecimal calculateRemainingAmount(String financeAgreementNumber) {
	    FinanceAgreement fa = findByNumber(financeAgreementNumber);

	    if (fa == null) {
	        return BigDecimal.ZERO;
	    }

	    BigDecimal totalPaid = BigDecimal.ZERO;
	    Set<Payment> payments = fa.getPayments();
	    BigDecimal interestRate = fa.getInterestRate();
	    if (payments != null) {
	        for (Payment p : payments) {
	            if (p.getAmount() != null) {
	                totalPaid = totalPaid.add(p.getAmount());
	            }
	        }
	    }

	    return fa.getTotalPayAmount().subtract(totalPaid);
	}
	
	
	
}
