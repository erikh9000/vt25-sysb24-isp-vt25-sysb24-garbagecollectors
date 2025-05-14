package org.ics.JUnitTesting;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.ics.ejb.Customer;
import org.ics.ejb.FinanceAgreement;
import org.ics.ejb.Payment;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FinanceAgreementTest {

    private FinanceAgreement f1;
    private int expectedId;
    private String expectedNumber;
    private BigDecimal expectedInterestRate;
    private LocalDate expectedLastPayDate;
    private BigDecimal expectedMonthlyAmount;
    private BigDecimal expectedTotalAmount;
    private Customer expectedCustomer;
    private Set<Payment> expectedPayments;

    @BeforeEach
    void setUp() throws Exception {
        expectedId = 1;
        expectedNumber = "FA1001";
        expectedInterestRate = new BigDecimal("3.25");
        expectedLastPayDate = LocalDate.of(2025, 5, 1);
        expectedMonthlyAmount = new BigDecimal("1500.00");
        expectedTotalAmount = new BigDecimal("18000.00");
        expectedCustomer = new Customer();
        expectedPayments = new HashSet<>();
        expectedPayments.add(new Payment());

        f1 = new FinanceAgreement();
        f1.setId(expectedId);
        f1.setNumber(expectedNumber);
        f1.setInterestRate(expectedInterestRate);
        f1.setLastPayDate(expectedLastPayDate);
        f1.setMonthlyPayAmount(expectedMonthlyAmount);
        f1.setTotalPayAmount(expectedTotalAmount);
        f1.setCustomer(expectedCustomer);
        f1.setPayments(expectedPayments);
    }

    @AfterEach
    void tearDown() throws Exception {
        f1 = null;
    }

    @Test
    final void testGetId() {
        assertEquals(expectedId, f1.getId());
    }

    @Test
    final void testSetId() {
        int newId = 999;
        f1.setId(newId);
        assertEquals(newId, f1.getId());
    }

    @Test
    final void testGetNumber() {
        assertEquals(expectedNumber, f1.getNumber());
    }

    @Test
    final void testSetNumber() {
        String newNumber = "FA9999";
        f1.setNumber(newNumber);
        assertEquals(newNumber, f1.getNumber());
    }

    @Test
    final void testGetInterestRate() {
        assertEquals(expectedInterestRate, f1.getInterestRate());
    }

    @Test
    final void testSetInterestRate() {
        BigDecimal newRate = new BigDecimal("4.00");
        f1.setInterestRate(newRate);
        assertEquals(newRate, f1.getInterestRate());
    }

    @Test
    final void testGetLastPayDate() {
        assertEquals(expectedLastPayDate, f1.getLastPayDate());
    }

    @Test
    final void testSetLastPayDate() {
        LocalDate newDate = LocalDate.of(2026, 1, 15);
        f1.setLastPayDate(newDate);
        assertEquals(newDate, f1.getLastPayDate());
    }

    @Test
    final void testGetMonthlyPayAmount() {
        assertEquals(expectedMonthlyAmount, f1.getMonthlyPayAmount());
    }

    @Test
    final void testSetMonthlyPayAmount() {
        BigDecimal newMonthly = new BigDecimal("1700.00");
        f1.setMonthlyPayAmount(newMonthly);
        assertEquals(newMonthly, f1.getMonthlyPayAmount());
    }

    @Test
    final void testGetTotalPayAmount() {
        assertEquals(expectedTotalAmount, f1.getTotalPayAmount());
    }

    @Test
    final void testSetTotalPayAmount() {
        BigDecimal newTotal = new BigDecimal("20000.00");
        f1.setTotalPayAmount(newTotal);
        assertEquals(newTotal, f1.getTotalPayAmount());
    }

    @Test
    final void testGetCustomer() {
        assertEquals(expectedCustomer, f1.getCustomer());
    }

    @Test
    final void testSetCustomer() {
        Customer newCustomer = new Customer();
        f1.setCustomer(newCustomer);
        assertEquals(newCustomer, f1.getCustomer());
    }

    @Test
    final void testGetPayments() {
        assertEquals(expectedPayments, f1.getPayments());
        assertTrue(f1.getPayments().containsAll(expectedPayments));
    }

    @Test
    final void testSetPayments() {
        Set<Payment> newSet = new HashSet<>();
        newSet.add(new Payment());
        f1.setPayments(newSet);
        assertEquals(newSet, f1.getPayments());
    }
}