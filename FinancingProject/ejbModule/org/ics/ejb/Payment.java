package org.ics.ejb;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import org.ics.listeners.PaymentListener;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;

@Entity
@EntityListeners(PaymentListener.class)
@NamedQueries({
	@NamedQuery(name="Payment.findByAgreementAndDate",
				query="SELECT p FROM Payment p WHERE p.financeAgreement = :financeAgreement AND p.date = :date"),
	@NamedQuery(name="Payment.findAllByAgreement",
				query="SELECT p FROM Payment p WHERE p.financeAgreement = :financeAgreement ORDER BY p.date ASC")
})
@Table(name="Payment", uniqueConstraints = {@UniqueConstraint(columnNames = {"PayDate", "FinanceAgreementID"})})
@SequenceGenerator(name="ID_SEQ", allocationSize=1)
public class Payment implements Serializable {
	private static final long serialVersionUID = 1L;
	//Variables from the database:
	private int id;
	private LocalDate date;
	private BigDecimal amount;
	
	private FinanceAgreement financeAgreement;

	//Getters and Setters:
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="PaymentID")
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}

	@Column(name="PayDate", nullable=false)
	@NotNull
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}

	@Column(name="PayAmount", precision=10, scale=2, nullable=false)
	@NotNull
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	@ManyToOne
	@JoinColumn(name="FinanceAgreementID", referencedColumnName="FinanceAgreementID", nullable=false)
	@NotNull
	public FinanceAgreement getFinanceAgreement() {
		return financeAgreement;
	}
	public void setFinanceAgreement(FinanceAgreement financeAgreement) {
		this.financeAgreement = financeAgreement;
	}	
}