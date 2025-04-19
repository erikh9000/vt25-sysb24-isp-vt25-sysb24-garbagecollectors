package org.ics.eao;

import org.ics.ejb.FinanceAgreement;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 * Session Bean implementation class FinanceAgreementEAOImpl
 */
@Stateless
public class FinanceAgreementEAOImpl implements FinanceAgreementEAOImplLocal {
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
		return financeAgreement;
		
	}
    
    public FinanceAgreement findFinanceAgreementById(int id) {
		FinanceAgreement fa = em.find(FinanceAgreement.class, id);
		return fa;
	}
	
	public void updateFinanceAgreement(FinanceAgreement financeAgreement) {
		em.merge(financeAgreement);
	}
	
	public void deleteFinanceAgreement(int id) {
		FinanceAgreement financeAgreement = em.find(FinanceAgreement.class, id);
		if (financeAgreement != null) {
			em.remove(financeAgreement);
		}
	}

}
