package org.ics.ejb;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Set;

import org.ics.listeners.CustomerListener;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@EntityListeners(CustomerListener.class)
@NamedQueries({
	@NamedQuery(name="Customer.findByNumber", query="SELECT c FROM Customer c WHERE c.number = :number"),
	@NamedQuery(name = "Customer.findAll", query = "SELECT c FROM Customer c ORDER BY c.number ASC"),
	@NamedQuery(name="Customer.countAll", query="SELECT COUNT(c) FROM Customer c")
})
@Table(name="Customer")
@SequenceGenerator(name="ID_SEQ", allocationSize=1)
public class Customer implements Serializable {
	private static final long serialVersionUID = 1L;
	//Variables from the database:
	private int id;
	private String number;
	private int age;
	private String name;
	private String phoneNumber;
	private BigDecimal salary;
	
	private Set<FinanceAgreement> financeAgreements;
	
	//Getters and Setters:
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="CustomerID")
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	@Column(name="CustNo", length=10, nullable=false, unique=true)
	@NotNull
	public String getNumber() {
		return number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	
	@Column(name="CustAge", nullable=false)
	@NotNull
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	@Column(name="CustName", length=100, nullable=false)
	@NotNull
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name="CustPhoneNo", length=100)
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	@Column(name="CustSalary", precision=8, scale=1)
	public BigDecimal getSalary() {
		return salary;
	}
	public void setSalary(BigDecimal salary) {
		this.salary = salary;
	}
	
	@OneToMany(mappedBy="customer", fetch=FetchType.EAGER, cascade=CascadeType.REMOVE)
	public Set<FinanceAgreement> getFinanceAgreements() {
		return financeAgreements;
	}
	public void setFinanceAgreements(Set<FinanceAgreement> financeAgreements) {
		this.financeAgreements = financeAgreements;
	}
}