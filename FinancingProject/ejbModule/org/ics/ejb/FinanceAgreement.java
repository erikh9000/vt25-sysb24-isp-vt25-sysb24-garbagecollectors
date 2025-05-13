package org.ics.ejb;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

import org.ics.listeners.FinanceAgreementListener;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@EntityListeners(FinanceAgreementListener.class)
@NamedQueries({
	@NamedQuery(name="FinanceAgreement.findByNumber",
				query="SELECT f FROM FinanceAgreement f WHERE f.number = :number"),
	@NamedQuery(name="FinanceAgreement.findAllByCustomer",
				query="SELECT f FROM FinanceAgreement f WHERE f.customer = :customer ORDER BY f.number ASC"),
	@NamedQuery(name="FinanceAgreement.countAll",
				query="SELECT COUNT(f) FROM FinanceAgreement f"),
	@NamedQuery(name="FinanceAgreement.getTotalSum",
				query="SELECT SUM(f.totalPayAmount) FROM FinanceAgreement f"),
	@NamedQuery(name="FinanceAgreement.getTotalDebtByFinanceAgreement",
				query="SELECT f.totalPayAmount - SUM(p.amount) FROM FinanceAgreement f JOIN f.payments p WHERE f = :financeAgreement GROUP BY f.totalPayAmount"),
})
@Table(name="FinanceAgreement")
@SequenceGenerator(name="ID_SEQ", allocationSize=1)
public class FinanceAgreement implements Serializable {
	//Variables from the database:
	private int id;
	private String number;
	private BigDecimal interestRate;
	private LocalDate lastPayDate;
	private BigDecimal monthlyPayAmount;
	private BigDecimal totalPayAmount;
	
	private Customer customer;
	private Set<Payment> payments;

	//Getters and Setters:
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="FinanceAgreementID")
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}

	@Column(name="FinancingNo", length=10, nullable=false, unique=true)
	@NotNull
	public String getNumber() {
		return number;
	}
	public void setNumber(String number) {
		this.number = number;
	}

	@Column(name="InterestRate", nullable=false, precision=5, scale=2)
	@NotNull
	public BigDecimal getInterestRate() {
		return interestRate;
	}
	public void setInterestRate(BigDecimal interestRate) {
		this.interestRate = interestRate;
	}

	@Column(name="LastPayDate", nullable=false)
	@NotNull
	public LocalDate getLastPayDate() {
		return lastPayDate;
	}
	public void setLastPayDate(LocalDate lastPayDate) {
		this.lastPayDate = lastPayDate;
	}

	@Column(name="MonthlyPayAmount", nullable=false, precision=12, scale=2)
	@NotNull
	public BigDecimal getMonthlyPayAmount() {
		return monthlyPayAmount;
	}
	public void setMonthlyPayAmount(BigDecimal monthlyPayAmount) {
		this.monthlyPayAmount = monthlyPayAmount;
	}

	@Column(name="TotalPayAmount", nullable=false, precision=12, scale=2)
	@NotNull
	public BigDecimal getTotalPayAmount() {
		return totalPayAmount;
	}

	public void setTotalPayAmount(BigDecimal totalPayAmount) {
		this.totalPayAmount = totalPayAmount;
	}

	@ManyToOne
	@JoinColumn(name="CustomerID", referencedColumnName = "CustomerID", nullable=false)
	@NotNull
	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	
	@OneToMany(mappedBy="financeAgreement", fetch=FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
	public Set<Payment> getPayments() {
		return payments;
	}
	public void setPayments(Set<Payment> payments) {
		this.payments = payments;
	}
	
	//Function to calculate the remaining amount of the finance agreement based on the payments made:
	public BigDecimal calculateRemainingAmount() {
		BigDecimal totalPaid = BigDecimal.ZERO;
		if (payments != null) {
			for (Payment payment : payments) {
				totalPaid = totalPaid.add(payment.getAmount());
			}
		}
		return totalPayAmount.subtract(totalPaid);
	}
}